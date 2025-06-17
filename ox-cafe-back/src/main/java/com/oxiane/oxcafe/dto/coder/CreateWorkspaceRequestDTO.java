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
package com.oxiane.oxcafe.dto.coder;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

public class CreateWorkspaceRequestDTO {

    @JsonProperty("automatic_updates")
    private final String automaticUpdates;

    @JsonProperty("name")
    private final String name;

    @JsonProperty("template_id")
    private final String templateId;

    @JsonProperty("rich_parameter_values")
    private final List<CreateWorkspaceRequestParameterDTO> richParameterValues;

    private CreateWorkspaceRequestDTO(Builder builder) {
        this.automaticUpdates = builder.automaticUpdates;
        this.name = builder.name;
        this.templateId = builder.templateId;
        this.richParameterValues = builder.richParameterValues;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAutomaticUpdates() {
        return automaticUpdates;
    }

    public String getName() {
        return name;
    }

    public String getTemplateId() {
        return templateId;
    }

    public List<CreateWorkspaceRequestParameterDTO> getRichParameterValues() {
        return richParameterValues;
    }

    public static class Builder {
        private String automaticUpdates;
        private String name;
        private String templateId;
        private List<CreateWorkspaceRequestParameterDTO> richParameterValues;

        public Builder automaticUpdates(String automaticUpdates) {
            this.automaticUpdates = automaticUpdates;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder templateId(String templateId) {
            this.templateId = templateId;
            return this;
        }

        public Builder richParameterValues(Map<String, String> richParams) {
            this.richParameterValues = richParams.entrySet().stream()
                    .map(entry -> new CreateWorkspaceRequestParameterDTO(entry.getKey(), entry.getValue()))
                    .toList();
            return this;
        }

        public CreateWorkspaceRequestDTO build() {
            return new CreateWorkspaceRequestDTO(this);
        }
    }
}