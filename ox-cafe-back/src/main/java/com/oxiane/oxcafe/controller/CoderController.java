package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.dto.coder.CallbackCoderEnvironmentEventDTO;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.EnvironmentService;
import com.oxiane.oxcafe.utils.DtoUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coder-callback")
@Tag(name = "Coder", description = "Endpoints to manage environments data from coder")
public class CoderController {

    private final EnvironmentService environmentService;

    public CoderController(EnvironmentService environmentService) {
        this.environmentService = environmentService;
    }

    @PutMapping("/{environmentName}")
    @Operation(
            summary = "Callback for environment creation confirmation",
            description = "Receives information from a third-party system when the named environment has been successfully created."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Environment successfully registered"),
            @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    public ResponseEntity<?> createdCallback(@PathVariable String environmentName, @Valid @RequestBody CallbackCoderEnvironmentEventDTO callbackCoderEnvironmentEventDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(bindingResult.getAllErrors());
        }
        Environment environment = environmentService.addPlatformParams(environmentName, DtoUtils.toMap(callbackCoderEnvironmentEventDTO));
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
