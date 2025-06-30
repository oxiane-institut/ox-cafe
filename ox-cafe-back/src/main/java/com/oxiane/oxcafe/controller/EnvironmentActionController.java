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

import com.oxiane.oxcafe.dto.ActionResponseDTO;
import com.oxiane.oxcafe.dto.StatusDTO;
import com.oxiane.oxcafe.mapper.ActionResponseMapper;
import com.oxiane.oxcafe.service.EnvironmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/environments")
@PreAuthorize("hasRole('OWNER')")
@Tag(name = "Environment actions", description = "Endpoints to manage actions on environments")
public class EnvironmentActionController {

    private final EnvironmentService environmentService;

    private final ActionResponseMapper actionResponseMapper;

    public EnvironmentActionController(EnvironmentService environmentService, ActionResponseMapper actionResponseMapper) {
        this.environmentService = environmentService;
        this.actionResponseMapper = actionResponseMapper;
    }

    @PostMapping("/{id}/stop")
    @Operation(summary = "Stop one environment by id",
            description = "Stop the environment and trainee vms.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Stop order has been send and accepted."),
            @ApiResponse(responseCode = "204", description = "No environment found."),
    })
    public ResponseEntity<?> stopEnvironmentById(@PathVariable Long id) {

        return environmentService.stopEnvironmentById(id)
                .map(actionResponse -> {
                    ActionResponseDTO dto = actionResponseMapper.toDto(actionResponse);
                    return ResponseEntity.status(HttpStatus.ACCEPTED).body(dto);
                })
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PostMapping("/{id}/start")
    @Operation(summary = "Start one environment by id",
            description = "Start the environment and trainee vms.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Start order has been send and accepted."),
            @ApiResponse(responseCode = "204", description = "No environment found."),
    })
    public ResponseEntity<?> startEnvironmentById(@PathVariable Long id) {

        return environmentService.startEnvironmentById(id)
                .map(actionResponse -> {
                    ActionResponseDTO dto = actionResponseMapper.toDto(actionResponse);
                    return ResponseEntity.status(HttpStatus.ACCEPTED).body(dto);
                })
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PostMapping("/{id}/delete")
    @Operation(summary = "Delete one environment by id",
            description = "Delete the environment and trainee vms.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Delete order has been send and accepted."),
            @ApiResponse(responseCode = "204", description = "No environment found."),
    })
    public ResponseEntity<?> deleteEnvironmentById(@PathVariable Long id) {

        return environmentService.deleteEnvironmentById(id)
                .map(actionResponse -> {
                    ActionResponseDTO dto = actionResponseMapper.toDto(actionResponse);
                    return ResponseEntity.status(HttpStatus.ACCEPTED).body(dto);
                })
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PostMapping("/{idEnvironment}/vm/{idTraineeVM}/start")
    @Operation(summary = "Start one trainee vm by ids",
            description = "Start trainee vm.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Start order has been send and accepted."),
            @ApiResponse(responseCode = "204", description = "No environment found."),
    })
    public ResponseEntity<?> startTraineeEnvironmentByIds(@PathVariable Long idEnvironment, @PathVariable String idTraineeVM) {

        return environmentService.startTraineeVMById(idEnvironment, idTraineeVM)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PostMapping("/{idEnvironment}/vm/{idTraineeVM}/stop")
    @Operation(summary = "Stop one trainee vm by ids",
            description = "Stop trainee vms.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stop order has been send and accepted."),
            @ApiResponse(responseCode = "204", description = "No environment found."),
    })
    public ResponseEntity<?> stopTraineeEnvironmentByIds(@PathVariable Long idEnvironment, @PathVariable String idTraineeVM) {

        return environmentService.stopTraineeVMById(idEnvironment, idTraineeVM)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PostMapping("/{idEnvironment}/vm/{idTraineeVM}/delete")
    @Operation(summary = "Delete one trainee vm by ids",
            description = "Delete trainee vm.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Delete order has been send and accepted."),
            @ApiResponse(responseCode = "204", description = "No environment found."),
    })
    public ResponseEntity<?> deleteTraineeEnvironmentByIds(@PathVariable Long idEnvironment, @PathVariable String idTraineeVM) {

        return environmentService.deleteTraineeVMById(idEnvironment, idTraineeVM)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PutMapping("/{id}/state")
    @Operation(summary = "Stop one environment by id",
            description = "Stop the environment and trainee vms.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Stop order has been send and accepted."),
            @ApiResponse(responseCode = "204", description = "No environment found."),
    })
    public ResponseEntity<?> requestEnvironmentState(@PathVariable Long id, @RequestBody StatusDTO expectedStateDTO) {
        return switch (expectedStateDTO.getStatus()) {
            case RUNNING -> environmentService.startEnvironmentById(id)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.noContent().build());
            case STOPPING -> environmentService.stopEnvironmentById(id)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.noContent().build());
            default -> ResponseEntity.badRequest()
                    .body("Unsupported state: " + expectedStateDTO.getStatus());
        };

    }

}
