/*
 *  Copyright 2025 OXiane Institut
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.oxiane.oxcafe.dto.coder.CreateUserRequestWithOrgsDTO;
import com.oxiane.oxcafe.dto.coder.CreateWorkspaceRequestDTO;
import com.oxiane.oxcafe.dto.coder.elements.*;
import com.oxiane.oxcafe.dto.coder.responses.BuildInfoResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.UpdateCheckResponseDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspaceDTO;
import com.oxiane.oxcafe.dto.coder.responses.WorkspacesDTO;
import com.oxiane.oxcafe.dto.coder.security.AuthRequestDTO;
import com.oxiane.oxcafe.dto.coder.security.CoderAuthResponseDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.service.ErrorResponse;
import com.oxiane.oxcafe.utils.UrlBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;

import static com.oxiane.oxcafe.Constants.CODER_SESSION_TOKEN_KEY;
import static com.oxiane.oxcafe.Constants.PARENT_WORKSPACE_NAME;

@Service
public class CoderApiClient {

    private static final Logger logger = LoggerFactory.getLogger(CoderApiClient.class);
    private final RestClient restClient;
    @Value("${admincoder.coderapibaseurl}")
    private String coderApiBaseUrl;
    @Value("${admincoder.baseorganisation}")
    private String baseOrganisation;

    public CoderApiClient(RestClient.Builder builder) {
        this.restClient = builder
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    private static void logApiError(RestClientResponseException e) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            ErrorResponse errorResponse = mapper.readValue(e.getResponseBodyAsString(), ErrorResponse.class);
            logger.error("Erreur de l'API Coder : {}", errorResponse.getMessage());
        } catch (IOException ioException) {
            logger.error("Erreur brute reçue de l'API : {}", e.getResponseBodyAsString());
        }
    }

    WorkspaceDTO createWorkspace(CreateWorkspaceRequestDTO dto, String parentWorkspaceName, String currentTrainerHandle, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, parentWorkspaceName))
                    .resolve("organizations/")
                    .resolve(baseOrganisation + "/")
                    .resolve("members/")
                    .resolve(currentTrainerHandle + "/")
                    .resolve("workspaces");
            return restClient.post()
                    .uri(uri)
                    .header(CODER_SESSION_TOKEN_KEY, token)
                    .body(dto)
                    .retrieve()
                    .body(WorkspaceDTO.class);
        } catch (RestClientResponseException e) {
            throw new ApiException(e.getStatusCode().value(), e.getResponseBodyAsString());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    Optional<WorkspacesDTO> getAllWorkspaces(String parentWorkspaceName, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, parentWorkspaceName))
                    .resolve("workspaces");
            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .header(CODER_SESSION_TOKEN_KEY, token)
                    .retrieve()
                    .body(WorkspacesDTO.class));
        } catch (RestClientResponseException e) {
            logApiError(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    Optional<WorkspaceDTO> getWorkspace(String parentWorkspaceName, String workspaceId, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, parentWorkspaceName))
                    .resolve("workspaces/" + workspaceId);
            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .header(CODER_SESSION_TOKEN_KEY, token)
                    .retrieve()
                    .body(WorkspaceDTO.class));
        } catch (RestClientResponseException e) {
            logApiError(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }


    Optional<BuildInfoResponseDTO> getBuildInfo(String workspaceName) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("buildinfo");
            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(BuildInfoResponseDTO.class));
        } catch (RestClientResponseException e) {
            logApiError(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    Optional<UpdateCheckResponseDTO> getUpdateCheck(String workspaceName) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("updatecheck");
            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .retrieve()
                    .body(UpdateCheckResponseDTO.class));
        } catch (RestClientResponseException e) {
            logApiError(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    Optional<UserDTO> createNewUser(CreateUserRequestWithOrgsDTO dto, String workspaceName, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("users");

            return Optional.ofNullable(
                    restClient.post()
                            .uri(uri)
                            .header(CODER_SESSION_TOKEN_KEY, token)
                            .body(dto)
                            .retrieve()
                            .body(UserDTO.class)
            );

        } catch (RestClientResponseException e) {
            throw new ApiException(e.getStatusCode().value(), e.getResponseBodyAsString());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    Optional<UserDTO> getUserByUserName(String username, String workspaceName, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("users/")
                    .resolve(username);

            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .header(CODER_SESSION_TOKEN_KEY, token)
                    .retrieve()
                    .body(UserDTO.class));
        } catch (RestClientResponseException e) {
            logApiError(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    Optional<RolesDTO> getRolesByUserName(String username, String workspaceName, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("users/")
                    .resolve(username + "/")
                    .resolve("roles");

            return Optional.ofNullable(restClient.get()
                    .uri(uri)
                    .header(CODER_SESSION_TOKEN_KEY, token)
                    .retrieve()
                    .body(RolesDTO.class));
        } catch (RestClientResponseException e) {
            logApiError(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    Optional<UserDTO> updateRolesByUserName(UpdateRolesDTO dto, String username, String workspaceName, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("users/")
                    .resolve(username + "/")
                    .resolve("roles");

            return Optional.ofNullable(restClient.put()
                    .uri(uri)
                    .header(CODER_SESSION_TOKEN_KEY, token)
                    .body(dto)
                    .retrieve()
                    .body(UserDTO.class));
        } catch (RestClientResponseException e) {
            logApiError(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    List<TemplateDTO> getTemplates(URI uri, String token) {
        try {
            TemplateDTO[] templates = Objects.requireNonNull(
                    restClient.get()
                            .uri(uri)
                            .header(CODER_SESSION_TOKEN_KEY, token)
                            .retrieve()
                            .body(TemplateDTO[].class)
            );
            return Arrays.asList(templates);
        } catch (RestClientResponseException e) {
            logApiError(e);
            return Collections.emptyList();
        }
    }


    CoderAuthResponseDTO authentification(AuthRequestDTO authRequestDTO, String workspaceName) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("users/")
                    .resolve("login");

            return restClient.post()
                    .uri(uri)
                    .body(authRequestDTO)
                    .retrieve()
                    .body(CoderAuthResponseDTO.class);
        } catch (RestClientResponseException e) {
            throw new ApiException(e.getStatusCode().value(), e.getResponseBodyAsString());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    Optional<UserDTO> getCurrentUserByToken(String coderToken) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, PARENT_WORKSPACE_NAME)).resolve("users/me");
            return Optional.ofNullable(
                    restClient.get()
                            .uri(uri)
                            .header(CODER_SESSION_TOKEN_KEY, coderToken)
                            .retrieve()
                            .body(UserDTO.class)
            );
        } catch (RestClientResponseException e) {
            logApiError(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        return Optional.empty();
    }

    void postActionToWorkspace(String actionValue, String workspaceName, String platformId, String token) {
        try {
            URI uri = new URI(UrlBuilder.resolveBaseUrl(coderApiBaseUrl, workspaceName))
                    .resolve("workspaces/")
                    .resolve(platformId + "/")
                    .resolve("builds");

            WorkspaceTransitionDTO workspaceTransitionDTO = new WorkspaceTransitionDTO(actionValue);

            restClient.post()
                    .uri(uri)
                    .header(CODER_SESSION_TOKEN_KEY, token)
                    .body(workspaceTransitionDTO)
                    .retrieve()
                    .body(Object.class);

        } catch (RestClientResponseException e) {
            throw new ApiException(e.getStatusCode().value(), e.getResponseBodyAsString());
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

}