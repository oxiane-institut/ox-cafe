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
package com.oxiane.oxcafe.dto.coder.responses;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.oxiane.oxcafe.dto.coder.elements.BuildDTO;
import com.oxiane.oxcafe.dto.coder.elements.HealthDTO;

import java.time.OffsetDateTime;

public class WorkspaceDTO {

    private String id;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("owner_id")
    private String ownerId;

    @JsonProperty("owner_name")
    private String ownerName;

    @JsonProperty("owner_avatar_url")
    private String ownerAvatarUrl;

    @JsonProperty("organization_id")
    private String organizationId;

    @JsonProperty("organization_name")
    private String organizationName;

    @JsonProperty("template_id")
    private String templateId;

    @JsonProperty("template_name")
    private String templateName;

    @JsonProperty("template_display_name")
    private String templateDisplayName;

    @JsonProperty("template_icon")
    private String templateIcon;

    @JsonProperty("template_allow_user_cancel_workspace_jobs")
    private boolean templateAllowUserCancelWorkspaceJobs;

    @JsonProperty("template_active_version_id")
    private String templateActiveVersionId;

    @JsonProperty("template_require_active_version")
    private boolean templateRequireActiveVersion;

    @JsonProperty("latest_build")
    private BuildDTO latestBuild;

    private boolean outdated;
    private String name;

    @JsonProperty("ttl_ms")
    private long ttlMs;

    @JsonProperty("last_used_at")
    private OffsetDateTime lastUsedAt;

    @JsonProperty("deleting_at")
    private OffsetDateTime deletingAt;

    @JsonProperty("dormant_at")
    private OffsetDateTime dormantAt;

    private HealthDTO health;

    @JsonProperty("automatic_updates")
    private String automaticUpdates;

    @JsonProperty("allow_renames")
    private boolean allowRenames;

    private boolean favorite;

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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerAvatarUrl() {
        return ownerAvatarUrl;
    }

    public void setOwnerAvatarUrl(String ownerAvatarUrl) {
        this.ownerAvatarUrl = ownerAvatarUrl;
    }

    public String getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(String organizationId) {
        this.organizationId = organizationId;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getTemplateId() {
        return templateId;
    }

    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public String getTemplateDisplayName() {
        return templateDisplayName;
    }

    public void setTemplateDisplayName(String templateDisplayName) {
        this.templateDisplayName = templateDisplayName;
    }

    public String getTemplateIcon() {
        return templateIcon;
    }

    public void setTemplateIcon(String templateIcon) {
        this.templateIcon = templateIcon;
    }

    public boolean isTemplateAllowUserCancelWorkspaceJobs() {
        return templateAllowUserCancelWorkspaceJobs;
    }

    public void setTemplateAllowUserCancelWorkspaceJobs(boolean templateAllowUserCancelWorkspaceJobs) {
        this.templateAllowUserCancelWorkspaceJobs = templateAllowUserCancelWorkspaceJobs;
    }

    public String getTemplateActiveVersionId() {
        return templateActiveVersionId;
    }

    public void setTemplateActiveVersionId(String templateActiveVersionId) {
        this.templateActiveVersionId = templateActiveVersionId;
    }

    public boolean isTemplateRequireActiveVersion() {
        return templateRequireActiveVersion;
    }

    public void setTemplateRequireActiveVersion(boolean templateRequireActiveVersion) {
        this.templateRequireActiveVersion = templateRequireActiveVersion;
    }

    public BuildDTO getLatestBuild() {
        return latestBuild;
    }

    public void setLatestBuild(BuildDTO latestBuild) {
        this.latestBuild = latestBuild;
    }

    public boolean isOutdated() {
        return outdated;
    }

    public void setOutdated(boolean outdated) {
        this.outdated = outdated;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getTtlMs() {
        return ttlMs;
    }

    public void setTtlMs(long ttlMs) {
        this.ttlMs = ttlMs;
    }

    public OffsetDateTime getLastUsedAt() {
        return lastUsedAt;
    }

    public void setLastUsedAt(OffsetDateTime lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
    }

    public OffsetDateTime getDeletingAt() {
        return deletingAt;
    }

    public void setDeletingAt(OffsetDateTime deletingAt) {
        this.deletingAt = deletingAt;
    }

    public OffsetDateTime getDormantAt() {
        return dormantAt;
    }

    public void setDormantAt(OffsetDateTime dormantAt) {
        this.dormantAt = dormantAt;
    }

    public HealthDTO getHealth() {
        return health;
    }

    public void setHealth(HealthDTO health) {
        this.health = health;
    }

    public String getAutomaticUpdates() {
        return automaticUpdates;
    }

    public void setAutomaticUpdates(String automaticUpdates) {
        this.automaticUpdates = automaticUpdates;
    }

    public boolean isAllowRenames() {
        return allowRenames;
    }

    public void setAllowRenames(boolean allowRenames) {
        this.allowRenames = allowRenames;
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }
}