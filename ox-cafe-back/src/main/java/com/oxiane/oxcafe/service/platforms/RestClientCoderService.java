package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.dto.coder.EnvironmentCreationRequestDTO;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.model.Environment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

@Service
public class RestClientCoderService {

    @Value("${admincoder.basetoken}")
    private String basetoken;

    private final RestClient restClient;

    public RestClientCoderService(RestClient.Builder builder) {
        this.restClient = builder
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public EnvironmentCreationResponseDTO createWorkspace(EnvironmentCreationRequestDTO dto, URI uri) throws ApiException {
        try {
            return restClient.post()
                    .uri(uri)
                    .header("Coder-Session-Token", basetoken)
                    .body(dto)
                    .retrieve()
                    .body(EnvironmentCreationResponseDTO.class);
        } catch (RestClientResponseException e) {
            throw new ApiException(e.getStatusCode().value(), e.getResponseBodyAsString());
        }
    }

    public EnvironmentCreationResponseDTO getWorkspaceByUserAndName(URI uri) {
        try {
            return restClient.get()
                    .uri(uri)
                    .header("Coder-Session-Token", basetoken)
                    .retrieve()
                    .body(EnvironmentCreationResponseDTO.class);
        } catch (RestClientResponseException e) {
            throw new ApiException(e.getStatusCode().value(), e.getResponseBodyAsString());
        }
    }
}