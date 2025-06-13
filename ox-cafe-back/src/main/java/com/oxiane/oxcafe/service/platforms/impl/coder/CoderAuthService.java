package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.dto.coder.security.AuthRequestDTO;
import com.oxiane.oxcafe.dto.coder.security.CoderAuthResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class CoderAuthService {

    private final CoderApiClient coderApiClient;

    public CoderAuthService(CoderApiClient coderApiClient) {
        this.coderApiClient = coderApiClient;
    }

    CoderAuthResponseDTO authenticate(String email, String password, String workspace) {
        AuthRequestDTO authRequestDTO = new AuthRequestDTO(email, password);
        return coderApiClient.authentification(authRequestDTO, workspace);
    }
}
