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
package com.oxiane.oxcafe.model;

public class ActionResponse {

    private final String environmentId;
    private final String requestedAction;
    private final boolean accepted;
    private final boolean subWorkspacesAcknowledged;
    private final String status;
    private final String message;

    private ActionResponse(Builder builder) {
        this.environmentId = builder.environmentId;
        this.requestedAction = builder.requestedAction;
        this.accepted = builder.accepted;
        this.subWorkspacesAcknowledged = builder.subWorkspacesAcknowledged;
        this.status = builder.status;
        this.message = builder.message;
    }

    public String getEnvironmentId() {
        return environmentId;
    }

    public String getRequestedAction() {
        return requestedAction;
    }

    public boolean isAccepted() {
        return accepted;
    }

    public boolean isSubWorkspacesAcknowledged() {
        return subWorkspacesAcknowledged;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public static class Builder {
        private String environmentId;
        private String requestedAction;
        private boolean accepted;
        private boolean subWorkspacesAcknowledged;
        private String status;
        private String message;

        public Builder environmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }

        public Builder requestedAction(String requestedAction) {
            this.requestedAction = requestedAction;
            return this;
        }

        public Builder accepted(boolean accepted) {
            this.accepted = accepted;
            return this;
        }

        public Builder subWorkspacesAcknowledged(boolean subWorkspacesAcknowledged) {
            this.subWorkspacesAcknowledged = subWorkspacesAcknowledged;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public ActionResponse build() {
            return new ActionResponse(this);
        }
    }
}