package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.service.EnvironmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/environments")
@PreAuthorize("hasRole('OWNER')")
@Tag(name = "Environments", description = "Endpoints to manage environments")
public class EnvironmentController {

    private static final Logger logger = LoggerFactory.getLogger(EnvironmentController.class);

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
    @PreAuthorize("hasRole('OWNER')")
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
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<List<EnvironmentDTO>> getEnvironments() {
        List<EnvironmentDTO> environments = environmentService.getEnvironments()
                .stream()
                .sorted(Comparator.comparing(EnvironmentDTO::getStartdate).reversed()
                        .thenComparing(EnvironmentDTO::getStarttime, Comparator.reverseOrder())
                        .thenComparing(EnvironmentDTO::getName, Comparator.reverseOrder())
                )
                .toList();

        return ResponseEntity.ok(environments);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get one environments",
            description = "Fetches a list of all environments from the system.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the environment."),
            @ApiResponse(responseCode = "204", description = "No environment found."),
    })
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<EnvironmentDTO> getEnvironmentById(@PathVariable Long id) {
        return environmentService.getEnvironmentDTOById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

}
