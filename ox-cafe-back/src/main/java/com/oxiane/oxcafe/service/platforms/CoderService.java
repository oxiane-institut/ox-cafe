package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.dto.coder.EnvironmentCreationRequestDTO;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import com.oxiane.oxcafe.dto.coder.ParameterEnvironmentCreationDTO;
import com.oxiane.oxcafe.dto.coder.details.WorkspaceDTO;
import com.oxiane.oxcafe.dto.coder.details.WorkspaceResponseDTO;
import com.oxiane.oxcafe.dto.coder.dto.BuildInfoResponseDTO;
import com.oxiane.oxcafe.dto.coder.dto.UpdateCheckResponseDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CoderService implements Platform {

    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;

    @Value("${admincoder.trainerhandle}")
    private String trainerHandle;

    @Value("${admincoder.baseurl}")
    private URI baseurl;

    @Value("${admincoder.templateid}")
    private String templateId;

    private final RestClientCoderService restClientCoderService;

    private static final Logger logger = LoggerFactory.getLogger(CoderService.class);

    public CoderService(RestClientCoderService restClientCoderService) {
        this.restClientCoderService = restClientCoderService;
    }

    @Override
    public Environment createEnvironment(Environment environment) {
        EnvironmentCreationRequestDTO environmentCreationRequestDTO = getEnvironmentCreationRequestBodyDTO(environment);

        try {
            URI uri = baseurl.resolve(getCreationURI());
            EnvironmentCreationResponseDTO responseDTO = restClientCoderService.createWorkspace(environmentCreationRequestDTO, uri);
            logger.info("✅ Creation order has been sent and accepted : " + responseDTO.name());
            return environment;
        } catch (URISyntaxException e) {
            String msg = "🚨 URL error : " + e.getMessage();
            logger.error(msg);
            throw new RuntimeException(msg);
        } catch (ApiException e) {
            String msg = "❌ API call failed [" + e.getStatusCode() + "] : " + e.getBody();
            logger.error(msg);
            throw new RuntimeException(msg);
        }
    }

    private EnvironmentCreationRequestDTO getEnvironmentCreationRequestBodyDTO(Environment environment) {
        return EnvironmentCreationRequestDTO.builder()
                .automaticUpdates("always")
                .name(environment.getName())
                .templateId(templateId)
                .richParameterValues(List.of(
                        new ParameterEnvironmentCreationDTO("trainee_emails", String.join(",", environment.getTrainees())),
                        new ParameterEnvironmentCreationDTO("template_name", environment.getType())
                ))
                .build();
    }

    private URI getCreationURI() throws URISyntaxException {
        return new URI("organizations/" + baseOrganisation + "/members/" + trainerHandle + "/workspaces");
    }

    @Override
    public List<WorkspaceDTO> getAllWorkspaces() {
        URI uri = baseurl.resolve("workspaces");
        return restClientCoderService.getAllWorkspaces(uri)
                .map(WorkspaceResponseDTO::getWorkspaceDTOS)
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
        return restClientCoderService.getBuildInfo(uri)
                .map(BuildInfoResponseDTO::getVersion)
                .map(version -> "Coder " + version);
    }

    private Optional<String> getLastestVersion() {
        URI uri = baseurl.resolve("updatecheck");
        Optional<UpdateCheckResponseDTO> updateCheckResponseDTO = restClientCoderService.getUpdateCheck(uri);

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
