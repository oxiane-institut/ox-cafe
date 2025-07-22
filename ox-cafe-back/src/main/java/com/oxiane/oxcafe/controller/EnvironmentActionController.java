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
import com.oxiane.oxcafe.controller.stategy.trainee.TraineeVmActionStrategyFactory;
import com.oxiane.oxcafe.dto.ActionResponseDTO;
import com.oxiane.oxcafe.dto.AddTraineeDTO;
import com.oxiane.oxcafe.model.Environment;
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

    private final EnvironmentActionStrategyFactory strategyFactory;
    private final TraineeVmActionStrategyFactory traineeVmActionStrategyFactory;

    public EnvironmentActionController(EnvironmentActionStrategyFactory strategyFactory, TraineeVmActionStrategyFactory traineeVmActionStrategyFactory) {
        this.strategyFactory = strategyFactory;
        this.traineeVmActionStrategyFactory = traineeVmActionStrategyFactory;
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

    @PutMapping("/{idEnvironment}/vm/{idTraineeVM}/state")
    public ResponseEntity<ActionResponseDTO> requestTraineeEnvironmentState(
            @PathVariable Long idEnvironment,
            @PathVariable String idTraineeVM,
            @RequestParam String target) {

        try {
            Environment.Status status = Environment.Status.valueOf(target.toUpperCase());

            return traineeVmActionStrategyFactory.getStrategy(status)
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
    public ResponseEntity<ActionResponseDTO> requestTraineeAdding(@PathVariable Long idEnvironment, @RequestBody AddTraineeDTO addTraineeDTO) {
        ActionResponseDTO dto = new ActionResponseDTO();
        dto.setMessage(addTraineeDTO.getEmail());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(dto);
    }

}
