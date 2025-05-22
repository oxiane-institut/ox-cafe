package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.dto.coder.CreateWorkspaceRequestDTO;
import com.oxiane.oxcafe.dto.coder.responses.BuildInfoResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.UpdateCheckResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspaceDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspacesDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.PlatformService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CoderService implements PlatformService {

    private static final Logger logger = LoggerFactory.getLogger(CoderService.class);
    private final CoderApiClient coderApiClient;
    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;
    @Value("${admincoder.trainerhandle}")
    private String trainerHandle;
    @Value("${admincoder.baseurl}")
    private URI baseurl;
    @Value("${admincoder.templateid}")
    private String templateId;

    public CoderService(CoderApiClient coderApiClient) {
        this.coderApiClient = coderApiClient;
    }

    @Override
    public Environment createEnvironment(Environment environment) {
        CreateWorkspaceRequestDTO createWorkspaceRequestDTO = getEnvironmentCreationRequestBodyDTO(environment);

        try {
            URI uri = baseurl.resolve("organizations/" + baseOrganisation + "/members/" + trainerHandle + "/workspaces");
            WorkspaceDTO responseDTO = coderApiClient.createWorkspace(createWorkspaceRequestDTO, uri);
            logger.info("✅ Creation order has been sent and accepted : " + responseDTO.getName());
            return environment;
        } catch (ApiException e) {
            String msg = "❌ API call failed [" + e.getStatusCode() + "] : " + e.getBody();
            logger.error(msg);
            throw new RuntimeException(msg);
        }
    }

    private CreateWorkspaceRequestDTO getEnvironmentCreationRequestBodyDTO(Environment environment) {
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
    public List<WorkspaceDTO> getAllWorkspaces() {
        URI uri = baseurl.resolve("workspaces");
        return coderApiClient.getAllWorkspaces(uri)
                .map(WorkspacesDTO::getWorkspaceDTOS)
                .orElse(Collections.emptyList());
    }

    @Override
    public Optional<String> getVersion() {
        Optional<String> currentVersion = getCurrentVersion();
        Optional<String> latestVersion = getLastestVersion();

        System.out.println(getCurrentVersion());
        System.out.println(getLastestVersion());

        return currentVersion.flatMap(cv ->
                latestVersion.map(lv -> cv + lv)
                        .or(() -> Optional.of(cv))
        );
    }

    private Optional<String> getCurrentVersion() {
        URI uri = baseurl.resolve("buildinfo");
        return coderApiClient.getBuildInfo(uri)
                .map(BuildInfoResponseDTO::getVersion)
                .map(version -> "Coder " + version);
    }

    private Optional<String> getLastestVersion() {
        URI uri = baseurl.resolve("updatecheck");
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

    public void updateEnvironmentAfterCreationCallback(Environment environment) {
/*        - Récupération des templates présents dans l’environnement créé (exemple : java-8) : depuis la base ou depuis coder
        - Récupération des emails, nom et mdp pour le formateur depuis la base
        - Créer le user formateur dans l’environnement créé
        - Mettre les droits « owner » à cet user
                - Parcours des mails des stagiaires - pour chaque mail
        - Création de l’utilisateur stagiaire dans l’environnement créé
        - Création du workspace stagiaire*/
    }
}
