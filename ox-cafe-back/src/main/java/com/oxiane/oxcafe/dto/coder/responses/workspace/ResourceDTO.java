package com.oxiane.oxcafe.dto.coder.responses.workspace;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

public class ResourceDTO {

    private String id;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("job_id")
    private String jobId;

    @JsonProperty("workspace_transition")
    private String workspaceTransition;

    private String type;
    private String name;
    private boolean hide;
    private String icon;

    @JsonProperty("daily_cost")
    private int dailyCost;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getWorkspaceTransition() {
        return workspaceTransition;
    }

    public void setWorkspaceTransition(String workspaceTransition) {
        this.workspaceTransition = workspaceTransition;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isHide() {
        return hide;
    }

    public void setHide(boolean hide) {
        this.hide = hide;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public int getDailyCost() {
        return dailyCost;
    }

    public void setDailyCost(int dailyCost) {
        this.dailyCost = dailyCost;
    }
}
