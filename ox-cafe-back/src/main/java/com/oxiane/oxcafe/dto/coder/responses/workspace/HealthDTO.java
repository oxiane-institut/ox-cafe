package com.oxiane.oxcafe.dto.coder.responses.workspace;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class HealthDTO {

    private boolean healthy;

    @JsonProperty("failing_agents")
    private List<String> failingAgents;

    public boolean isHealthy() {
        return healthy;
    }

    public void setHealthy(boolean healthy) {
        this.healthy = healthy;
    }

    public List<String> getFailingAgents() {
        return failingAgents;
    }

    public void setFailingAgents(List<String> failingAgents) {
        this.failingAgents = failingAgents;
    }
}
