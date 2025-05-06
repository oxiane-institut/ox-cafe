package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.mapper.EnvironmentMapper;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.repository.EnvironmentRepository;
import com.oxiane.oxcafe.service.platforms.CoderService;
import org.springframework.stereotype.Service;

@Service
public class EnvironmentService {

    private final Platform platform;
    private final EnvironmentMapper environmentMapper;
    private final EnvironmentRepository environmentRepository;

    public EnvironmentService(CoderService coderService, EnvironmentMapper environmentMapper, EnvironmentRepository environmentRepository) {
        this.platform = coderService;
        this.environmentMapper = environmentMapper;
        this.environmentRepository = environmentRepository;
    }

    public EnvironmentDTO createEnvironment(EnvironmentDTO environmentDTO) {
        Environment environment = save(environmentMapper.toEntity(environmentDTO));
        platform.createEnvironment(environment);
        return environmentDTO;
    }

    private Environment save(Environment environment) {
        return environmentRepository.save(environment);
    }
}
