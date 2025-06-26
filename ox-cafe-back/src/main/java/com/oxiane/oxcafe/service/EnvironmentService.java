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
package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.mapper.EnvironmentMapper;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.repository.EnvironmentRepository;
import com.oxiane.oxcafe.service.platforms.Platform;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EnvironmentService {

    private final EnvironmentMapper environmentMapper;
    private final EnvironmentRepository environmentRepository;
    private final Platform platform;

    public EnvironmentService(EnvironmentMapper environmentMapper, EnvironmentRepository environmentRepository, Platform platform) {
        this.environmentMapper = environmentMapper;
        this.environmentRepository = environmentRepository;
        this.platform = platform;
    }

    private Environment updateStatus(Environment env, Map<Long, Environment.Status> environmentStatusMap) {
        env.setStatus(
                environmentStatusMap.getOrDefault(
                        env.getId(), Environment.Status.UNFOUND)
        );
        return env;
    }

    public EnvironmentDTO create(EnvironmentPayload environmentPayload) {
        Environment environment = environmentMapper.toEntity(environmentPayload);
        environment = save(platform.createEnvironment(environment));

        return environmentMapper.toDto(environment);
    }

    public List<EnvironmentDTO> getEnvironments(boolean includeAbsent) {
        List<Environment> environments = environmentRepository.findAll();
        Map<Long, Environment.Status> environmentStatusMap = platform.getStatus(environments);

        return environments.stream()
                .map(env -> updateStatus(env, environmentStatusMap))
                .filter(env -> includeAbsent || env.getStatus() != Environment.Status.UNFOUND)
                .map(environmentMapper::toDto)
                .toList();
    }

    public Optional<EnvironmentDTO> getEnvironmentDTOById(Long id) {
        return environmentRepository.findById(id)
                .map(environment -> {
                    environment.setStatus(platform.getStatus(environment));
                    environment.setRelease(platform.getRelease(environment.getName()));
                    if (environment.needToBeCompleted()) {
                        environment = platform.completeEnvironment(environment);
                        environmentRepository.save(environment);
                    }
                    environment.setActions(platform.getAvailableActions(environment));
                    environment.addTraineesEnvironments(platform.getTraineesEnvironments(environment));

                    return environmentMapper.toDto(environment);
                });
    }

    private Environment save(Environment environment) {
        return environmentRepository.save(environment);
    }

    public Optional<Environment> stopEnvironmentById(Long id) {
        return environmentRepository.findById(id)
                .map(platform::stopEnvironmentById);
    }

    public Optional<Environment> startEnvironmentById(Long id) {
        return environmentRepository.findById(id)
                .map(platform::startEnvironmentById);
    }

    public Optional<Environment> deleteEnvironmentById(Long id) {
        return environmentRepository.findById(id)
                .map(platform::deleteEnvironmentById);
    }

    public Optional<Environment> stopTraineeVMById(Long idEnvironment, String idTraineeVM) {
        return environmentRepository.findById(idEnvironment)
                .map(env -> platform.stopTraineeVMById(env, idTraineeVM));
    }

    public Optional<Environment> startTraineeVMById(Long idEnvironment, String idTraineeVM) {
        return environmentRepository.findById(idEnvironment)
                .map(env -> platform.startTraineeVMById(env, idTraineeVM));
    }

    public Optional<Environment> deleteTraineeVMById(Long idEnvironment, String idTraineeVM) {
        return environmentRepository.findById(idEnvironment)
                .map(env -> platform.deleteTraineeVMById(env, idTraineeVM));
    }
}
