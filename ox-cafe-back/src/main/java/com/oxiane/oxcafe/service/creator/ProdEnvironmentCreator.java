package com.oxiane.oxcafe.service.creator;

import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.service.PlatformService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("prod")
@Service
public class ProdEnvironmentCreator implements EnvironmentCreator {

    private final PlatformService platform;

    public ProdEnvironmentCreator(PlatformService platform) {
        this.platform = platform;
    }

    @Override
    public Environment create(Environment environment) {
        return platform.createEnvironment(environment);
    }
}
