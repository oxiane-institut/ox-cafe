package com.oxiane.oxcafe.service.platforms.impl;

import com.oxiane.oxcafe.model.Environment;

import java.util.List;
import java.util.Map;

public interface PlatformImpl {
    Environment createEnvironment(Environment environment);

    Map<Long, Environment.Status> getStatus(List<Environment> environments);

    String getVersions();

    Environment finishEnvironment(Environment environment);
}
