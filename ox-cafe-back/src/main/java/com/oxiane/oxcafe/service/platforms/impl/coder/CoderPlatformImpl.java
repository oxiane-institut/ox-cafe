/*
 *  Copyright 2025 OXiane Institut
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.dto.coder.CreateWorkspaceRequestDTO;
import com.oxiane.oxcafe.dto.coder.elements.UserDTO;
import com.oxiane.oxcafe.dto.coder.responses.BuildInfoResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.UpdateCheckResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspaceDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspacesDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.mapper.ActionTypesMapper;
import com.oxiane.oxcafe.model.ActionResponse;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.TraineeEnvironment;
import com.oxiane.oxcafe.model.UserSettings;
import com.oxiane.oxcafe.service.platforms.impl.PlatformImpl;
import com.oxiane.oxcafe.utils.ActionMessageGenerator;
import com.oxiane.oxcafe.utils.TrigramGenerator;
import com.oxiane.oxcafe.utils.UrlBuilder;
import com.oxiane.oxcafe.utils.UserContextService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.oxiane.oxcafe.Constants.PARENT_WORKSPACE_NAME;

@Profile("coder")
@Component
public class CoderPlatformImpl implements PlatformImpl {

    private static final Logger logger = LoggerFactory.getLogger(CoderPlatformImpl.class);
    private final CoderApiClient coderApiClient;
    private final CoderWorkspaceCompletionActions coderWorkspaceCompletionActions;
    private final CoderAuthService coderAuthService;
    @Value("${admincoder.coderbaseurl}")
    private String coderBaseUrl;
    @Value("${admincoder.templateid}")
    private String templateId;

    public CoderPlatformImpl(CoderApiClient coderApiClient, CoderWorkspaceCompletionActions coderWorkspaceCompletionActions, CoderAuthService coderAuthService) {
        this.coderApiClient = coderApiClient;
        this.coderWorkspaceCompletionActions = coderWorkspaceCompletionActions;
        this.coderAuthService = coderAuthService;
    }

    @Override
    public Environment createEnvironment(Environment environment) {
        try {
            checkEnvironmentDoesNotExist(environment);
            CreateWorkspaceRequestDTO createWorkspaceRequestDTO = getCreatedWorkspaceRequestDTO(environment);
            environment.setUrl(new URI(UrlBuilder.resolveBaseUrl(coderBaseUrl, environment.getName())).toURL());
            WorkspaceDTO workspaceDTO = coderApiClient.createWorkspace(createWorkspaceRequestDTO, PARENT_WORKSPACE_NAME, UserContextService.getCurrentUsername(), UserContextService.getCurrentUserToken());
            environment.setPlatformId(workspaceDTO.getId());
            return environment;
        } catch (MalformedURLException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    private void checkEnvironmentDoesNotExist(Environment environment) {
        getAllSubWorkspaces(PARENT_WORKSPACE_NAME, UserContextService.getCurrentUserToken()).stream()
                .map(WorkspaceDTO::getName)
                .filter(environment.getName()::equals)
                .findAny()
                .ifPresent(name -> {
                    throw new ApiException(403, "Environment with name '" + name + "' already exists.");
                });
    }

    private CreateWorkspaceRequestDTO getCreatedWorkspaceRequestDTO(Environment environment) {
        Map<String, String> richParams = Map.of(
                "password", environment.getRequesterPassword(),
                "template_name", environment.getType()
        );

        return CreateWorkspaceRequestDTO.builder()
                .automaticUpdates("always")
                .name(environment.getName())
                .templateId(templateId)
                .richParameterValues(richParams)
                .build();
    }

    @Override
    public Map<Long, Environment.Status> getStatus(List<Environment> environments) {
        List<WorkspaceDTO> workspaceDTOS = getAllSubWorkspaces(PARENT_WORKSPACE_NAME, UserContextService.getCurrentUserToken());
        return mapEnvironmentStatus(environments, workspaceDTOS);
    }

    @Override
    public Environment.Status getStatus(Environment environment) {
        return getStatus(List.of(environment))
                .entrySet()
                .stream()
                .findFirst()
                .map(Map.Entry::getValue)
                .orElseThrow(() -> new NoSuchElementException("environment " + environment.getName() + " is unfounded"));
    }

    private List<WorkspaceDTO> getAllSubWorkspaces(Environment environment) {
        try {
            String initiatorCoderToken = getInitiatorCoderToken(environment);
            return getAllSubWorkspaces(environment.getName(), initiatorCoderToken);
        } catch (ApiException e) {
            logger.info("Erreur '{}' : Unable to get initiator token for environment '{}'. '{}'", e.getStatusCode(), environment.getId(), e.getBody());
            return List.of();
        }
    }

    private List<WorkspaceDTO> getAllSubWorkspaces(String workspaceName, String token) {
        return coderApiClient.getAllWorkspaces(workspaceName, token)
                .map(WorkspacesDTO::getWorkspaceDTOS)
                .orElse(Collections.emptyList());
    }

    private Map<Long, Environment.Status> mapEnvironmentStatus(
            List<Environment> environments,
            List<WorkspaceDTO> workspaceDTOs) {

        Map<String, WorkspaceDTO> workspaceByName = workspaceDTOs.stream()
                .filter(ws -> ws.getName() != null && !ws.getName().isBlank())
                .collect(Collectors.toMap(
                        WorkspaceDTO::getName,
                        Function.identity(),
                        (existing, replacement) -> existing // en cas de doublon, garder le premier
                ));

        return environments.stream()
                .collect(Collectors.toMap(
                        Environment::getId,
                        env -> getWorkspaceStatus(workspaceByName.get(env.getName()))
                ));
    }

    private Environment.Status getWorkspaceStatus(WorkspaceDTO workspace) {
        if (workspace == null || workspace.getLatestBuild() == null) {
            return Environment.Status.UNFOUND;
        }

        String statusValue = workspace.getLatestBuild().getStatus();
        if (statusValue == null || statusValue.isBlank()) {
            return Environment.Status.UNFOUND;
        }

        return Environment.Status.fromValueOrUnknown(statusValue);
    }

    @Override
    public String getReleases(String workspaceName) {
        String current = getRelease(workspaceName);
        String latest = getCoderLastestRelease(workspaceName).orElse("");
        return current + latest;
    }

    @Override
    public String getRelease(String workspaceName) {
        return getCoderCurrentRelease(workspaceName).orElse("Coder (version inconnue)");
    }

    @Override
    public Environment completeEnvironment(Environment environment) {
        return coderWorkspaceCompletionActions.completeWorkspace(environment);
    }

    @Override
    public List<TraineeEnvironment> getTraineesEnvironments(Environment environment) {

        List<WorkspaceDTO> workspaceDTOs = getTraineeWorkspaces(environment);

        return workspaceDTOs.stream()
                .map(ws -> new TraineeEnvironment(
                        getWorkspaceStatus(ws),
                        ws.getOwnerName(),
                        getTraineeUrl(environment.getName(), ws.getOwnerName(), ws.getName()),
                        ActionTypesMapper.mapToTraineeEnvironmentActions(getAvailableActionTypesByStatus(getWorkspaceStatus(ws)), environment.getId(), ws.getId())
                ))
                .toList();
    }

    private List<WorkspaceDTO> getTraineeWorkspaces(Environment environment) {
        Set<Environment.Status> excludedStatuses = EnumSet.of(
                Environment.Status.UNKNOWN,
                Environment.Status.UNFOUND,
                Environment.Status.CANCELING
        );

        if (excludedStatuses.contains(environment.getStatus())) {
            return List.of();
        } else {
            return getAllSubWorkspaces(environment);
        }
    }

    @Override
    public EnumSet<Environment.ActionTypes> getAvailableActionTypesByStatus(Environment.Status status) {
        return CoderWorkspaceActionRegistry.getAvailableActionTypesByStatus(status);
    }

    @Override
    public ActionResponse stopEnvironment(Environment environment) {
        return performAction(environment, Environment.ActionTypes.STOP);
    }

    @Override
    public ActionResponse startEnvironment(Environment environment) {
        return performAction(environment, Environment.ActionTypes.START);
    }

    @Override
    public ActionResponse deleteEnvironment(Environment environment) {
        return performAction(environment, Environment.ActionTypes.DELETE);
    }

    @Override
    public ActionResponse stopTraineeVMById(Environment environment, String traineeEnvironmentId) {
        return performActionOnTraineeVM(environment, traineeEnvironmentId, Environment.ActionTypes.STOP);
    }

    @Override
    public ActionResponse startTraineeVMById(Environment environment, String traineeEnvironmentId) {
        return performActionOnTraineeVM(environment, traineeEnvironmentId, Environment.ActionTypes.START);
    }

    @Override
    public ActionResponse deleteTraineeVMById(Environment environment, String traineeEnvironmentId) {
        return performActionOnTraineeVM(environment, traineeEnvironmentId, Environment.ActionTypes.DELETE);
    }

    @Override
    public UserSettings getCurrentUserSettings() {
        Optional<UserDTO> userDTO = coderApiClient.getCurrentUserByToken(UserContextService.getCurrentUserToken());

        return userDTO.map(uDTO -> new UserSettings(
                TrigramGenerator.generateTrigram(uDTO.getName()),
                uDTO.getEmail()
        )).orElseGet(() -> new UserSettings("OXC", "no@email.fr"));
    }

    private ActionResponse performAction(Environment environment, Environment.ActionTypes actionType) {
        boolean environmentActionPerformed = false;

        boolean allPerformedTraineeVMs = performActionOnTraineeVMs(environment, actionType);
        if (actionType != Environment.ActionTypes.DELETE || allPerformedTraineeVMs) {
            environmentActionPerformed = performActionOnEnvironment(environment, actionType);
        }

        return new ActionResponse.Builder()
                .platformId(environment.getPlatformId())
                .requestedAction(actionType.getRel())
                .status(getStatus(environment).toString())
                .message(ActionMessageGenerator.generateMessage(environmentActionPerformed, allPerformedTraineeVMs))
                .build();
    }


    private boolean performActionOnEnvironment(Environment environment, Environment.ActionTypes actionType) {
        Environment.Status currentStatus = getStatus(environment);

        if (CoderWorkspaceActionRegistry.isNotActionAllowed(currentStatus, actionType)) {
            logger.info("Action '{}' is not allowed for environment '{}' with status '{}'", actionType, environment.getName(), currentStatus);
            return false;
        }

        try {
            coderApiClient.postActionToWorkspace(
                    actionType.getRel(),
                    PARENT_WORKSPACE_NAME,
                    environment.getPlatformId(),
                    UserContextService.getCurrentUserToken());
            return true;
        } catch (ApiException e) {
            logger.info("ERROR '{}' : Action '{}' on environment '{}' with status '{}' : '{}'", e.getStatusCode(), actionType, environment.getName(), currentStatus, e.getBody());
            return false;
        }

    }

    private boolean performActionOnTraineeVMs(Environment environment, Environment.ActionTypes actionType) {
        AtomicBoolean allTraineeVMsArePerformed = new AtomicBoolean(true);

        getAllSubWorkspaces(environment).forEach(
                workspace -> {
                    Environment.Status workspacestatus = getWorkspaceStatus(workspace);
                    if (CoderWorkspaceActionRegistry.isActionAllowed(workspacestatus, actionType)) {
                        performActionOnTraineeVM(environment, workspace.getId(), actionType);
                    } else {
                        allTraineeVMsArePerformed.set(false);
                    }
                }
        );

        return allTraineeVMsArePerformed.get();
    }

    private ActionResponse performActionOnTraineeVM(Environment environment, String traineeEnvironmentId, Environment.ActionTypes actionType) {
        String initiatorCoderToken = getInitiatorCoderToken(environment);

        ActionResponse.Builder actionResponseBuilder = new ActionResponse.Builder()
                .platformId(traineeEnvironmentId)
                .requestedAction(actionType.getRel());

        try {
            Environment.Status status = getWorkspaceStatus(environment.getName(), traineeEnvironmentId, initiatorCoderToken);
            actionResponseBuilder.status(status.toString());

            if (CoderWorkspaceActionRegistry.isNotActionAllowed(status, actionType))
                return actionResponseBuilder
                        .message("L'état de la VM Stagiaire ne peut pas être modifié").build();

            coderApiClient.postActionToWorkspace(
                    actionType.getRel(),
                    environment.getName(),
                    traineeEnvironmentId,
                    initiatorCoderToken);

            return actionResponseBuilder
                    .message("L'état de la VM Stagiaire va être modifié").build();
        } catch (ApiException e) {
            logger.info("ERROR '{}' : Action '{}' on trainee VM '{}' : '{}'", e.getStatusCode(), actionType, traineeEnvironmentId, e.getBody());
            return actionResponseBuilder
                    .message("Erreur lors de l'action sur la VM Stagiaire : " + e.getBody()).build();
        }

//        coderApiClient.postActionToWorkspace(
//                actionType.getRel()
//                , environment.getName()
//                , traineeEnvironmentId
//                , initiatorCoderToken);
//        return environment;


//        if (CoderWorkspaceActionRegistry.isActionAllowed(currentStatus, actionType)) {
//            try {
//                coderApiClient.postActionToWorkspace(
//                        actionType.getRel(),
//                        PARENT_WORKSPACE_NAME,
//                        environment.getPlatformId(),
//                        UserContextService.getCurrentUserToken());
//                return true;
//            } catch (ApiException e) {
//                logger.info("ERROR '{}' : Action '{}' on environment '{}' with status '{}' : '{}'", e.getStatusCode(), actionType, environment.getName(), currentStatus, e.getBody());
//            }
//        } else {
//            logger.info("Action '{}' is not allowed for environment '{}' with status '{}'", actionType, environment.getName(), currentStatus);
//        }
    }


    private Environment.Status getWorkspaceStatus(String workspaceName, String traineeEnvironmentId, String token) {

        Optional<WorkspaceDTO> workspaceDTO = coderApiClient.getWorkspace(workspaceName, traineeEnvironmentId, token);

        if (workspaceDTO.isEmpty() || workspaceDTO.get().getLatestBuild() == null) {
            throw new ApiException(404, "Trainee VM with id '" + traineeEnvironmentId + "' not found.");
        }

        String statusValue = workspaceDTO.get().getLatestBuild().getStatus();
        return Environment.Status.fromValueOrUnknown(statusValue);
    }

    /**
     * Get the token of the initiator user to perform actions on the environment.
     * This is used to authenticate the user who created the environment.
     *
     * @param environment The environment for which the token is needed.
     * @return The session token of the initiator user.
     */
    private String getInitiatorCoderToken(Environment environment) {
        return coderAuthService.authenticate(environment.getRequesterEmail(), environment.getRequesterPassword(), environment.getName())
                .getSession_token();
    }

    private URL getTraineeUrl(String environmentName, String ownerName, String templateName) {
        try {
            return new URI(UrlBuilder.resolveBaseUrl(coderBaseUrl, environmentName))
                    .resolve("@" + ownerName + "/")
                    .resolve(templateName)
                    .toURL();
        } catch (URISyntaxException | MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    private Optional<String> getCoderCurrentRelease(String workspaceName) {
        return coderApiClient.getBuildInfo(workspaceName)
                .map(BuildInfoResponseDTO::getVersion)
                .map(version -> "Coder " + version);
    }

    private Optional<String> getCoderLastestRelease(String workspaceName) {
        Optional<UpdateCheckResponseDTO> updateCheckResponseDTO = coderApiClient.getUpdateCheck(workspaceName);

        return updateCheckResponseDTO.flatMap(dto -> {
            if (dto.isCurrent()) {
                return Optional.of(" is latest");
            } else if (dto.getVersion() != null && !dto.getVersion().isEmpty()) {
                return Optional.of(" - Latest available : " + dto.getVersion());
            } else {
                return Optional.empty();
            }
        });
    }
}
