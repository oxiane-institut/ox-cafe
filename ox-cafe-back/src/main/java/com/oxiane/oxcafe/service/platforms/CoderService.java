package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.dto.coder.EnvironmentCreationRequestBodyDTO;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import com.oxiane.oxcafe.dto.coder.ParameterWorkspaceRequestDTO;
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

    private final OkHttpCoderService okHttpCoderService;

    private static final Logger logger = LoggerFactory.getLogger(CoderService.class);

    public CoderService(OkHttpCoderService okHttpCoderService) {
        this.okHttpCoderService = okHttpCoderService;
    }

    @Override
    public void createEnvironment(Environment environment) {
        EnvironmentCreationRequestBodyDTO environmentCreationRequestBodyDTO = getEnvironmentCreationRequestBodyDTO(environment);

        try {
            URL url = baseurl.resolve(getEnvironmentCreationURI(baseOrganisation, trainerhandle)).toURL();
            EnvironmentCreationResponseDTO responseDTO = okHttpCoderService.createWorkspace(environmentCreationRequestBodyDTO, url);
            logger.info("✅ Workspace créé : " + responseDTO.name());
        } catch (IOException e) {
            String msg = "🚨 Erreur réseau : " + e.getMessage();
            logger.error(msg);
            throw new RuntimeException(msg);
        } catch (URISyntaxException e) {
            String msg = "🚨 Erreur url : " + e.getMessage();
            logger.error(msg);
            throw new RuntimeException(msg);
        } catch (ApiException e) {
            String msg = "❌ Appel API échoué [" + e.getStatusCode() + "] : " + e.getBody();
            logger.error(msg);
            throw new RuntimeException(msg);
        }
    }

    private EnvironmentCreationRequestBodyDTO getEnvironmentCreationRequestBodyDTO(Environment environment) {
        return EnvironmentCreationRequestBodyDTO.builder()
                .automaticUpdates("always")
                .name(environment.getEnvironmentName())
                .templateId(templateId)
                .richParameterValues(List.of(
                        new ParameterWorkspaceRequestDTO("trainee_emails", String.join(",", environment.getTrainees())),
                        new ParameterWorkspaceRequestDTO("template_name", environment.getEnvironmentType())
                ))
                .build();
    }
}
