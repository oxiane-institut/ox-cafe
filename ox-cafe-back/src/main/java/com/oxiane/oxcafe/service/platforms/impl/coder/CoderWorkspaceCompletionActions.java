package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.dto.coder.CreateUserRequestWithOrgsDTO;
import com.oxiane.oxcafe.dto.coder.CreateWorkspaceRequestDTO;
import com.oxiane.oxcafe.dto.coder.elements.RolesDTO;
import com.oxiane.oxcafe.dto.coder.elements.TemplateDTO;
import com.oxiane.oxcafe.dto.coder.elements.UpdateRolesDTO;
import com.oxiane.oxcafe.dto.coder.elements.UserDTO;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainee;
import com.oxiane.oxcafe.model.Trainer;
import com.oxiane.oxcafe.model.User;
import com.oxiane.oxcafe.service.platforms.impl.coder.security.CoderAuthService;
import com.oxiane.oxcafe.utils.UrlBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class CoderWorkspaceCompletionActions {

    private final CoderApiClient coderApiClient;
    private final CoderAuthService coderAuthService;
    @Value("${admincoder.coderapibaseurl}")
    private String coderApiBaseUrl;
    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;

    public CoderWorkspaceCompletionActions(CoderApiClient coderApiClient, CoderAuthService coderAuthService) {
        this.coderApiClient = coderApiClient;
        this.coderAuthService = coderAuthService;
    }


    public Environment completeWorkspace(Environment environment) {

        /*
        - Récupération des emails, nom et mdp pour le formateur depuis la base
        - Créer le user formateur dans l’environnement créé
        - Mettre les droits « owner » à cet user
        - Récupération des templates présents dans l’environnement créé (exemple : java-8) : depuis la base ou depuis coder
      x - Parcours des mails des stagiaires - pour chaque mail
            - Création de l’utilisateur stagiaire dans l’environnement créé
            - Création du workspace stagiaire
         */

        String token = getInitiatorCoderToken(environment);
        String workspaceName = environment.getName();

        manageTrainerInCoder(environment.getTrainer(), workspaceName, token);

        List<TemplateDTO> templates = getTemplates(workspaceName, token);
        manageTraineesAccounts(environment.getTrainees(), workspaceName, token, templates.stream().findFirst().orElseThrow());

        environment.setCompleted(true);

        return environment;
    }

    private String getInitiatorCoderToken(Environment environment) {
        return coderAuthService.authenticate(environment.getRequesterEmail(), environment.getRequesterPassword(), environment.getName())
                .getSession_token();
    }

    private void manageTraineesAccounts(List<Trainee> trainees, String workspaceName, String token, TemplateDTO template) {
        trainees.forEach(trainee -> {
            UserDTO user = createUserInCoder(trainee, workspaceName, token);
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

    private Optional<UserDTO> creationUserInCoder(User user, String workspaceName, String token) {
        CreateUserRequestWithOrgsDTO trainerUserDTO = new CreateUserRequestWithOrgsDTO.Builder()
                .email(user.getEmail())
                .name(user.getName())
                .organizationIds(List.of("00000000-0000-0000-0000-000000000000"))
                .loginType("password")
                .password(user.getPassword())
                .userStatus("active")
                .username(user.getUsername())
                .build();

        return coderApiClient.createNewUser(trainerUserDTO, workspaceName, token);
    }

    public void manageTrainerInCoder(Trainer trainer, String workspaceName, String token) {
        UserDTO trainerUserDTO = createUserInCoder(trainer, workspaceName, token);

        updateRolesByUserName(List.of("owner"), trainerUserDTO.getUsername(), workspaceName, token);
    }

    private UserDTO createUserInCoder(User user, String workspaceName, String token) {
        return getUserByUserName(user.getUsername(), workspaceName, token)
                .or(() -> creationUserInCoder(user, workspaceName, token))
                .orElseThrow(() -> new IllegalStateException("Unable to find or create trainer user"));
    }

    private Optional<UserDTO> getUserByUserName(String username, String workspaceName, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("users/")
                    .resolve(username);
            return coderApiClient.getUserByUserName(uri, token);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    private void updateRolesByUserName(List<String> newRoles, String username, String workspaceName, String token) {
        List<String> mutableRoles = new ArrayList<>(newRoles);
        Optional<RolesDTO> userRolesDTO = coderApiClient.getRolesByUserName(username, workspaceName, token);
        userRolesDTO.orElseThrow().getRoles().forEach(mutableRoles::remove);

        if (!mutableRoles.isEmpty()) {
            UpdateRolesDTO rolesDTO = new UpdateRolesDTO.Builder()
                    .roles(mutableRoles)
                    .build();
            coderApiClient.updateRolesByUserName(rolesDTO, username, workspaceName, token);
        }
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
