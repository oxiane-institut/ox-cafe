package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.dto.coder.CreateUserRequestWithOrgsDTO;
import com.oxiane.oxcafe.dto.coder.CreateWorkspaceRequestDTO;
import com.oxiane.oxcafe.dto.coder.elements.TemplateDTO;
import com.oxiane.oxcafe.dto.coder.elements.UpdateRolesDTO;
import com.oxiane.oxcafe.dto.coder.elements.UserDTO;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainee;
import com.oxiane.oxcafe.model.Trainer;
import com.oxiane.oxcafe.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class CoderWorkspaceCompletionActions {

    private final CoderApiClient coderApiClient;
    @Value("${admincoder.baseurl}")
    private String baseUrl;
    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;

    public CoderWorkspaceCompletionActions(CoderApiClient coderApiClient) {
        this.coderApiClient = coderApiClient;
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

        String token = environment.getPlatformParams().get("environmentToken");
        String workspaceName = environment.getName();

        UserDTO userTrainer = manageTrainerInCoder(environment.getTrainer(), workspaceName, token);
        List<TemplateDTO> templates = getTemplates(workspaceName, token);

        manageTraineesAccounts(environment.getTrainees(), workspaceName, token, templates.stream().findFirst().orElseThrow());

        return environment;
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

    public UserDTO manageTrainerInCoder(Trainer trainer, String workspaceName, String token) {
        UserDTO trainerUserDTO = createUserInCoder(trainer, workspaceName, token);
        List<String> newRoles = List.of("owner");
        return updateRolesByUserName(newRoles, trainerUserDTO.getUsername(), workspaceName, token).orElseThrow();
    }

    private UserDTO createUserInCoder(User user, String workspaceName, String token) {
        return getUserByUserName(user.getUsername(), workspaceName, token)
                .or(() -> creationUserInCoder(user, workspaceName, token))
                .orElseThrow(() -> new IllegalStateException("Unable to find or create trainer user"));
    }

    private Optional<UserDTO> getUserByUserName(String username, String workspaceName, String token) {
        try {
            URI uri = new URI(CoderUrlBuilder.resolveBaseUrl(baseUrl, workspaceName))
                    .resolve("users/")
                    .resolve(username);
            return coderApiClient.getUserByUserName(uri, token);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    private Optional<UserDTO> updateRolesByUserName(List<String> roles, String username, String workspaceName, String token) {
        try {
            URI uri = new URI(CoderUrlBuilder.resolveBaseUrl(baseUrl, workspaceName))
                    .resolve("users/")
                    .resolve(username + "/")
                    .resolve("roles");

            UpdateRolesDTO rolesDTO = new UpdateRolesDTO.Builder()
                    .roles(roles)
                    .build();

            return coderApiClient.updateRolesByUserName(rolesDTO, uri, token);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    private List<TemplateDTO> getTemplates(String environmentName, String token) {
        try {
            URI uri = new URI(CoderUrlBuilder.resolveBaseUrl(baseUrl, environmentName))
                    .resolve("organizations/")
                    .resolve(baseOrganisation + "/")
                    .resolve("templates");

            return coderApiClient.getTemplates(uri, token);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

}
