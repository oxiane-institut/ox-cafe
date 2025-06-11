package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.dto.coder.CreateWorkspaceRequestDTO;
import com.oxiane.oxcafe.dto.coder.responses.BuildInfoResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.UpdateCheckResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspaceDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspacesDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.TraineeEnvironment;
import com.oxiane.oxcafe.service.platforms.impl.PlatformImpl;
import com.oxiane.oxcafe.service.platforms.impl.coder.security.CoderAuthService;
import com.oxiane.oxcafe.utils.SecurityUtils;
import com.oxiane.oxcafe.utils.UrlBuilder;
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
import java.util.function.Function;
import java.util.stream.Collectors;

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
        CreateWorkspaceRequestDTO createWorkspaceRequestDTO = getCreatedWorkspaceRequestDTO(environment);

        try {
            environment.setPlatformUrl(new URI(UrlBuilder.resolveBaseUrl(coderBaseUrl, environment.getName())).toURL());
            WorkspaceDTO workspaceDTO = coderApiClient.createWorkspace(createWorkspaceRequestDTO, "coder", SecurityUtils.getCurrentUsername(), SecurityUtils.getCurrentUserToken());
            environment.setPlatformId(workspaceDTO.getId());
            return environment;
        } catch (ApiException e) {
            String msg = "API call failed [" + e.getStatusCode() + "] : " + e.getBody();
            logger.error(msg);
            throw new RuntimeException(msg);
        } catch (MalformedURLException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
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
        List<WorkspaceDTO> workspaceDTOS = getAllWorkspaces("coder", SecurityUtils.getCurrentUserToken());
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

    private List<WorkspaceDTO> getAllWorkspaces(String workspaceName, String token) {
        return token == null ? List.of()
                : coderApiClient.getAllWorkspaces(workspaceName, token)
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
                        env -> resolveStatus(workspaceByName.get(env.getName()))
                ));
    }

    private Environment.Status resolveStatus(WorkspaceDTO workspace) {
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
    public String getVersions(String workspaceName) {
        String current = getVersion(workspaceName);
        String latest = getCoderLastestVersion(workspaceName).orElse("");
        return current + latest;
    }

    @Override
    public String getVersion(String WorkspaceName) {
        return getCoderCurrentVersion(WorkspaceName).orElse("Coder (version inconnue)");
    }

    @Override
    public Environment completeEnvironment(Environment environment) {
        return coderWorkspaceCompletionActions.completeWorkspace(environment);
    }

    @Override
    public List<TraineeEnvironment> getTraineesEnvironments(Environment environment) {

        Set<Environment.Status> excludedStatuses = EnumSet.of(
                Environment.Status.UNKNOWN,
                Environment.Status.UNFOUND,
                Environment.Status.STARTING,
                Environment.Status.FAILED,
                Environment.Status.CANCELING,
                Environment.Status.CANCELED,
                Environment.Status.DELETED,
                Environment.Status.DELETING);

        List<WorkspaceDTO> workspaceDTOs =
                excludedStatuses.contains(environment.getStatus())
                        ? List.of()
                        : getAllWorkspaces(environment.getName(), getInitiatorCoderToken(environment));

        return workspaceDTOs.stream()
                .map(ws -> new TraineeEnvironment(
                        ws.getName(),
                        resolveStatus(ws),
                        ws.getOwnerName(),
                        getTraineeEnvironmentUrl(environment.getName(), ws.getOwnerName(), ws.getName())
                ))
                .toList();
    }

    @Override
    public Environment stopEnvironmentById(Environment environment) {
        coderApiClient.actionToWorkspace(ActionsOnWorkspace.STOP.value, "coder", environment.getPlatformId(), SecurityUtils.getCurrentUserToken());
        return environment;
    }

    @Override
    public Environment startEnvironmentById(Environment environment) {
        coderApiClient.actionToWorkspace(ActionsOnWorkspace.START.value, "coder", environment.getPlatformId(), SecurityUtils.getCurrentUserToken());
        return environment;
    }

    private String getInitiatorCoderToken(Environment environment) {
        return coderAuthService.authenticate(environment.getRequesterEmail(), environment.getRequesterPassword(), environment.getName())
                .getSession_token();
    }

    private URL getTraineeEnvironmentUrl(String environmentName, String ownerName, String templateName) {
        try {
            return new URI(UrlBuilder.resolveBaseUrl(coderBaseUrl, environmentName))
                    .resolve("@" + ownerName + "/")
                    .resolve(templateName)
                    .toURL();
        } catch (URISyntaxException | MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    private Optional<String> getCoderCurrentVersion(String workspaceName) {
        return coderApiClient.getBuildInfo(workspaceName)
                .map(BuildInfoResponseDTO::getVersion)
                .map(version -> "Coder " + version);
    }

    private Optional<String> getCoderLastestVersion(String workspaceName) {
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

    public enum ActionsOnWorkspace {
        STOP("stop"),
        START("start");

        private final String value;

        ActionsOnWorkspace(String value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return value;
        }
    }
}
