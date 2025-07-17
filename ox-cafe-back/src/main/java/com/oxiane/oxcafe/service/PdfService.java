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

import com.oxiane.oxcafe.model.Environment;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.*;
import java.nio.charset.StandardCharsets;

@Service
public class PdfService {
    public byte[] generatePdfFromEnvironment(Environment env) {
        try {
            String template = loadTemplate("templates/environment-template.html");
            String filledHtml = fillTemplate(template, env);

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

    private String fillTemplate(String template, Environment env) {
        // Exemple simple de remplacement, adapte selon ton objet
        return template
                .replace("__ENV_NAME__", env.getName())
                .replace("__TRAINER_NAME__", env.getTrainerName())
                .replace("__TRAINER_EMAIL__", env.getTrainerEmail())
                .replace("__TRAINER_PASSWORD__", env.getTrainerPassword())
                .replace("__REQUESTER_NAME__", env.getRequesterName())
                .replace("__REQUESTER_EMAIL__", env.getRequesterEmail())
                .replace("__REQUESTER_PASSWORD__", env.getRequesterPassword())
                .replace("__START_DATETIME__", env.getStartTime().toString())
                .replace("__DURATION__", String.valueOf(env.getDuration()))
                .replace("__DURATION_UNIT__", env.getDurationUnit())
                .replace("__TYPE__", env.getType())
                .replace("__STATUS__", env.getStatus().toString())
                //.replace("__URL__", env.getUrl())
                .replace("__RELEASE__", env.getRelease())
                // Pour les stagiaires, il faut générer un tableau HTML, voici un exemple minimal :
                .replace("__TRAINEES_ROWS__", buildTraineesRows(env));
    }

    private String buildTraineesRows(Environment env) {
        StringBuilder sb = new StringBuilder();
        env.getTrainees().forEach(t -> {
            sb.append("<tr>")
                    .append("<td>").append(t.getEmail()).append("</td>")
                    .append("<td>").append(t.getPassword()).append("</td>");

            if (t.getTraineeEnvironment() != null) {
                sb.append("<td><a href='").append(t.getTraineeEnvironment().getUrl()).append("'>Accès</a></td>")
                        .append("<td>").append(t.getTraineeEnvironment().getStatus()).append("</td>");
            } else {
                sb.append("<td>-</td><td>-</td>");
            }
            sb.append("</tr>");
        });
        return sb.toString();
    }
}
