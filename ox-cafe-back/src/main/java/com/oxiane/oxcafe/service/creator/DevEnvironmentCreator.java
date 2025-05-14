package com.oxiane.oxcafe.service.creator;

import com.oxiane.oxcafe.model.Environment;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Profile("dev")
@Service
public class DevEnvironmentCreator implements EnvironmentCreator {

    @Override
    public Environment create(Environment environment) {
        return environment;
    }
}
