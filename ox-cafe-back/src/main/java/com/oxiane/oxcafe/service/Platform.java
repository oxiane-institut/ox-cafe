package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.model.Environment;

import java.util.Optional;

public interface Platform {

    Environment createEnvironment(Environment environment, String workspaceName);

    Optional<String> getVersion(String workspaceName);
}
