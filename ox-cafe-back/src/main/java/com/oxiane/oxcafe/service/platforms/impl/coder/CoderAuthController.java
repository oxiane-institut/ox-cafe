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

import com.oxiane.oxcafe.dto.coder.security.AuthRequestDTO;
import com.oxiane.oxcafe.dto.coder.security.CoderAuthResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.oxiane.oxcafe.Constants.PARENT_WORKSPACE_NAME;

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
            summary = "Post credential to authenticate to OX-Cafe",
            description = "Receives token"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Authentification ok, receives token"),
            @ApiResponse(responseCode = "401", description = "Bad credential")
    })
    public ResponseEntity<CoderAuthResponseDTO> login(@RequestBody AuthRequestDTO request) {
        return ResponseEntity.ok(coderAuthService.authenticate(request.getEmail(), request.getPassword(), PARENT_WORKSPACE_NAME));
    }
}
