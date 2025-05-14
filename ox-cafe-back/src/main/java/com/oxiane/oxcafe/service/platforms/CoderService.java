package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.dto.coder.EnvironmentCreationRequestDTO;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import com.oxiane.oxcafe.dto.coder.ParameterEnvironmentCreationDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

@Service
public class CoderService implements Platform {

    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;

    @Value("${admincoder.trainerhandle}")
    private String trainerhandle;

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
    public Environment create(Environment environment) {
        EnvironmentCreationRequestDTO environmentCreationRequestDTO = getEnvironmentCreationRequestBodyDTO(environment);

        try {
            URL url = baseurl.resolve(getCreationURI(baseOrganisation, trainerhandle)).toURL();
            EnvironmentCreationResponseDTO responseDTO = restClientCoderService.createWorkspace(environmentCreationRequestDTO, url);
            logger.info("✅ Creation order has been sent and accepted : " + responseDTO.name());
            return environment;
        } catch (IOException e) {
            String msg = "🚨 Network error : " + e.getMessage();
            logger.error(msg);
            throw new RuntimeException(msg);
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

    private URI getCreationURI(String baseOrganisation, String trainerHandle) throws URISyntaxException {
        return new URI("organizations/" + baseOrganisation + "/members/" + trainerHandle + "/workspaces");
    }
}
