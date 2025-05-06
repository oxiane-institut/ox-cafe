package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.model.Environment;

import java.net.URI;
import java.net.URISyntaxException;

public interface Platform {

    void createEnvironment(Environment environment);

    default URI getEnvironmentCreationURI(String baseOrganisation, String trainerhandle) throws URISyntaxException {
        return new URI("organizations/" + baseOrganisation + "/members/" + trainerhandle + "/workspaces");
    }
}
