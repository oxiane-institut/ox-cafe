package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.coder.responses.WorkspaceDTO;
import com.oxiane.oxcafe.model.Environment;

import java.util.List;
import java.util.Optional;

public interface PlatformService {

    Environment createEnvironment(Environment environment);

    List<WorkspaceDTO> getAllWorkspaces();

    Optional<String> getVersion();
}
