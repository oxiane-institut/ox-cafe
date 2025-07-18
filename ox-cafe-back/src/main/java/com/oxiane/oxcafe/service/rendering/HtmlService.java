/*
 * Copyright 2025 OXiane Institut
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.oxiane.oxcafe.service.rendering;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class HtmlService implements TemplateService {

    public byte[] generateHtmlFromEnvironment(EnvironmentDTO dto) {
        try {
            String template = loadTemplate("templates/environment-template.html");
            String filledHtml = fillTemplate(template, dto);
            return filledHtml.getBytes(StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération HTML", e);
        }
    }
}