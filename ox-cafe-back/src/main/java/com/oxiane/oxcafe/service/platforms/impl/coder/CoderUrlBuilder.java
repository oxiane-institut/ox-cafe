package com.oxiane.oxcafe.service.platforms.impl.coder;

import java.text.MessageFormat;

public class CoderUrlBuilder {
    private CoderUrlBuilder() {
    }

    public static String resolveBaseUrl(String baseUrl, String name) {
        return MessageFormat.format(baseUrl, name);
    }
}
