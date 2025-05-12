package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.mapper.EnvironmentMapper;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.repository.EnvironmentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    public EnvironmentDTO create(EnvironmentPayload environmentPayload) {
        Environment environment = save(environmentMapper.toEntity(environmentPayload));
        // return environmentMapper.toDto(platform.create(environment));
        return environmentMapper.toDto(environment);
    }
    public List<EnvironmentDTO> getAll() {
        return environmentRepository.findAll()
                .stream()
                .map(environmentMapper::toDto)
                .collect(Collectors.toList());
    }

    public Optional<EnvironmentDTO> getById(Long id) {
        return environmentRepository.findById(id)
                .map(environmentMapper::toDto);
    }

    private Environment save(Environment environment) {
        return environmentRepository.save(environment);
    }
}
