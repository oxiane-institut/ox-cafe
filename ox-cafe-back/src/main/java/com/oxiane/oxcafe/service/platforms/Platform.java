package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.model.Environment;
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

    public String getVersions() {
        return platformImpl.getVersions();
    }
}
