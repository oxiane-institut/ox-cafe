package com.oxiane.oxcafe.dto.coder.elements;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

public class RolesDTO {

    private List<String> roles;

    @JsonProperty("organization_roles")
    private Map<String, List<String>> organizationRoles;

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public Map<String, List<String>> getOrganizationRoles() {
        return organizationRoles;
    }

    public void setOrganizationRoles(Map<String, List<String>> organizationRoles) {
        this.organizationRoles = organizationRoles;
    }
}
