package com.oxiane.oxcafe.dto.coder;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class CreateUserRequestWithOrgsDTO {

    private final String email;
    private final String name;
    private final String password;
    private final String username;
    @JsonProperty("login_type")
    private String loginType;
    @JsonProperty("organization_ids")
    private List<String> organizationIds;
    @JsonProperty("user_status")
    private String userStatus;

    private CreateUserRequestWithOrgsDTO(Builder builder) {
        this.email = builder.email;
        this.loginType = builder.loginType;
        this.name = builder.name;
        this.organizationIds = builder.organizationIds;
        this.password = builder.password;
        this.userStatus = builder.userStatus;
        this.username = builder.username;
    }

    public String getEmail() {
        return email;
    }

    public String getLoginType() {
        return loginType;
    }

    public String getName() {
        return name;
    }

    public List<String> getOrganizationIds() {
        return organizationIds;
    }

    public String getPassword() {
        return password;
    }

    public String getUserStatus() {
        return userStatus;
    }

    public String getUsername() {
        return username;
    }

    public static class Builder {
        private String email;
        private String loginType;
        private String name;
        private List<String> organizationIds;
        private String password;
        private String userStatus;
        private String username;

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder loginType(String loginType) {
            this.loginType = loginType;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder organizationIds(List<String> organizationIds) {
            this.organizationIds = organizationIds;
            return this;
        }

        public Builder password(String password) {
            this.password = password;
            return this;
        }

        public Builder userStatus(String userStatus) {
            this.userStatus = userStatus;
            return this;
        }

        public Builder username(String username) {
            this.username = username;
            return this;
        }

        public CreateUserRequestWithOrgsDTO build() {
            return new CreateUserRequestWithOrgsDTO(this);
        }
    }
}