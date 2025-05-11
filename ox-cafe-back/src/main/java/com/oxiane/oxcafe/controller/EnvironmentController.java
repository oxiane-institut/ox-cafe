package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.dto.coder.EnvironmentCreatedEventDTO;
import com.oxiane.oxcafe.service.EnvironmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/environments")
@Tag(name = "Environments", description = "Endpoints to manage environments")
public class EnvironmentController {

    @Autowired
    private EnvironmentService environmentService;

    @PostMapping
    @Operation(
            summary = "Create a new environment",
            description = "Create a environment from data from the DTO"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Creation order has been send and accepted"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    public ResponseEntity<?> create(@Valid @RequestBody EnvironmentPayload environmentPayload, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(bindingResult.getAllErrors());
        }

        EnvironmentDTO returnEnvironmentDTO = environmentService.create(environmentPayload);

        return ResponseEntity.status(HttpStatus.CREATED).body(returnEnvironmentDTO);
    }


    @GetMapping
    @Operation(summary = "Get all environments",
            description = "Fetches a list of all environments from the system.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the list of environments."),
            @ApiResponse(responseCode = "204", description = "No environments found."),
    })
    public ResponseEntity<List<EnvironmentDTO>> getAll() {
        List<EnvironmentDTO> environments = environmentService.getAll();

        if (environments.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(environments, HttpStatus.OK);
    }

    @PutMapping("/{name}")
    @Operation(
            summary = "Callback for environment creation confirmation",
            description = "Receives information from a third-party system when the named environment has been successfully created."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Environment successfully registered"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    public ResponseEntity<?> environmentCreatedCallback(@PathVariable String name, @Valid @RequestBody EnvironmentCreatedEventDTO environmentCreatedEventDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(bindingResult.getAllErrors());
        }

        // @TODO : add data to environment JIRA OXI-83

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
