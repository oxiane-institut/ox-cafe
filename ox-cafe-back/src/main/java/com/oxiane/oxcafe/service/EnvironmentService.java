package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.mapper.EnvironmentMapper;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.repository.EnvironmentRepository;
import org.springframework.stereotype.Service;

@Service
public class EnvironmentService {

    private final Platform platform;
    private final EnvironmentMapper environmentMapper;
    private final EnvironmentRepository environmentRepository;

    public EnvironmentService(Platform platform, EnvironmentMapper environmentMapper, EnvironmentRepository environmentRepository) {
        this.platform = platform;
        this.environmentMapper = environmentMapper;
        this.environmentRepository = environmentRepository;
    }

    public EnvironmentDTO create(EnvironmentDTO environmentDTO) {
        Environment environment = save(environmentMapper.toEntity(environmentDTO));
        // return environmentMapper.toDto(platform.create(environment));
        return environmentMapper.toDto(environment);
    }

    private Environment save(Environment environment) {
        return environmentRepository.save(environment);
    }
}
