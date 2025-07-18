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
package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.service.EnvironmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/environments")
@PreAuthorize("hasRole('OWNER')")
@Tag(name = "Environments", description = "Endpoints to manage environments")
public class EnvironmentController {

    private final EnvironmentService environmentService;

    public EnvironmentController(EnvironmentService environmentService) {
        this.environmentService = environmentService;
    }

    @PostMapping
    @Operation(
            summary = "Create a new environment",
            description = "Create a environment from data from the DTO"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Creation order has been send and accepted"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    public ResponseEntity<?> createEnvironment(@Valid @RequestBody EnvironmentPayload environmentPayload, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        EnvironmentDTO created = environmentService.create(environmentPayload);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    @Operation(summary = "Get all environments",
            description = "Fetches a list of all environments from the system.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the list of environments."),
    })
    public ResponseEntity<List<EnvironmentDTO>> getEnvironments(@RequestParam(defaultValue = "false") boolean includeAbsent) {
        List<EnvironmentDTO> environments = environmentService.getEnvironments(includeAbsent)
                .stream()
                .toList();

        return ResponseEntity.ok(environments);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one environment",
            description = "Fetches a environment from the system.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the environment."),
            @ApiResponse(responseCode = "404", description = "No environment found."),
    })
    public ResponseEntity<EnvironmentDTO> getEnvironmentById(@PathVariable Long id) {
        return environmentService.getEnvironmentDTOById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_PDF_VALUE)
    @Operation(summary = "Télécharger l’environnement au format PDF")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "PDF généré avec succès."),
            @ApiResponse(responseCode = "404", description = "Aucun environnement trouvé."),
    })
    public ResponseEntity<byte[]> getEnvironmentAsPdf(@PathVariable Long id) {
        Optional<byte[]> optionalPdf = environmentService.getEnvironmentPDFById(id);

        return optionalPdf
                .map(pdf -> ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_PDF)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=environment-" + id + ".pdf")
                        .body(pdf))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping(value = "/{id}", produces = MediaType.TEXT_HTML_VALUE)
    @Operation(summary = "Télécharger l’environnement au format HTML")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "HTML généré avec succès."),
            @ApiResponse(responseCode = "404", description = "Aucun environnement trouvé."),
    })
    public ResponseEntity<byte[]> getEnvironmentAsHtml(@PathVariable Long id) {
        Optional<byte[]> optionalPdf = environmentService.getEnvironmentHtmlById(id);

        return optionalPdf
                .map(pdf -> ResponseEntity.ok()
                        .contentType(MediaType.TEXT_HTML)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=environment-" + id + ".html")
                        .body(pdf))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
