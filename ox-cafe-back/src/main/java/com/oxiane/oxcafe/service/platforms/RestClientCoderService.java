package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.dto.coder.EnvironmentCreationRequestDTO;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import com.oxiane.oxcafe.exception.ApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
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

    public EnvironmentCreationResponseDTO createWorkspace(EnvironmentCreationRequestDTO dto, URL url) throws ApiException {
        try {
            return restClient.post()
                    .uri(url.toURI())
                    .header("Coder-Session-Token", basetoken)
                    .body(dto)
                    .retrieve()
                    .body(EnvironmentCreationResponseDTO.class);
        } catch (RestClientResponseException e) {
            throw new ApiException(e.getStatusCode().value(), e.getResponseBodyAsString());
        } catch (URISyntaxException e) {
            throw new ApiException(500, e.getMessage());
        }
    }
}