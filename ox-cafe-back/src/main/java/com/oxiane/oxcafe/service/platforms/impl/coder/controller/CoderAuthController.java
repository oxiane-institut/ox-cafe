package com.oxiane.oxcafe.service.platforms.impl.coder.controller;

import com.oxiane.oxcafe.dto.coder.security.AuthRequestDTO;
import com.oxiane.oxcafe.dto.coder.security.CoderAuthResponseDTO;
import com.oxiane.oxcafe.service.platforms.impl.coder.security.CoderAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authenticate", description = "Endpoint to authenticate")
public class CoderAuthController {

    private final CoderAuthService coderAuthService;

    public CoderAuthController(CoderAuthService coderAuthService) {
        this.coderAuthService = coderAuthService;
    }

    @PostMapping("/login")
    @Operation(
            summary = "Post credential to authenticate to OX Cafe",
            description = "Receives token"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Authentification ok, receives token"),
            @ApiResponse(responseCode = "401", description = "Bad credential")
    })
    public ResponseEntity<CoderAuthResponseDTO> login(@RequestBody AuthRequestDTO request) {
        return ResponseEntity.ok(coderAuthService.authenticate(request.getEmail(), request.getPassword(), "coder"));
    }
}
