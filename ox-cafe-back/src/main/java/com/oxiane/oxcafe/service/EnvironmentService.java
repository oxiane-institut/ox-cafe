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
import com.oxiane.oxcafe.exception.ApiException;
import com.oxiane.oxcafe.mapper.EnvironmentMapper;
import com.oxiane.oxcafe.model.ActionResponse;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainee;
import com.oxiane.oxcafe.repository.EnvironmentRepository;
import com.oxiane.oxcafe.service.platforms.Platform;
import com.oxiane.oxcafe.service.rendering.HtmlService;
import com.oxiane.oxcafe.service.rendering.PdfService;
import com.oxiane.oxcafe.utils.PasswordGenerator;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class EnvironmentService {

    private final EnvironmentMapper environmentMapper;
    private final EnvironmentRepository environmentRepository;
    private final Platform platform;
    private final PdfService pdfService;
    private final HtmlService htmlService;

    public EnvironmentService(EnvironmentMapper environmentMapper, EnvironmentRepository environmentRepository, Platform platform, PdfService pdfService, HtmlService htmlService) {
        this.environmentMapper = environmentMapper;
        this.environmentRepository = environmentRepository;
        this.platform = platform;
        this.pdfService = pdfService;
        this.htmlService = htmlService;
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
        List<Environment> allEnvironments = environmentRepository.findAll();
        Map<Long, Environment.Status> statusMap = platform.getStatus(allEnvironments);

        List<Environment> updatedEnvironments = allEnvironments.stream()
                .map(env -> updateStatus(env, statusMap))
                .toList();

        List<Environment> presentEnvironments = updatedEnvironments.stream()
                .filter(env -> env.getStatus() != Environment.Status.UNFOUND)
                .sorted(byStartDateAscending())
                .toList();

        List<Environment> absentEnvironments = includeAbsent
                ? updatedEnvironments.stream()
                .filter(env -> env.getStatus() == Environment.Status.UNFOUND)
                .sorted(byStartDateDescending())
                .toList()
                : List.of();

        return Stream.concat(presentEnvironments.stream(), absentEnvironments.stream())
                .map(environmentMapper::toDto)
                .toList();
    }

    private Comparator<Environment> byStartDateDescending() {
        return Comparator.comparing((Environment env) -> {
            LocalDate date = env.getStartDate();
            return date != null ? date : LocalDate.MIN;
        }).reversed();
    }

    private Comparator<Environment> byStartDateAscending() {
        return Comparator.comparing((Environment env) -> {
            LocalDate date = env.getStartDate();
            return date != null ? date : LocalDate.MAX;
        });
    }

    public Optional<EnvironmentDTO> getEnvironmentDTOById(Long id) {
        return environmentRepository.findById(id)
                .map(environment -> {
                    environment.setStatus(platform.getStatus(environment));
                    environment.setRelease(platform.getRelease(environment));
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

    public Optional<ActionResponse> stopEnvironmentById(Long id) {
        return environmentRepository.findById(id)
                .map(platform::stopEnvironment);
    }

    public Optional<ActionResponse> startEnvironmentById(Long id) {
        return environmentRepository.findById(id)
                .map(platform::startEnvironment);
    }

    public Optional<ActionResponse> deleteEnvironmentById(Long id) {
        return environmentRepository.findById(id)
                .map(platform::deleteEnvironment);
    }

    public Optional<ActionResponse> stopTraineeVMById(Long idEnvironment, String idTraineeVM) {
        return environmentRepository.findById(idEnvironment)
                .map(env -> platform.stopTraineeVMById(env, idTraineeVM));
    }

    public Optional<ActionResponse> startTraineeVMById(Long idEnvironment, String idTraineeVM) {
        return environmentRepository.findById(idEnvironment)
                .map(env -> platform.startTraineeVMById(env, idTraineeVM));
    }

    public Optional<ActionResponse> deleteTraineeVMById(Long idEnvironment, String idTraineeVM) {
        return environmentRepository.findById(idEnvironment)
                .map(env -> platform.deleteTraineeVMById(env, idTraineeVM));
    }

    public Optional<byte[]> getEnvironmentPDFById(Long idEnvironment) {
        return getEnvironmentDTOById(idEnvironment)
                .map(pdfService::generatePdfFromEnvironment);
    }

    public Optional<byte[]> getEnvironmentHtmlById(Long idEnvironment) {
        return getEnvironmentDTOById(idEnvironment)
                .map(htmlService::generateHtmlFromEnvironment);
    }

    public Optional<ActionResponse> addTraineeToEnvironment(Long idEnvironment, String email) {
        return environmentRepository.findById(idEnvironment)
                .map(env -> {
                            Trainee trainee = new Trainee(email, PasswordGenerator.generatePasswordFromEmail(email));

                            if (env.getTrainees().stream().anyMatch(t -> t.getEmail().equals(trainee.getEmail()))) {
                                throw new ApiException(HttpStatus.BAD_REQUEST.value(), "L'environnement stagiaire lié à l'email " + trainee.getEmail() + " existe déjà");
                            }

                            env.addTrainee(trainee);
                            environmentRepository.save(env);
                            platform.addTraineeToEnvironment(env, trainee);

                            return new ActionResponse.Builder()
                                    .platformId(env.getPlatformId())
                                    .requestedAction("addTrainee")
                                    .status("created")
                                    .message("L'environnement stagiaire lié à l'email " + trainee.getEmail() + " a été créé avec succès")
                                    .build();
                        }
                ).or(() -> {
                    throw new ApiException(HttpStatus.NOT_FOUND.value(), "Environment non trouvé");
                });
    }
}
