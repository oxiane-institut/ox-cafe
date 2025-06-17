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

import java.util.List;
import java.util.Objects;

public class UpdateRolesDTO {
    private final List<String> roles;

    private UpdateRolesDTO(Builder builder) {
        this.roles = builder.roles;
    }

    public List<String> getRoles() {
        return roles;
    }

    @Override
    public String toString() {
        return "RolesDTO{" +
                "roles=" + roles +
                '}';
    }

    public static class Builder {
        private List<String> roles;

        public Builder roles(List<String> roles) {
            this.roles = roles;
            return this;
        }

        public UpdateRolesDTO build() {
            Objects.requireNonNull(roles, "roles must not be null");
            return new UpdateRolesDTO(this);
        }
    }
}
