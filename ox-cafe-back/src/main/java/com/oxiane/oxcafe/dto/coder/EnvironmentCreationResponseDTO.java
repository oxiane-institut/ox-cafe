package com.oxiane.oxcafe.dto.coder;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

public record EnvironmentCreationResponseDTO(
        String id,

        @JsonProperty("created_at") ZonedDateTime createdAt,
        @JsonProperty("updated_at") ZonedDateTime updatedAt,

        @JsonProperty("owner_id") String ownerId,
        @JsonProperty("owner_name") String ownerName,
        @JsonProperty("owner_avatar_url") String ownerAvatarUrl,

        @JsonProperty("organization_id") String organizationId,
        @JsonProperty("organization_name") String organizationName,

        @JsonProperty("template_id") String templateId,
        @JsonProperty("template_name") String templateName,
        @JsonProperty("template_display_name") String templateDisplayName,
        @JsonProperty("template_icon") String templateIcon,

        @JsonProperty("template_allow_user_cancel_workspace_jobs") boolean templateAllowUserCancelWorkspaceJobs,
        @JsonProperty("template_active_version_id") String templateActiveVersionId,
        @JsonProperty("template_require_active_version") boolean templateRequireActiveVersion,

        @JsonProperty("latest_build") LatestBuild latestBuild,

        boolean outdated,
        String name,

        @JsonProperty("ttl_ms") long ttlMs,
        @JsonProperty("last_used_at") ZonedDateTime lastUsedAt,
        @JsonProperty("deleting_at") ZonedDateTime deletingAt,
        @JsonProperty("dormant_at") ZonedDateTime dormantAt,

        Health health,

        @JsonProperty("automatic_updates") String automaticUpdates,
        @JsonProperty("allow_renames") boolean allowRenames,
        boolean favorite
) {

    @Override
    public String name() {
        return name;
    }

    public record LatestBuild(
            String id,

            @JsonProperty("created_at") ZonedDateTime createdAt,
            @JsonProperty("updated_at") ZonedDateTime updatedAt,

            @JsonProperty("workspace_id") String workspaceId,
            @JsonProperty("workspace_name") String workspaceName,

            @JsonProperty("workspace_owner_id") String workspaceOwnerId,
            @JsonProperty("workspace_owner_name") String workspaceOwnerName,
            @JsonProperty("workspace_owner_avatar_url") String workspaceOwnerAvatarUrl,

            @JsonProperty("template_version_id") String templateVersionId,
            @JsonProperty("template_version_name") String templateVersionName,
            @JsonProperty("build_number") int buildNumber,

            String transition,

            @JsonProperty("initiator_id") String initiatorId,
            @JsonProperty("initiator_name") String initiatorName,

            Job job,
            String reason,
            List<Object> resources,
            ZonedDateTime deadline,
            @JsonProperty("max_deadline") ZonedDateTime maxDeadline,
            String status,
            @JsonProperty("daily_cost") int dailyCost
    ) {
    }

    public record Job(
            String id,

            @JsonProperty("created_at") ZonedDateTime createdAt,
            String status,

            @JsonProperty("file_id") String fileId,
            Map<String, String> tags,

            @JsonProperty("queue_position") int queuePosition,
            @JsonProperty("queue_size") int queueSize
    ) {
    }

    public record Health(
            boolean healthy,
            @JsonProperty("failing_agents") List<Object> failingAgents
    ) {
    }
}
