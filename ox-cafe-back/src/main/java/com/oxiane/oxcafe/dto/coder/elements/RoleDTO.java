package com.oxiane.oxcafe.dto.coder.elements;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RoleDTO {
    @JsonProperty("display_name")
    private String displayName;
    private String name;
    @JsonProperty("organization_id")
    private String organizationId;

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(String organizationId) {
        this.organizationId = organizationId;
    }
}
