package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.dto.coder.responses.WorkspaceDTO;
import com.oxiane.oxcafe.dto.coder.responses.workspace.BuildDTO;
import com.oxiane.oxcafe.mapper.EnvironmentMapper;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.repository.EnvironmentRepository;
import com.oxiane.oxcafe.service.creator.EnvironmentCreator;
import com.oxiane.oxcafe.utils.PasswordGenerator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class EnvironmentService {

    private final EnvironmentCreator environmentCreator;
    private final EnvironmentMapper environmentMapper;
    private final EnvironmentRepository environmentRepository;
    private final PlatformService platform;

    public EnvironmentService(EnvironmentCreator environmentCreator, EnvironmentMapper environmentMapper, EnvironmentRepository environmentRepository, PlatformService platform) {
        this.environmentCreator = environmentCreator;
        this.environmentMapper = environmentMapper;
        this.environmentRepository = environmentRepository;
        this.platform = platform;
    }

    public EnvironmentDTO create(EnvironmentPayload environmentPayload) {
        Environment environment = environmentMapper.toEntity(environmentPayload);
        environment.setRequesterPassword(PasswordGenerator.generatePassword());
        environment = save(environment);
        return environmentMapper.toDto(environmentCreator.create(environment));
    }

    public List<EnvironmentDTO> getAll() {
        List<EnvironmentDTO> environmentDTOS =
                environmentRepository.findAll()
                        .stream()
                        .map(environmentMapper::toDto)
                        .toList();

        List<WorkspaceDTO> workspaceDTOS = platform.getAllWorkspaces();

        return updateEnvironmentsState(environmentDTOS, workspaceDTOS);
    }

    public List<EnvironmentDTO> updateEnvironmentsState(List<EnvironmentDTO> environments, List<WorkspaceDTO> workspaces) {
        Map<String, WorkspaceDTO> workspaceMap = mapWorkspacesByName(workspaces);

        environments.forEach(env -> {
            WorkspaceDTO workspace = workspaceMap.get(env.getName());
            env.setState(resolveEnvironmentState(workspace));
        });

        return environments;
    }

    private Map<String, WorkspaceDTO> mapWorkspacesByName(List<WorkspaceDTO> workspaces) {
        return workspaces.stream()
                .collect(Collectors.toMap(WorkspaceDTO::getName, Function.identity(), (w1, w2) -> w1));
    }

    private String resolveEnvironmentState(WorkspaceDTO workspace) {
        return Optional.ofNullable(workspace)
                .map(WorkspaceDTO::getLatestBuild)
                .map(BuildDTO::getStatus)
                .orElse(workspace == null ? "not_found" : "unknown");
    }

    public Optional<EnvironmentDTO> getById(Long id) {
        return environmentRepository.findById(id)
                .map(environmentMapper::toDto);
    }

    private Environment save(Environment environment) {
        return environmentRepository.save(environment);
    }
}
