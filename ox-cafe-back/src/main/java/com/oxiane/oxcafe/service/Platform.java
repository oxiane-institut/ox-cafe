package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.coder.details.WorkspaceDTO;
import com.oxiane.oxcafe.model.Environment;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

public interface Platform {

    Environment create(Environment environment);
    List<WorkspaceDTO> getAllWorkspaces();
}
