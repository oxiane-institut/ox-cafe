package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.mapper.EnvironmentMapper;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.repository.EnvironmentRepository;
import com.oxiane.oxcafe.service.platforms.Platform;
import com.oxiane.oxcafe.utils.PasswordGenerator;
import jakarta.persistence.EntityNotFoundException;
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
        environment.setRequesterPassword(PasswordGenerator.generatePassword());
        environment = save(environment);

        return environmentMapper.toDto(platform.createEnvironment(environment));
    }

    public List<EnvironmentDTO> getEnvironments() {
        List<Environment> environments = environmentRepository.findAll();
        Map<Long, Environment.Status> environmentStatusMap = platform.getStatus(environments);

        return environments.stream()
                .map(env -> updateStatus(env, environmentStatusMap))
                .map(environmentMapper::toDto)
                .toList();
    }

    public Optional<EnvironmentDTO> getById(Long id) {
        return environmentRepository.findById(id)
                .map(environmentMapper::toDto);
    }

    private Environment save(Environment environment) {
        return environmentRepository.save(environment);
    }

    public Environment addPlateformParams(String environmentName, Map<String, String> platformParam) {
        Environment environment = environmentRepository.findByName(environmentName)
                .orElseThrow(() -> new EntityNotFoundException("Environment " + environmentName + " not found"));
        environment.setPlatformParams(platformParam);
        return save(environment);
    }
}
