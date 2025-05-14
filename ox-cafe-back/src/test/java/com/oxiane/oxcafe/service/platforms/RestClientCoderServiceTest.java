package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.dto.coder.EnvironmentCreationResponseDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.net.URL;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class RestClientCoderServiceTest {

    private final String baseUrl = "http://example.com";
    private final String trainerUsername = "trainer1";
    private final String environmentSessionName = "tra-20250525-0930";

    @Autowired

    private MockRestServiceServer mockServer;
    private RestClientCoderService restClient;

    @BeforeEach
    void setUp() {
        RestTemplate restTemplate = new RestTemplate();
        mockServer = MockRestServiceServer.createServer(restTemplate);
        RestClient.Builder builder = RestClient.builder(restTemplate);
        restClient = new RestClientCoderService(builder);
    }

    @Test
    public void getWorkspaceByUserAndName_shouldReturnWorkspaceDetails() throws Exception {
        String responseJson = """
            {
                        "id": "0a0e0429-4cfb-4cbb-a2a9-56e1242a0252",
                        "created_at": "2025-05-11T23:51:27.138998Z",
                        "updated_at": "2025-05-11T23:51:27.138998Z",
                        "owner_id": "241065b2-380b-4bfa-9eae-83e8d7591c6b",
                        "owner_name": "trainer1",
                        "owner_avatar_url": "",
                        "organization_id": "1429d65a-5aa0-4559-8fb0-6637ad6fec13",
                        "organization_name": "coder",
                        "template_id": "a22e51fe-c90c-4291-aa3b-73c96eef6eaa",
                        "template_name": "CoderChildWithAutomaticWorkspace",
                        "template_display_name": "Coder Child with automatic Workspace + static template",
                        "template_icon": "/emojis/1f4dd.png",
                        "template_allow_user_cancel_workspace_jobs": false,
                        "template_active_version_id": "e0cb8103-2048-4e50-8de3-1798c23bdb62",
                        "template_require_active_version": false,
                        "latest_build": {
                            "id": "78e3e218-0ad0-4954-95b5-3e769c9de3eb",
                            "created_at": "2025-05-12T23:59:06.074855Z",
                            "updated_at": "2025-05-13T00:00:12.937759Z",
                            "workspace_id": "0a0e0429-4cfb-4cbb-a2a9-56e1242a0252",
                            "workspace_name": "tra-20250525-0930",
                            "workspace_owner_id": "241065b2-380b-4bfa-9eae-83e8d7591c6b",
                            "workspace_owner_name": "trainer1",
                            "workspace_owner_avatar_url": "",
                            "template_version_id": "e0cb8103-2048-4e50-8de3-1798c23bdb62",
                            "template_version_name": "stoic_rhodes6",
                            "build_number": 2,
                            "transition": "stop",
                            "initiator_id": "241065b2-380b-4bfa-9eae-83e8d7591c6b",
                            "initiator_name": "trainer1",
                            "job": {
                                "id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                "created_at": "2025-05-12T23:59:06.074855Z",
                                "started_at": "2025-05-12T23:59:06.152882Z",
                                "completed_at": "2025-05-13T00:00:12.937759Z",
                                "status": "succeeded",
                                "worker_id": "69d4166e-49eb-4b0d-ae44-a12facd40f41",
                                "file_id": "afdd3388-3359-491b-a077-3f91de79254f",
                                "tags": {
                                    "owner": "",
                                    "scope": "organization"
                                },
                                "queue_position": 0,
                                "queue_size": 0
                            },
                            "reason": "autostop",
                            "resources": [
                                {
                                    "id": "125cbc00-d45d-448a-85c8-5bc2ada29335",
                                    "created_at": "2025-05-13T00:00:13.030772Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_lb_target_group",
                                    "name": "AlbTargetGroup",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "3b7dd7a9-cea0-468c-9e27-0e6baebc9135",
                                    "created_at": "2025-05-13T00:00:13.053836Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_account_setting_default",
                                    "name": "EcsAccountSettingAwsvpcTrunking",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "89306df0-a1fe-42ea-b703-05fcc829eb70",
                                    "created_at": "2025-05-13T00:00:13.029121Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_capacity_provider",
                                    "name": "EcsAutoScalingCapacityProvider",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "3faf2258-2240-4b38-8ea6-8fc24e93d742",
                                    "created_at": "2025-05-13T00:00:13.027257Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "random_uuid",
                                    "name": "EcsAutoScalingCapacityProviderUuid",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "9bda0db5-1066-4074-9e2a-adadb1752913",
                                    "created_at": "2025-05-13T00:00:13.050315Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_autoscaling_group",
                                    "name": "EcsAutoScalingGroup",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "88dbf422-129e-4d35-ad6b-a1f42b4db09d",
                                    "created_at": "2025-05-13T00:00:13.033916Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_launch_template",
                                    "name": "EcsLaunchTemplate",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "5d8a5fb7-068c-432f-a107-c8c2bf2f375e",
                                    "created_at": "2025-05-13T00:00:13.055409Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_service",
                                    "name": "EcsServiceApp",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "5088c7d0-7e65-4d4b-be01-dda535e66e9d",
                                    "created_at": "2025-05-13T00:00:13.047029Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_task_definition",
                                    "name": "EcsTdApp",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "a5a5a5dc-0cc8-44bd-af48-f51ddd42269a",
                                    "created_at": "2025-05-13T00:00:13.057102Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_cluster_capacity_providers",
                                    "name": "cas",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "9b7f1107-2b71-4d71-a658-ebf2f3918e34",
                                    "created_at": "2025-05-13T00:00:13.032329Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "null_resource",
                                    "name": "coder_provisioner",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "d9547486-3fe3-44c2-8027-a74d0e89717c",
                                    "created_at": "2025-05-13T00:00:13.048801Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "null_resource",
                                    "name": "coder_unprovisioner",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "392a79f9-8715-4f74-b330-d62ddec16983",
                                    "created_at": "2025-05-13T00:00:13.061091Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "postgresql_database",
                                    "name": "pgChildDb",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "f8250c66-877b-4bed-8066-2a7c17c818fa",
                                    "created_at": "2025-05-13T00:00:13.064119Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "postgresql_grant",
                                    "name": "pgChildGrant",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "d3eff3c7-9bd8-4808-afd4-c3bb28519774",
                                    "created_at": "2025-05-13T00:00:13.019947Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "random_password",
                                    "name": "pgChildPassword",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "0e7a141f-9747-4b8e-96ca-91fd68feb3bc",
                                    "created_at": "2025-05-13T00:00:13.044157Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "postgresql_role",
                                    "name": "pgChildUser",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "31a561d5-6825-4c82-836c-7bb0c35afb65",
                                    "created_at": "2025-05-13T00:00:13.038129Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_lb_listener_rule",
                                    "name": "static",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                }
                            ],
                            "deadline": "2025-05-14T00:00:12.937759Z",
                            "max_deadline": null,
                            "status": "running",
                            "daily_cost": 0
                        },
                        "outdated": false,
                        "name": "tra-20250525-0930",
                        "ttl_ms": 86400000,
                        "last_used_at": "2025-05-11T23:51:27.139003Z",
                        "deleting_at": null,
                        "dormant_at": null,
                        "health": {
                            "healthy": true,
                            "failing_agents": []
                        },
                        "automatic_updates": "never",
                        "allow_renames": false,
                        "favorite": false
                    }
        """;

        URI requestUri = new URI(String.format(
                "%s/api/v2/users/%s/workspace/%s",
                baseUrl,
                trainerUsername,
                environmentSessionName));
        mockServer.expect(requestTo(requestUri))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(responseJson, MediaType.APPLICATION_JSON));

        EnvironmentCreationResponseDTO environment = restClient.getWorkspaceByUserAndName(requestUri);

        Assertions.assertEquals("tra-20250525-0930", environment.name());
        Assertions.assertEquals("trainer1", environment.ownerName());
        Assertions.assertEquals("running", environment.latestBuild().status());
    }

    @Test
    public void createWorkspace_shouldReturnSuccessWithWorkspaceDetails() throws Exception {
        String responseJson = """
            {
                        "id": "0a0e0429-4cfb-4cbb-a2a9-56e1242a0252",
                        "created_at": "2025-05-11T23:51:27.138998Z",
                        "updated_at": "2025-05-11T23:51:27.138998Z",
                        "owner_id": "241065b2-380b-4bfa-9eae-83e8d7591c6b",
                        "owner_name": "trainer1",
                        "owner_avatar_url": "",
                        "organization_id": "1429d65a-5aa0-4559-8fb0-6637ad6fec13",
                        "organization_name": "coder",
                        "template_id": "a22e51fe-c90c-4291-aa3b-73c96eef6eaa",
                        "template_name": "CoderChildWithAutomaticWorkspace",
                        "template_display_name": "Coder Child with automatic Workspace + static template",
                        "template_icon": "/emojis/1f4dd.png",
                        "template_allow_user_cancel_workspace_jobs": false,
                        "template_active_version_id": "e0cb8103-2048-4e50-8de3-1798c23bdb62",
                        "template_require_active_version": false,
                        "latest_build": {
                            "id": "78e3e218-0ad0-4954-95b5-3e769c9de3eb",
                            "created_at": "2025-05-12T23:59:06.074855Z",
                            "updated_at": "2025-05-13T00:00:12.937759Z",
                            "workspace_id": "0a0e0429-4cfb-4cbb-a2a9-56e1242a0252",
                            "workspace_name": "tra-20250525-0930",
                            "workspace_owner_id": "241065b2-380b-4bfa-9eae-83e8d7591c6b",
                            "workspace_owner_name": "trainer1",
                            "workspace_owner_avatar_url": "",
                            "template_version_id": "e0cb8103-2048-4e50-8de3-1798c23bdb62",
                            "template_version_name": "stoic_rhodes6",
                            "build_number": 2,
                            "transition": "stop",
                            "initiator_id": "241065b2-380b-4bfa-9eae-83e8d7591c6b",
                            "initiator_name": "trainer1",
                            "job": {
                                "id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                "created_at": "2025-05-12T23:59:06.074855Z",
                                "started_at": "2025-05-12T23:59:06.152882Z",
                                "completed_at": "2025-05-13T00:00:12.937759Z",
                                "status": "succeeded",
                                "worker_id": "69d4166e-49eb-4b0d-ae44-a12facd40f41",
                                "file_id": "afdd3388-3359-491b-a077-3f91de79254f",
                                "tags": {
                                    "owner": "",
                                    "scope": "organization"
                                },
                                "queue_position": 0,
                                "queue_size": 0
                            },
                            "reason": "autostop",
                            "resources": [
                                {
                                    "id": "125cbc00-d45d-448a-85c8-5bc2ada29335",
                                    "created_at": "2025-05-13T00:00:13.030772Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_lb_target_group",
                                    "name": "AlbTargetGroup",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "3b7dd7a9-cea0-468c-9e27-0e6baebc9135",
                                    "created_at": "2025-05-13T00:00:13.053836Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_account_setting_default",
                                    "name": "EcsAccountSettingAwsvpcTrunking",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "89306df0-a1fe-42ea-b703-05fcc829eb70",
                                    "created_at": "2025-05-13T00:00:13.029121Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_capacity_provider",
                                    "name": "EcsAutoScalingCapacityProvider",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "3faf2258-2240-4b38-8ea6-8fc24e93d742",
                                    "created_at": "2025-05-13T00:00:13.027257Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "random_uuid",
                                    "name": "EcsAutoScalingCapacityProviderUuid",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "9bda0db5-1066-4074-9e2a-adadb1752913",
                                    "created_at": "2025-05-13T00:00:13.050315Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_autoscaling_group",
                                    "name": "EcsAutoScalingGroup",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "88dbf422-129e-4d35-ad6b-a1f42b4db09d",
                                    "created_at": "2025-05-13T00:00:13.033916Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_launch_template",
                                    "name": "EcsLaunchTemplate",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "5d8a5fb7-068c-432f-a107-c8c2bf2f375e",
                                    "created_at": "2025-05-13T00:00:13.055409Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_service",
                                    "name": "EcsServiceApp",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "5088c7d0-7e65-4d4b-be01-dda535e66e9d",
                                    "created_at": "2025-05-13T00:00:13.047029Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_task_definition",
                                    "name": "EcsTdApp",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "a5a5a5dc-0cc8-44bd-af48-f51ddd42269a",
                                    "created_at": "2025-05-13T00:00:13.057102Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_ecs_cluster_capacity_providers",
                                    "name": "cas",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "9b7f1107-2b71-4d71-a658-ebf2f3918e34",
                                    "created_at": "2025-05-13T00:00:13.032329Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "null_resource",
                                    "name": "coder_provisioner",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "d9547486-3fe3-44c2-8027-a74d0e89717c",
                                    "created_at": "2025-05-13T00:00:13.048801Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "null_resource",
                                    "name": "coder_unprovisioner",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "392a79f9-8715-4f74-b330-d62ddec16983",
                                    "created_at": "2025-05-13T00:00:13.061091Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "postgresql_database",
                                    "name": "pgChildDb",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "f8250c66-877b-4bed-8066-2a7c17c818fa",
                                    "created_at": "2025-05-13T00:00:13.064119Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "postgresql_grant",
                                    "name": "pgChildGrant",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "d3eff3c7-9bd8-4808-afd4-c3bb28519774",
                                    "created_at": "2025-05-13T00:00:13.019947Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "random_password",
                                    "name": "pgChildPassword",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "0e7a141f-9747-4b8e-96ca-91fd68feb3bc",
                                    "created_at": "2025-05-13T00:00:13.044157Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "postgresql_role",
                                    "name": "pgChildUser",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                },
                                {
                                    "id": "31a561d5-6825-4c82-836c-7bb0c35afb65",
                                    "created_at": "2025-05-13T00:00:13.038129Z",
                                    "job_id": "7afacb32-c438-48d1-b406-e6e236e2b29a",
                                    "workspace_transition": "stop",
                                    "type": "aws_lb_listener_rule",
                                    "name": "static",
                                    "hide": false,
                                    "icon": "",
                                    "daily_cost": 0
                                }
                            ],
                            "deadline": "2025-05-14T00:00:12.937759Z",
                            "max_deadline": null,
                            "status": "pending",
                            "daily_cost": 0
                        },
                        "outdated": false,
                        "name": "tra-20250525-0930",
                        "ttl_ms": 86400000,
                        "last_used_at": "2025-05-11T23:51:27.139003Z",
                        "deleting_at": null,
                        "dormant_at": null,
                        "health": {
                            "healthy": true,
                            "failing_agents": []
                        },
                        "automatic_updates": "never",
                        "allow_renames": false,
                        "favorite": false
                    }
        """;

        URI requestUri = new URI(String.format(
                "%s/api/v2/users/%s/workspace/%s",
                baseUrl,
                trainerUsername,
                environmentSessionName));
        mockServer.expect(requestTo(requestUri))
                .andExpect(method(HttpMethod.GET))
                .andRespond(withSuccess(responseJson, MediaType.APPLICATION_JSON));

        EnvironmentCreationResponseDTO environment = restClient.getWorkspaceByUserAndName(requestUri);

        Assertions.assertEquals(environmentSessionName, environment.name());
        Assertions.assertEquals(trainerUsername, environment.ownerName());
        Assertions.assertEquals("pending", environment.latestBuild().status());
    }
}