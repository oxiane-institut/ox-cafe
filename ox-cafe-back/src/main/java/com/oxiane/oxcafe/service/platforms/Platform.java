package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.mapper.ActionTypesMapper;
import com.oxiane.oxcafe.model.Action;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.TraineeEnvironment;
import com.oxiane.oxcafe.service.platforms.impl.PlatformImpl;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class Platform {
    private final PlatformImpl platformImpl;

    public Platform(PlatformImpl platformImpl) {
        this.platformImpl = platformImpl;
    }

    public Environment createEnvironment(Environment environment) {
        return platformImpl.createEnvironment(environment);
    }

    public Map<Long, Environment.Status> getStatus(List<Environment> environments) {
        return platformImpl.getStatus(environments);
    }

    public Environment.Status getStatus(Environment environment) {
        return platformImpl.getStatus(environment);
    }

    public String getRelease(String environmentName) {
        return platformImpl.getRelease(environmentName);
    }

    public String getReleases(String environmentName) {
        return platformImpl.getReleases(environmentName);
    }

    public Environment completeEnvironment(Environment environment) {
        return platformImpl.completeEnvironment(environment);
    }

    public List<TraineeEnvironment> getTraineesEnvironments(Environment environment) {
        return platformImpl.getTraineesEnvironments(environment);
    }

    public List<Action> resolveActions(Environment environment) {
        return ActionTypesMapper.mapToActions(platformImpl.resolveEnvironmentActionTypes(environment.getStatus()), environment.getId());
    }

    public Environment stopEnvironmentById(Environment environment) {
        return platformImpl.stopEnvironmentById(environment);
    }

    public Environment startEnvironmentById(Environment environment) {
        return platformImpl.startEnvironmentById(environment);
    }

    public Environment deleteEnvironmentById(Environment environment) {
        return platformImpl.deleteEnvironmentById(environment);
    }
}
