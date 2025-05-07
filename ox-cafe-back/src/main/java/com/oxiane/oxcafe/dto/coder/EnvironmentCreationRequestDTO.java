package com.oxiane.oxcafe.dto.coder;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class EnvironmentCreationRequestDTO {

    @JsonProperty("automatic_updates")
    private final String automaticUpdates;

    @JsonProperty("name")
    private final String name;

    @JsonProperty("template_id")
    private final String templateId;

    @JsonProperty("rich_parameter_values")
    private final List<ParameterEnvironmentCreationDTO> richParameterEnvironmentCreationDTOValues;

    private EnvironmentCreationRequestDTO(Builder builder) {
        this.automaticUpdates = builder.automaticUpdates;
        this.name = builder.name;
        this.templateId = builder.templateId;
        this.richParameterEnvironmentCreationDTOValues = builder.richParameterEnvironmentCreationDTOValues;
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

    public List<ParameterEnvironmentCreationDTO> getRichParameterValues() {
        return richParameterEnvironmentCreationDTOValues;
    }

    public static class Builder {
        private String automaticUpdates;
        private String name;
        private String templateId;
        private List<ParameterEnvironmentCreationDTO> richParameterEnvironmentCreationDTOValues;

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

        public Builder richParameterValues(List<ParameterEnvironmentCreationDTO> richParameterEnvironmentCreationDTOValues) {
            this.richParameterEnvironmentCreationDTOValues = richParameterEnvironmentCreationDTOValues;
            return this;
        }

        public EnvironmentCreationRequestDTO build() {
            return new EnvironmentCreationRequestDTO(this);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}