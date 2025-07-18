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
import org.springframework.core.io.ClassPathResource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public interface TemplateService {

    default String loadTemplate(String path) throws IOException {
        ClassPathResource resource = new ClassPathResource(path);
        try (InputStream is = resource.getInputStream();
             BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
            return sb.toString();
        }
    }

    default String fillTemplate(String template, EnvironmentDTO dto) {
        return template
                .replace("__ENV_NAME__", dto.getName())
                .replace("__TRAINER_NAME__", dto.getTrainerName())
                .replace("__TRAINER_EMAIL__", dto.getTrainerEmail())
                .replace("__TRAINER_PASSWORD__", dto.getTrainerPassword())
                .replace("__REQUESTER_NAME__", dto.getRequesterName())
                .replace("__REQUESTER_EMAIL__", dto.getRequesterEmail())
                .replace("__REQUESTER_PASSWORD__", dto.getRequesterPassword())
                .replace("__START_DATETIME__", dto.getStartdate() + " à " + dto.getStarttime())
                .replace("__DURATION__", String.valueOf(dto.getDuration()))
                .replace("__DURATION_UNIT__", dto.getDurationUnit())
                .replace("__TYPE__", dto.getType())
                .replace("__URL__", dto.getUrl().toString())
                .replace("__TRAINEES_ROWS__", buildTraineesRows(dto));
    }

    default String buildTraineesRows(EnvironmentDTO dto) {
        StringBuilder sb = new StringBuilder();
        dto.getTrainees().forEach(t -> {
            sb.append("<tr>")
                    .append("<td>").append(t.getEmail()).append("</td>")
                    .append("<td>").append(t.getPassword()).append("</td>");
            if (t.getTraineeEnvironment() != null) {
                sb.append("<td><a href='")
                        .append(t.getTraineeEnvironment().url())
                        .append("'>").append(t.getTraineeEnvironment().url())
                        .append("</a>")
                        .append("</td>");
            } else {
                sb.append("<td>-</td>");
            }
            sb.append("</tr>");
        });
        return sb.toString();
    }
}
