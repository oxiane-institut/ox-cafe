/*
 *  Copyright 2025 OXiane Institut
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package com.oxiane.oxcafe.dto.coder.elements;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.List;

public class BuildDTO {

    private String id;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("workspace_id")
    private String workspaceId;

    @JsonProperty("workspace_name")
    private String workspaceName;

    @JsonProperty("workspace_owner_id")
    private String workspaceOwnerId;

    @JsonProperty("workspace_owner_name")
    private String workspaceOwnerName;

    @JsonProperty("workspace_owner_avatar_url")
    private String workspaceOwnerAvatarUrl;

    @JsonProperty("template_version_id")
    private String templateVersionId;

    @JsonProperty("template_version_name")
    private String templateVersionName;

    @JsonProperty("build_number")
    private int buildNumber;

    private String transition;

    @JsonProperty("initiator_id")
    private String initiatorId;

    @JsonProperty("initiator_name")
    private String initiatorName;

    private JobDTO job;
    private String reason;
    private List<ResourceDTO> resources;

    private OffsetDateTime deadline;

    @JsonProperty("max_deadline")
    private OffsetDateTime maxDeadline;

    private String status;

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

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getWorkspaceId() {
        return workspaceId;
    }

    public void setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
    }

    public String getWorkspaceName() {
        return workspaceName;
    }

    public void setWorkspaceName(String workspaceName) {
        this.workspaceName = workspaceName;
    }

    public String getWorkspaceOwnerId() {
        return workspaceOwnerId;
    }

    public void setWorkspaceOwnerId(String workspaceOwnerId) {
        this.workspaceOwnerId = workspaceOwnerId;
    }

    public String getWorkspaceOwnerName() {
        return workspaceOwnerName;
    }

    public void setWorkspaceOwnerName(String workspaceOwnerName) {
        this.workspaceOwnerName = workspaceOwnerName;
    }

    public String getWorkspaceOwnerAvatarUrl() {
        return workspaceOwnerAvatarUrl;
    }

    public void setWorkspaceOwnerAvatarUrl(String workspaceOwnerAvatarUrl) {
        this.workspaceOwnerAvatarUrl = workspaceOwnerAvatarUrl;
    }

    public String getTemplateVersionId() {
        return templateVersionId;
    }

    public void setTemplateVersionId(String templateVersionId) {
        this.templateVersionId = templateVersionId;
    }

    public String getTemplateVersionName() {
        return templateVersionName;
    }

    public void setTemplateVersionName(String templateVersionName) {
        this.templateVersionName = templateVersionName;
    }

    public int getBuildNumber() {
        return buildNumber;
    }

    public void setBuildNumber(int buildNumber) {
        this.buildNumber = buildNumber;
    }

    public String getTransition() {
        return transition;
    }

    public void setTransition(String transition) {
        this.transition = transition;
    }

    public String getInitiatorId() {
        return initiatorId;
    }

    public void setInitiatorId(String initiatorId) {
        this.initiatorId = initiatorId;
    }

    public String getInitiatorName() {
        return initiatorName;
    }

    public void setInitiatorName(String initiatorName) {
        this.initiatorName = initiatorName;
    }

    public JobDTO getJob() {
        return job;
    }

    public void setJob(JobDTO job) {
        this.job = job;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public List<ResourceDTO> getResources() {
        return resources;
    }

    public void setResources(List<ResourceDTO> resources) {
        this.resources = resources;
    }

    public OffsetDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(OffsetDateTime deadline) {
        this.deadline = deadline;
    }

    public OffsetDateTime getMaxDeadline() {
        return maxDeadline;
    }

    public void setMaxDeadline(OffsetDateTime maxDeadline) {
        this.maxDeadline = maxDeadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getDailyCost() {
        return dailyCost;
    }

    public void setDailyCost(int dailyCost) {
        this.dailyCost = dailyCost;
    }
}
