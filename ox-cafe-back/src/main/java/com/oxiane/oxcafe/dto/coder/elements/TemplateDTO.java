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
import java.util.Map;
import java.util.UUID;

public class TemplateDTO {

    @JsonProperty("active_user_count")
    private int activeUserCount;

    @JsonProperty("active_version_id")
    private UUID activeVersionId;

    @JsonProperty("activity_bump_ms")
    private long activityBumpMs;

    @JsonProperty("allow_user_autostart")
    private boolean allowUserAutostart;

    @JsonProperty("allow_user_autostop")
    private boolean allowUserAutostop;

    @JsonProperty("allow_user_cancel_workspace_jobs")
    private boolean allowUserCancelWorkspaceJobs;

    @JsonProperty("autostart_requirement")
    private RequirementDTO autostartRequirement;

    @JsonProperty("autostop_requirement")
    private AutostopRequirementDTO autostopRequirement;

    @JsonProperty("build_time_stats")
    private Map<String, BuildTimeStatDTO> buildTimeStats;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by_id")
    private UUID createdById;

    @JsonProperty("created_by_name")
    private String createdByName;

    @JsonProperty("default_ttl_ms")
    private long defaultTtlMs;

    @JsonProperty("deprecated")
    private boolean deprecated;

    @JsonProperty("deprecation_message")
    private String deprecationMessage;

    @JsonProperty("description")
    private String description;

    @JsonProperty("display_name")
    private String displayName;

    @JsonProperty("failure_ttl_ms")
    private long failureTtlMs;

    @JsonProperty("icon")
    private String icon;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("max_port_share_level")
    private String maxPortShareLevel;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_display_name")
    private String organizationDisplayName;

    @JsonProperty("organization_icon")
    private String organizationIcon;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("organization_name")
    private String organizationName;

    @JsonProperty("provisioner")
    private String provisioner;

    @JsonProperty("require_active_version")
    private boolean requireActiveVersion;

    @JsonProperty("time_til_dormant_autodelete_ms")
    private long timeTilDormantAutodeleteMs;

    @JsonProperty("time_til_dormant_ms")
    private long timeTilDormantMs;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("use_classic_parameter_flow")
    private boolean useClassicParameterFlow;

    public int getActiveUserCount() {
        return activeUserCount;
    }

    public void setActiveUserCount(int activeUserCount) {
        this.activeUserCount = activeUserCount;
    }

    public UUID getActiveVersionId() {
        return activeVersionId;
    }

    public void setActiveVersionId(UUID activeVersionId) {
        this.activeVersionId = activeVersionId;
    }

    public long getActivityBumpMs() {
        return activityBumpMs;
    }

    public void setActivityBumpMs(long activityBumpMs) {
        this.activityBumpMs = activityBumpMs;
    }

    public boolean isAllowUserAutostart() {
        return allowUserAutostart;
    }

    public void setAllowUserAutostart(boolean allowUserAutostart) {
        this.allowUserAutostart = allowUserAutostart;
    }

    public boolean isAllowUserAutostop() {
        return allowUserAutostop;
    }

    public void setAllowUserAutostop(boolean allowUserAutostop) {
        this.allowUserAutostop = allowUserAutostop;
    }

    public boolean isAllowUserCancelWorkspaceJobs() {
        return allowUserCancelWorkspaceJobs;
    }

    public void setAllowUserCancelWorkspaceJobs(boolean allowUserCancelWorkspaceJobs) {
        this.allowUserCancelWorkspaceJobs = allowUserCancelWorkspaceJobs;
    }

    public RequirementDTO getAutostartRequirement() {
        return autostartRequirement;
    }

    public void setAutostartRequirement(RequirementDTO autostartRequirement) {
        this.autostartRequirement = autostartRequirement;
    }

    public AutostopRequirementDTO getAutostopRequirement() {
        return autostopRequirement;
    }

    public void setAutostopRequirement(AutostopRequirementDTO autostopRequirement) {
        this.autostopRequirement = autostopRequirement;
    }

    public Map<String, BuildTimeStatDTO> getBuildTimeStats() {
        return buildTimeStats;
    }

    public void setBuildTimeStats(Map<String, BuildTimeStatDTO> buildTimeStats) {
        this.buildTimeStats = buildTimeStats;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public UUID getCreatedById() {
        return createdById;
    }

    public void setCreatedById(UUID createdById) {
        this.createdById = createdById;
    }

    public String getCreatedByName() {
        return createdByName;
    }

    public void setCreatedByName(String createdByName) {
        this.createdByName = createdByName;
    }

    public long getDefaultTtlMs() {
        return defaultTtlMs;
    }

    public void setDefaultTtlMs(long defaultTtlMs) {
        this.defaultTtlMs = defaultTtlMs;
    }

    public boolean isDeprecated() {
        return deprecated;
    }

    public void setDeprecated(boolean deprecated) {
        this.deprecated = deprecated;
    }

    public String getDeprecationMessage() {
        return deprecationMessage;
    }

    public void setDeprecationMessage(String deprecationMessage) {
        this.deprecationMessage = deprecationMessage;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public long getFailureTtlMs() {
        return failureTtlMs;
    }

    public void setFailureTtlMs(long failureTtlMs) {
        this.failureTtlMs = failureTtlMs;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getMaxPortShareLevel() {
        return maxPortShareLevel;
    }

    public void setMaxPortShareLevel(String maxPortShareLevel) {
        this.maxPortShareLevel = maxPortShareLevel;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrganizationDisplayName() {
        return organizationDisplayName;
    }

    public void setOrganizationDisplayName(String organizationDisplayName) {
        this.organizationDisplayName = organizationDisplayName;
    }

    public String getOrganizationIcon() {
        return organizationIcon;
    }

    public void setOrganizationIcon(String organizationIcon) {
        this.organizationIcon = organizationIcon;
    }

    public UUID getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(UUID organizationId) {
        this.organizationId = organizationId;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getProvisioner() {
        return provisioner;
    }

    public void setProvisioner(String provisioner) {
        this.provisioner = provisioner;
    }

    public boolean isRequireActiveVersion() {
        return requireActiveVersion;
    }

    public void setRequireActiveVersion(boolean requireActiveVersion) {
        this.requireActiveVersion = requireActiveVersion;
    }

    public long getTimeTilDormantAutodeleteMs() {
        return timeTilDormantAutodeleteMs;
    }

    public void setTimeTilDormantAutodeleteMs(long timeTilDormantAutodeleteMs) {
        this.timeTilDormantAutodeleteMs = timeTilDormantAutodeleteMs;
    }

    public long getTimeTilDormantMs() {
        return timeTilDormantMs;
    }

    public void setTimeTilDormantMs(long timeTilDormantMs) {
        this.timeTilDormantMs = timeTilDormantMs;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isUseClassicParameterFlow() {
        return useClassicParameterFlow;
    }

    public void setUseClassicParameterFlow(boolean useClassicParameterFlow) {
        this.useClassicParameterFlow = useClassicParameterFlow;
    }
}
