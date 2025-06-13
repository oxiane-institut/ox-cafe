package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.dto.coder.CreateWorkspaceRequestDTO;
import com.oxiane.oxcafe.dto.coder.elements.TemplateDTO;
import com.oxiane.oxcafe.dto.coder.elements.UserDTO;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainee;
import com.oxiane.oxcafe.utils.UrlBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;

@Component
public class CoderWorkspaceCompletionActions {

    private final CoderApiClient coderApiClient;
    private final CoderUserService coderUserService;
    @Value("${admincoder.coderapibaseurl}")
    private String coderApiBaseUrl;
    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;

    public CoderWorkspaceCompletionActions(CoderApiClient coderApiClient, CoderAuthService coderAuthService, CoderUserService coderUserService) {
        this.coderApiClient = coderApiClient;
        this.coderUserService = coderUserService;
    }
    
    Environment completeWorkspace(Environment environment) {
        String token = coderUserService.getInitiatorCoderToken(environment);
        String workspaceName = environment.getName();
        coderUserService.manageTrainerInCoder(environment.getTrainer(), workspaceName, token);

        List<TemplateDTO> templates = getTemplates(workspaceName, token);
        manageTraineesAccounts(environment.getTrainees(), workspaceName, token, templates.stream().findFirst().orElseThrow());

        environment.setCompleted(true);

        return environment;
    }

    private void manageTraineesAccounts(List<Trainee> trainees, String workspaceName, String token, TemplateDTO template) {
        trainees.forEach(trainee -> {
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

            coderApiClient.createWorkspace(createWorkspaceRequestDTO, workspaceName, user.getUsername(), token);
        });
    }

    private List<TemplateDTO> getTemplates(String environmentName, String token) {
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

}
