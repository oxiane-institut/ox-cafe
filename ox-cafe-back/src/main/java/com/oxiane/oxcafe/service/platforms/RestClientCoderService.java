package com.oxiane.oxcafe.service.platforms;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationRequestDTO;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import com.oxiane.oxcafe.dto.coder.details.WorkspaceResponseDTO;
import com.oxiane.oxcafe.dto.coder.dto.BuildInfoResponseDTO;
import com.oxiane.oxcafe.dto.coder.dto.UpdateCheckResponseDTO;
import com.oxiane.oxcafe.exception.ApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.Optional;

@Service
public class RestClientCoderService {

    @Value("${admincoder.basetoken}")
    private String baseToken;

    @Value("${admincoder.basetoken}")
    private String adminToken;

    @Value("${admincoder.baseurl}")
    private URI baseurl;

    private final RestClient restClient;

    public RestClientCoderService(RestClient.Builder builder) {
        this.restClient = builder
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public EnvironmentCreationResponseDTO createWorkspace(EnvironmentCreationRequestDTO dto, URI uri) {
        try {
            return restClient.post()
                    .uri(uri)
                    .header("Coder-Session-Token", baseToken)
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
                    .header("Coder-Session-Token", baseToken)
                    .retrieve()
                    .body(EnvironmentCreationResponseDTO.class);
        } catch (RestClientResponseException e) {
            throw new ApiException(e.getStatusCode().value(), e.getResponseBodyAsString());
        }
    }

//    public Optional<WorkspaceDTO> getCoderEnvironmentDetails(URI uri) {
//        try {
//            WorkspaceDTO workspace = restClient.get()
//                    .uri(uri)
//                    .header("Coder-Session-Token", baseToken)
//                    .retrieve()
//                    .body(WorkspaceDTO.class);
//
//            assert workspace != null;
//            return Optional.of(workspace);
//
//        } catch (RestClientResponseException e) {
//            try {
//                ObjectMapper mapper = new ObjectMapper();
//                ErrorResponse errorResponse = mapper.readValue(e.getResponseBodyAsString(), ErrorResponse.class);
//                System.err.println("Erreur de l'API Coder : " + errorResponse.getMessage());
//                return Optional.empty();
//            } catch (IOException ioException) {
//                System.err.println("Erreur brute reçue de l'API : " + e.getResponseBodyAsString());
//                return Optional.empty();
//            }
//        }
//    }

    public Optional<WorkspaceResponseDTO> getAllWorkspaces(URI uri) {
        try {
            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .header("Coder-Session-Token", adminToken)
                    .retrieve()
                    .body(WorkspaceResponseDTO.class));
        } catch (RestClientResponseException e) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                ErrorResponse errorResponse = mapper.readValue(e.getResponseBodyAsString(), ErrorResponse.class);
                System.err.println("Erreur de l'API Coder : " + errorResponse.getMessage());
                return Optional.empty();
            } catch (IOException ioException) {
                System.err.println("Erreur brute reçue de l'API : " + e.getResponseBodyAsString());
                return Optional.empty();
            }
        }
    }

    public Optional<BuildInfoResponseDTO> getBuildInfo(URI uri) {
        try {
            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(BuildInfoResponseDTO.class));
        } catch (RestClientResponseException e) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                ErrorResponse errorResponse = mapper.readValue(e.getResponseBodyAsString(), ErrorResponse.class);
                System.err.println("Erreur de l'API Coder : " + errorResponse.getMessage());
                return Optional.empty();
            } catch (IOException ioException) {
                System.err.println("Erreur brute reçue de l'API : " + e.getResponseBodyAsString());
                return Optional.empty();
            }
        }
    }

    public Optional<UpdateCheckResponseDTO> getUpdateCheck(URI uri) {
        try {
            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(UpdateCheckResponseDTO.class));
        } catch (RestClientResponseException e) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                ErrorResponse errorResponse = mapper.readValue(e.getResponseBodyAsString(), ErrorResponse.class);
                System.err.println("Erreur de l'API Coder : " + errorResponse.getMessage());
                return Optional.empty();
            } catch (IOException ioException) {
                System.err.println("Erreur brute reçue de l'API : " + e.getResponseBodyAsString());
                return Optional.empty();
            }
        }
    }
}