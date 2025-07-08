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
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.EnvironmentService;
import com.oxiane.oxcafe.service.platforms.impl.coder.stategy.EnvironmentActionStrategyFactory;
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
    private final EnvironmentActionStrategyFactory strategyFactory;

    public EnvironmentActionController(EnvironmentService environmentService, EnvironmentActionStrategyFactory strategyFactory) {
        this.environmentService = environmentService;
        this.strategyFactory = strategyFactory;
    }

    @PutMapping("/{id}/state")
    public ResponseEntity<ActionResponseDTO> requestEnvironmentState(@PathVariable Long id, @RequestParam String target) {
        try {
            Environment.Status status = Environment.Status.valueOf(target.toUpperCase());

            return strategyFactory.getStrategy(status)
                    .map(strategy -> strategy.apply(id))
                    .orElseGet(() -> getErrorResponseForUnsupportedState(target)
                    );

        } catch (IllegalArgumentException e) {
            return getErrorResponseForUnsupportedState(target);
        }
    }

    private ResponseEntity<ActionResponseDTO> getErrorResponseForUnsupportedState(String target) {
        ActionResponseDTO dto = new ActionResponseDTO();
        dto.setMessage("Unsupported state: " + target);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }

    @PutMapping("/{idEnvironment}/vm/{idTraineeVM}/state")
    @Operation(summary = "Action on trainee VM",
            description = "Do action on the environment and trainee vms.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Action order has been send and accepted."),
            @ApiResponse(responseCode = "400", description = "No environment found."),
    })
    public ResponseEntity<?> requestTraineeEnvironmentState(@PathVariable Long idEnvironment, @PathVariable String idTraineeVM, @RequestParam String target) {
        try {
            Environment.Status status = Environment.Status.valueOf(target.toUpperCase());

            return switch (status) {
                case RUNNING -> startTraineeEnvironmentByIds(idEnvironment, idTraineeVM);
                case STOPPED -> stopTraineeEnvironmentByIds(idEnvironment, idTraineeVM);
                case DELETED -> deleteTraineeEnvironmentByIds(idEnvironment, idTraineeVM);
                default -> ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Unsupported state: " + target);
            };
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid target state: " + target);
        }
    }

    public ResponseEntity<?> startTraineeEnvironmentByIds(Long idEnvironment, String idTraineeVM) {

        return environmentService.startTraineeVMById(idEnvironment, idTraineeVM)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    public ResponseEntity<?> stopTraineeEnvironmentByIds(Long idEnvironment, String idTraineeVM) {

        return environmentService.stopTraineeVMById(idEnvironment, idTraineeVM)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    public ResponseEntity<?> deleteTraineeEnvironmentByIds(Long idEnvironment, String idTraineeVM) {

        return environmentService.deleteTraineeVMById(idEnvironment, idTraineeVM)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

}
