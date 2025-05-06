package com.oxiane.oxcafe.dto.coder;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class EnvironmentCreationRequestBodyDTO {

    @JsonProperty("automatic_updates")
    private final String automaticUpdates;

    @JsonProperty("name")
    private final String name;

    @JsonProperty("template_id")
    private final String templateId;

    @JsonProperty("rich_parameter_values")
    private final List<ParameterWorkspaceRequestDTO> richParameterWorkspaceRequestDTOValues;

    private EnvironmentCreationRequestBodyDTO(Builder builder) {
        this.automaticUpdates = builder.automaticUpdates;
        this.name = builder.name;
        this.templateId = builder.templateId;
        this.richParameterWorkspaceRequestDTOValues = builder.richParameterWorkspaceRequestDTOValues;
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

    public List<ParameterWorkspaceRequestDTO> getRichParameterValues() {
        return richParameterWorkspaceRequestDTOValues;
    }

    public static class Builder {
        private String automaticUpdates;
        private String name;
        private String templateId;
        private List<ParameterWorkspaceRequestDTO> richParameterWorkspaceRequestDTOValues;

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

        public Builder richParameterValues(List<ParameterWorkspaceRequestDTO> richParameterWorkspaceRequestDTOValues) {
            this.richParameterWorkspaceRequestDTOValues = richParameterWorkspaceRequestDTOValues;
            return this;
        }

        public EnvironmentCreationRequestBodyDTO build() {
            return new EnvironmentCreationRequestBodyDTO(this);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}