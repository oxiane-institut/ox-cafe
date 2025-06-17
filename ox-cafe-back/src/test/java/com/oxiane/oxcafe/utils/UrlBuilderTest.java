/*
 *  Copyright 2025 OXiane Institut
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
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