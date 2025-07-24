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
import com.oxiane.oxcafe.dto.coder.elements.TemplateDTO;
import com.oxiane.oxcafe.dto.coder.elements.UserDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspaceDTO;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainee;
import com.oxiane.oxcafe.utils.UrlBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
class CoderWorkspaceCompletionActions {

    private static final Logger logger = LoggerFactory.getLogger(CoderWorkspaceCompletionActions.class);
    private final CoderApiClient coderApiClient;
    private final CoderUserService coderUserService;
    @Value("${admincoder.coderapibaseurl}")
    private String coderApiBaseUrl;
    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;

    public CoderWorkspaceCompletionActions(CoderApiClient coderApiClient, CoderUserService coderUserService) {
        this.coderApiClient = coderApiClient;
        this.coderUserService = coderUserService;
    }

    Environment completeWorkspace(Environment environment) {

        logger.info("Completing workspace for environment: {}", environment.getName());

        String token = coderUserService.getInitiatorCoderToken(environment);
        String workspaceName = environment.getName();
        coderUserService.manageTrainerInCoder(environment.getTrainer(), workspaceName, token);

        List<TemplateDTO> templates = getTemplates(workspaceName, token);
        List<WorkspaceDTO> workspaceDTOS = createTraineeWorkspaces(environment.getTrainees(), workspaceName, token, templates.stream().findFirst().orElseThrow());

        environment.setCompleted(true);

        return environment;
    }

    private List<TemplateDTO> getTemplates(String environmentName, String token) {
        logger.info("Creating templates for environmentName: {}", environmentName);

        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, environmentName))
                    .resolve("organizations/")
                    .resolve(baseOrganisation + "/")
                    .resolve("templates");

            return coderApiClient.getTemplates(uri, token);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    private List<WorkspaceDTO> createTraineeWorkspaces(List<Trainee> trainees, String workspaceName, String token, TemplateDTO template) {

        logger.info("Creating workspaces for trainees in workspace: {}", workspaceName);

        List<WorkspaceDTO> workspaceDTOs = new ArrayList<>();
        trainees.forEach(trainee -> {
            workspaceDTOs.add(createTraineeWorkspace(trainee, workspaceName, token, template));
        });
        return workspaceDTOs;
    }

    private WorkspaceDTO createTraineeWorkspace(Trainee trainee, String workspaceName, String token, TemplateDTO template) {

        logger.info("Creating workspace for trainee: {}", trainee.getUsername());

        UserDTO user = coderUserService.createUserInCoder(trainee, workspaceName, token);
        Map<String, String> richParams = Map.of(
                "password", trainee.getPassword()
        );

        CreateWorkspaceRequestDTO createWorkspaceRequestDTO = CreateWorkspaceRequestDTO.builder()
                .automaticUpdates("always")
                .name(template.getName())
                .templateId(template.getId().toString())
                .richParameterValues(richParams)
                .build();

        return coderApiClient.createWorkspace(createWorkspaceRequestDTO, workspaceName, user.getUsername(), token);
    }


    public WorkspaceDTO addWorkspaceToEnvironment(Environment environment, Trainee trainee) {
        logger.info("Add workspace for environmentName: {} {}", environment.getName(), trainee.getEmail());

        String token = coderUserService.getInitiatorCoderToken(environment);
        String workspaceName = environment.getName();
        List<TemplateDTO> templates = getTemplates(workspaceName, token);

        return createTraineeWorkspace(trainee, workspaceName, token, templates.stream().findFirst().orElseThrow());
    }
}
