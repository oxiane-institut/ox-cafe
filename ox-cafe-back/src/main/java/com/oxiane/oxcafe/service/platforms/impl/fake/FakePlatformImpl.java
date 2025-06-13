package com.oxiane.oxcafe.service.platforms.impl.fake;

import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.TraineeEnvironment;
import com.oxiane.oxcafe.service.platforms.impl.PlatformImpl;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Profile("fake")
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
    public Environment.Status getStatus(Environment environment) {
        return Environment.Status.UNFOUND;
    }

    @Override
    public String getReleases(String environmentName) {
        return "fake v1 for" + environmentName;
    }

    @Override
    public String getRelease(String environmentName) {
        return "fake v2 for" + environmentName;
    }

    @Override
    public Environment completeEnvironment(Environment environment) {
        return environment;
    }

    @Override
    public List<TraineeEnvironment> getTraineesEnvironments(Environment environment) {
        try {
            return List.of(new TraineeEnvironment(Environment.Status.UNFOUND, "noOwner", new URI("anywhere").toURL()));
        } catch (URISyntaxException | MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public EnumSet<Environment.ActionTypes> resolveEnvironmentActionTypes(Environment.Status status) {
        return EnumSet.noneOf(Environment.ActionTypes.class);
    }


    @Override
    public Environment stopEnvironmentById(Environment environment) {
        return environment;
    }

    @Override
    public Environment startEnvironmentById(Environment environment) {
        return environment;
    }

    @Override
    public Environment deleteEnvironmentById(Environment environment) {
        return environment;
    }
}
