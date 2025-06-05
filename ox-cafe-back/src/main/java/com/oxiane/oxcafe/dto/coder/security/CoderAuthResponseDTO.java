package com.oxiane.oxcafe.dto.coder.security;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CoderAuthResponseDTO {
    @JsonProperty("session_token")
    private String session_token;

    public String getSession_token() {
        return session_token;
    }

    public void setSession_token(String session_token) {
        this.session_token = session_token;
    }

    @Override
    public String toString() {
        return "CoderAuthResponseDTO{" +
                "session_token='" + session_token + '\'' +
                '}';
    }
}
