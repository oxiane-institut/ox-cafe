package com.oxiane.oxcafe.service.platforms;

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

    public String getVersions(String environmentName) {
        return platformImpl.getVersions(environmentName);
    }

    public void completeEnvironmentCreation(Environment environment) {
        platformImpl.completeEnvironmentCreation(environment);
    }

    public List<TraineeEnvironment> getTraineesEnvironmentsStatus(Environment environment) {
        return platformImpl.getTraineesEnvironments(environment);
    }
}
