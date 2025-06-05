package com.oxiane.oxcafe.utils;

import java.text.MessageFormat;

public class UrlBuilder {
    private UrlBuilder() {
    }

    public static String resolveBaseUrl(String baseUrl, String name) {
        return MessageFormat.format(baseUrl, name);
    }
}
