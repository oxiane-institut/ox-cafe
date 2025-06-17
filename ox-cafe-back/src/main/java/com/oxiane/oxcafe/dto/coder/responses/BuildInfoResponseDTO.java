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

public class BuildInfoResponseDTO {
    @JsonProperty("external_url")
    private String externalUrl;

    @JsonProperty("version")
    private String version;

    @JsonProperty("dashboard_url")
    private String dashboardUrl;

    @JsonProperty("telemetry")
    private boolean telemetry;

    @JsonProperty("workspace_proxy")
    private boolean workspaceProxy;

    @JsonProperty("agent_api_version")
    private String agentApiVersion;

    @JsonProperty("provisioner_api_version")
    private String provisionerApiVersion;

    @JsonProperty("upgrade_message")
    private String upgradeMessage;

    @JsonProperty("deployment_id")
    private String deploymentId;

    // Getters and Setters

    public String getExternalUrl() {
        return externalUrl;
    }

    public void setExternalUrl(String externalUrl) {
        this.externalUrl = externalUrl;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getDashboardUrl() {
        return dashboardUrl;
    }

    public void setDashboardUrl(String dashboardUrl) {
        this.dashboardUrl = dashboardUrl;
    }

    public boolean isTelemetry() {
        return telemetry;
    }

    public void setTelemetry(boolean telemetry) {
        this.telemetry = telemetry;
    }

    public boolean isWorkspaceProxy() {
        return workspaceProxy;
    }

    public void setWorkspaceProxy(boolean workspaceProxy) {
        this.workspaceProxy = workspaceProxy;
    }

    public String getAgentApiVersion() {
        return agentApiVersion;
    }

    public void setAgentApiVersion(String agentApiVersion) {
        this.agentApiVersion = agentApiVersion;
    }

    public String getProvisionerApiVersion() {
        return provisionerApiVersion;
    }

    public void setProvisionerApiVersion(String provisionerApiVersion) {
        this.provisionerApiVersion = provisionerApiVersion;
    }

    public String getUpgradeMessage() {
        return upgradeMessage;
    }

    public void setUpgradeMessage(String upgradeMessage) {
        this.upgradeMessage = upgradeMessage;
    }

    public String getDeploymentId() {
        return deploymentId;
    }

    public void setDeploymentId(String deploymentId) {
        this.deploymentId = deploymentId;
    }
}
