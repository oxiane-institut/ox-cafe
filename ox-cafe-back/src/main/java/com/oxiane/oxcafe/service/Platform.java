package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.model.Environment;

import java.net.URI;
import java.net.URISyntaxException;

public interface Platform {

    Environment create(Environment environment);
}
