package com.oxiane.oxcafe.service.platforms.impl.fake;

import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.platforms.impl.PlatformImpl;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Profile("dev")
@Component
public class FakePlatformImpl implements PlatformImpl {
    @Override
    public Environment createEnvironment(Environment environment) {
        return environment;
    }

    @Override
    public Map<Long, Environment.Status> getStatus(List<Environment> environments) {
        return environments.stream().collect(Collectors.toMap(Environment::getId, env -> Environment.Status.UNFOUND));
    }

    @Override
    public String getVersions() {
        return "fake v1";
    }

    @Override
    public Environment finishEnvironment(Environment environment) {
        return environment;
    }
}
