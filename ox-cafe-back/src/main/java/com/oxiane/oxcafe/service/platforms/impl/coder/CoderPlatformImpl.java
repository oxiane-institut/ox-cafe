package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.dto.coder.CreateWorkspaceRequestDTO;
import com.oxiane.oxcafe.dto.coder.responses.BuildInfoResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.UpdateCheckResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspaceDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspacesDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.CoderApiClient;
import com.oxiane.oxcafe.service.platforms.impl.PlatformImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Profile("prod")
@Component
public class CoderPlatformImpl implements PlatformImpl {
    private static final Logger logger = LoggerFactory.getLogger(CoderPlatformImpl.class);
    private final CoderApiClient coderApiClient;

    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;
    @Value("${admincoder.trainerhandle}")
    private String trainerHandle;
    @Value("${admincoder.baseurl}")
    private URI baseUrl;
    @Value("${admincoder.templateid}")
    private String templateId;

    public CoderPlatformImpl(CoderApiClient coderApiClient) {
        this.coderApiClient = coderApiClient;
    }

    @Override
    public Environment createEnvironment(Environment environment) {
        CreateWorkspaceRequestDTO createWorkspaceRequestDTO = getCreatedWorkspaceRequestDTO(environment);

        try {
            URI uri = baseUrl.resolve("organizations/" + baseOrganisation + "/members/" + trainerHandle + "/workspaces");
            WorkspaceDTO responseDTO = coderApiClient.createWorkspace(createWorkspaceRequestDTO, uri);
            logger.info("✅ Creation order has been sent and accepted : " + responseDTO.getName());
            return environment;
        } catch (ApiException e) {
            String msg = "❌ API call failed [" + e.getStatusCode() + "] : " + e.getBody();
            logger.error(msg);
            throw new RuntimeException(msg);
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
        List<WorkspaceDTO> workspaceDTOS = getAllWorkspaces();
        return mapEnvironmentStatus(environments, workspaceDTOS);
    }

    private List<WorkspaceDTO> getAllWorkspaces() {
        URI uri = baseUrl.resolve("workspaces");
        return coderApiClient.getAllWorkspaces(uri)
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

    public String getVersions() {
        String current = getCoderCurrentVersion().orElse("Coder (version inconnue)");
        String latest = getCoderLastestVersion().orElse("");
        return current + "-" + latest;
    }

    @Override
    public Environment finishEnvironment(Environment environment) {

        /*
            - Récupération des templates présents dans l’environnement créé (exemple : java-8) : depuis la base ou depuis coder
    - Récupération des emails, nom et mdp pour le formateur depuis la base
    - Créer le user formateur dans l’environnement créé
    - Mettre les droits « owner » à cet user
    - Parcours des mails des stagiaires - pour chaque mail
        - Création de l’utilisateur stagiaire dans l’environnement créé
        - Création du workspace stagiaire
         */

        return environment;
    }

    private Optional<String> getCoderCurrentVersion() {
        URI uri = baseUrl.resolve("buildinfo");
        return coderApiClient.getBuildInfo(uri)
                .map(BuildInfoResponseDTO::getVersion)
                .map(version -> "Coder " + version);
    }

    private Optional<String> getCoderLastestVersion() {
        URI uri = baseUrl.resolve("updatecheck");
        Optional<UpdateCheckResponseDTO> updateCheckResponseDTO = coderApiClient.getUpdateCheck(uri);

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
