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

package com.oxiane.oxcafe.service;

import com.oxiane.oxcafe.dto.EnvironmentDTO;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.*;
import java.nio.charset.StandardCharsets;

@Service
public class PdfService {
    public byte[] generatePdfFromEnvironment(EnvironmentDTO environmentDTO) {
        try {
            String template = loadTemplate("templates/environment-template.html");
            String filledHtml = fillTemplate(template, environmentDTO);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(filledHtml);
            renderer.layout();
            renderer.createPDF(baos);
            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération PDF", e);
        }
    }

    private String loadTemplate(String path) throws IOException {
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

    private String fillTemplate(String template, EnvironmentDTO environmentDTO) {
        // Exemple simple de remplacement, adapte selon ton objet
        return template
                .replace("__ENV_NAME__", environmentDTO.getName())
                .replace("__TRAINER_NAME__", environmentDTO.getTrainerName())
                .replace("__TRAINER_EMAIL__", environmentDTO.getTrainerEmail())
                .replace("__TRAINER_PASSWORD__", environmentDTO.getTrainerPassword())
                .replace("__REQUESTER_NAME__", environmentDTO.getRequesterName())
                .replace("__REQUESTER_EMAIL__", environmentDTO.getRequesterEmail())
                .replace("__REQUESTER_PASSWORD__", environmentDTO.getRequesterPassword())
                .replace("__START_DATETIME__", environmentDTO.getStartdate() + " à " + environmentDTO.getStarttime())
                .replace("__DURATION__", String.valueOf(environmentDTO.getDuration()))
                .replace("__DURATION_UNIT__", environmentDTO.getDurationUnit())
                .replace("__TYPE__", environmentDTO.getType())
                .replace("__URL__", environmentDTO.getUrl().toString())
                .replace("__TRAINEES_ROWS__", buildTraineesRows(environmentDTO));
    }

    private String buildTraineesRows(EnvironmentDTO environmentDTO) {
        StringBuilder sb = new StringBuilder();
        environmentDTO.getTrainees().forEach(t -> {
            sb.append("<tr>")
                    .append("<td>").append(t.getEmail()).append("</td>")
                    .append("<td>").append(t.getPassword()).append("</td>");

            if (t.getTraineeEnvironment() != null) {
                sb.append("<td><a href='").append(t.getTraineeEnvironment().url()).append("'>Accès</a></td>");
            } else {
                sb.append("<td>-</td>");
            }
            sb.append("</tr>");
        });
        return sb.toString();
    }
}
