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

import com.oxiane.oxcafe.controller.stategy.env.EnvironmentActionStrategyFactory;
import com.oxiane.oxcafe.controller.stategy.trainee.TraineeActionStrategyFactory;
import com.oxiane.oxcafe.dto.ActionResponseDTO;
import com.oxiane.oxcafe.dto.AddTraineeDTO;
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.mapper.ActionResponseMapper;
import com.oxiane.oxcafe.model.ActionResponse;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.EnvironmentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/environments")
@PreAuthorize("hasRole('OWNER')")
@Tag(name = "Environment actions", description = "Endpoints to manage actions on environments")
public class EnvironmentActionController {

    private final EnvironmentActionStrategyFactory strategyFactory;
    private final TraineeActionStrategyFactory traineeActionStrategyFactory;
    private final EnvironmentService environmentService;
    private final ActionResponseMapper actionResponseMapper;

    public EnvironmentActionController(EnvironmentActionStrategyFactory strategyFactory, TraineeActionStrategyFactory traineeActionStrategyFactory, EnvironmentService environmentService, ActionResponseMapper actionResponseMapper) {
        this.strategyFactory = strategyFactory;
        this.traineeActionStrategyFactory = traineeActionStrategyFactory;
        this.environmentService = environmentService;
        this.actionResponseMapper = actionResponseMapper;
    }

    @PutMapping("/{idEnvironment}/state")
    public ResponseEntity<ActionResponseDTO> requestEnvironmentState(@PathVariable Long idEnvironment, @RequestParam String target) {
        try {
            Environment.Status status = Environment.Status.valueOf(target.toUpperCase());

            return strategyFactory.getStrategy(status)
                    .map(strategy -> strategy.apply(idEnvironment))
                    .orElseGet(() -> getErrorResponseForUnsupportedState(target)
                    );

        } catch (IllegalArgumentException e) {
            return getErrorResponseForUnsupportedState(target);
        }
    }

    @PutMapping("/{idEnvironment}/trainees/{idTraineeVM}/state")
    public ResponseEntity<ActionResponseDTO> requestTraineeEnvironmentState(
            @PathVariable Long idEnvironment,
            @PathVariable String idTraineeVM,
            @RequestParam String target) {

        try {
            Environment.Status status = Environment.Status.valueOf(target.toUpperCase());

            return traineeActionStrategyFactory.getStrategy(status)
                    .map(strategy -> strategy.apply(idEnvironment, idTraineeVM))
                    .orElseGet(() -> getErrorResponseForUnsupportedState(target));
        } catch (IllegalArgumentException e) {
            return getErrorResponseForUnsupportedState(target);
        }
    }

    private ResponseEntity<ActionResponseDTO> getErrorResponseForUnsupportedState(String target) {
        ActionResponseDTO dto = new ActionResponseDTO();
        dto.setMessage("Unsupported state: " + target);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }

    @PostMapping("/{idEnvironment}/trainees/add")
    public ResponseEntity<ActionResponseDTO> requestTraineeAdding(@PathVariable Long idEnvironment, @Valid @RequestBody AddTraineeDTO addTraineeDTO, BindingResult bindingResult) {
        ActionResponseDTO dto = new ActionResponseDTO();

        if (bindingResult.hasErrors()) {
            dto.setMessage(bindingResult.getAllErrors().stream()
                    .map(DefaultMessageSourceResolvable::getDefaultMessage)
                    .reduce((msg1, msg2) -> msg1 + ", " + msg2)
                    .orElse("Invalid input"));
            return ResponseEntity.badRequest().body(dto);
        }
        
        try {
            Optional<ActionResponse> actionResponse = environmentService.addTraineeToEnvironment(idEnvironment, addTraineeDTO.getEmail());
            if (actionResponse.isEmpty()) throw new ApiException(HttpStatus.BAD_REQUEST.value(), "erreur inconnue");
            return ResponseEntity.ok(actionResponseMapper.toDto(actionResponse.get()));
        } catch (ApiException exp) {
            dto.setMessage(exp.getMessage());
            return ResponseEntity.status(exp.getStatusCode()).body(dto);
        }

    }

}
