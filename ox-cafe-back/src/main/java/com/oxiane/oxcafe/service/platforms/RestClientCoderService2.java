package com.oxiane.oxcafe.service.platforms;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationRequestDTO;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import com.oxiane.oxcafe.exception.ApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.io.IOException;
import java.net.URL;

@Service
public class RestClientCoderService2 {

    @Value("${admincoder.basetoken}")
    private String basetoken;

    private final RestClient restClient;
    private static final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

    public RestClientCoderService2(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public EnvironmentCreationResponseDTO createWorkspace(EnvironmentCreationRequestDTO dto, URL url) throws IOException, ApiException {
        try {
            return restClient.post()
                    .uri(url.toString())
                    .header("Coder-Session-Token", basetoken)
                    .body(dto)
                    .retrieve()
                    .onStatus(status -> !status.is2xxSuccessful(), (request, response) -> {
                        String bodyStr = new String(response.getBody().readAllBytes());
                        throw new ApiException(response.getStatusCode().value(), bodyStr);
                    })
                    .body(EnvironmentCreationResponseDTO.class);
        } catch (Exception e) {
            throw new IOException("Error executing request", e);
        }
    }
}