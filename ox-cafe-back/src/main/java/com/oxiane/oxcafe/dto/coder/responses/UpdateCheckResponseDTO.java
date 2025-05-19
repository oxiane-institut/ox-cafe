package com.oxiane.oxcafe.dto.coder.responses;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateCheckResponseDTO {
    @JsonProperty("current")
    private boolean current;

    @JsonProperty("url")
    private String url;

    @JsonProperty("version")
    private String version;

    public boolean isCurrent() {
        return current;
    }

    public void setCurrent(boolean current) {
        this.current = current;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}
