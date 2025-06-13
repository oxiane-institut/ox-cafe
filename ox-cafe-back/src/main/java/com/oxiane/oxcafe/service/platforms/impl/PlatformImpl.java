package com.oxiane.oxcafe.service.platforms.impl;

import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.TraineeEnvironment;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;

public interface PlatformImpl {
    Environment createEnvironment(Environment environment);

    Map<Long, Environment.Status> getStatus(List<Environment> environments);

    Environment.Status getStatus(Environment environment);

    String getReleases(String environmentName);

    String getRelease(String WorkspaceName);

    Environment completeEnvironment(Environment environment);

    List<TraineeEnvironment> getTraineesEnvironments(Environment environment);

    EnumSet<Environment.ActionTypes> resolveEnvironmentActionTypes(Environment.Status status);

    Environment stopEnvironmentById(Environment environment);

    Environment startEnvironmentById(Environment environment);

    Environment deleteEnvironmentById(Environment environment);
}
