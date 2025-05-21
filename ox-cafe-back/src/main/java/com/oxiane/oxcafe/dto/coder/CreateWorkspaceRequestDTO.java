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
            ;
            return this;
        }

        public CreateWorkspaceRequestDTO build() {
            return new CreateWorkspaceRequestDTO(this);
        }
    }
}