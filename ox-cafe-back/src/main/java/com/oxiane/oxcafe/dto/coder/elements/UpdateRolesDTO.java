package com.oxiane.oxcafe.dto.coder.elements;

import java.util.List;
import java.util.Objects;

public class UpdateRolesDTO {
    private final List<String> roles;

    private UpdateRolesDTO(Builder builder) {
        this.roles = builder.roles;
    }

    public List<String> getRoles() {
        return roles;
    }

    @Override
    public String toString() {
        return "RolesDTO{" +
                "roles=" + roles +
                '}';
    }

    public static class Builder {
        private List<String> roles;

        public Builder roles(List<String> roles) {
            this.roles = roles;
            return this;
        }

        public UpdateRolesDTO build() {
            Objects.requireNonNull(roles, "roles must not be null");
            return new UpdateRolesDTO(this);
        }
    }
}
