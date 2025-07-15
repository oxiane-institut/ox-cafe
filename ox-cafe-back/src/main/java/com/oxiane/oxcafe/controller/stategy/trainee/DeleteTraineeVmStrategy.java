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
package com.oxiane.oxcafe.controller.stategy.trainee;

import com.oxiane.oxcafe.dto.ActionResponseDTO;
import com.oxiane.oxcafe.mapper.ActionResponseMapper;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.EnvironmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class DeleteTraineeVmStrategy implements TraineeVmActionStrategy {

    private final EnvironmentService environmentService;
    private final ActionResponseMapper actionResponseMapper;

    public DeleteTraineeVmStrategy(EnvironmentService environmentService, ActionResponseMapper actionResponseMapper) {
        this.environmentService = environmentService;
        this.actionResponseMapper = actionResponseMapper;
    }

    @Override
    public Environment.Status getTargetStatus() {
        return Environment.Status.DELETED;
    }

    @Override
    public ResponseEntity<ActionResponseDTO> apply(Long idEnvironment, String idTraineeVM) {
        return environmentService.deleteTraineeVMById(idEnvironment, idTraineeVM)
                .map(response -> ResponseEntity.status(HttpStatus.ACCEPTED).body(actionResponseMapper.toDto(response)))
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }
}
