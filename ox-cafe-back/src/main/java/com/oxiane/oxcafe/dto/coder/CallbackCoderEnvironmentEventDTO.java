package com.oxiane.oxcafe.dto.coder;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CallbackCoderEnvironmentEventDTO {
    @NotNull(message = "Environment token must not be null")
    @Size(min = 1, message = "Environment token must not be empty")
    private String environmentToken;

    @NotNull(message = "Environment URL must not be null")
    @Size(min = 1, message = "Environment URL must not be empty")
    private String environmentUrl;

    public String getEnvironmentToken() {
        return environmentToken;
    }

    public void setEnvironmentToken(String environmentToken) {
        this.environmentToken = environmentToken;
    }

    public String getEnvironmentUrl() {
        return environmentUrl;
    }

    public void setEnvironmentUrl(String environmentUrl) {
        this.environmentUrl = environmentUrl;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "environmentToken='" + environmentToken + '\'' +
                ", environmentUrl='" + environmentUrl + '\'' +
                '}';
    }
}
