package com.oxiane.oxcafe.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UrlBuilderTest {

    @Test
    void shouldResolveBaseUrlWithName() {
        String template = "https://platform.example.com/workspaces/{0}";
        String name = "oxiane-training";

        String result = UrlBuilder.resolveBaseUrl(template, name);

        assertEquals("https://platform.example.com/workspaces/oxiane-training", result);
    }

    @Test
    void shouldHandleMultiplePlaceholders() {
        String template = "https://{0}.example.com/{0}/dashboard";
        String name = "oxiane";

        String result = UrlBuilder.resolveBaseUrl(template, name);

        assertEquals("https://oxiane.example.com/oxiane/dashboard", result);
    }

    @Test
    void shouldHandleEmptyName() {
        String template = "https://example.com/{0}/info";
        String name = "";

        String result = UrlBuilder.resolveBaseUrl(template, name);

        assertEquals("https://example.com//info", result);
    }

    @Test
    void shouldReturnTemplateIfNoPlaceholder() {
        String template = "https://example.com/static";
        String name = "ignored";

        String result = UrlBuilder.resolveBaseUrl(template, name);

        assertEquals("https://example.com/static", result);
    }
}