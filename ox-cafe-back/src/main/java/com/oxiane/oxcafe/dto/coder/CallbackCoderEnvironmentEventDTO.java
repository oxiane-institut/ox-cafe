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
package com.oxiane.oxcafe.dto.coder;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CallbackCoderEnvironmentEventDTO {
    @NotNull(message = "Environment token must not be null")
    @Size(min = 1, message = "Environment token must not be empty")
    private String environmentToken;

    @NotNull(message = "Environment URL must not be null")
    @Size(min = 1, message = "Environment URL must not be empty")
    private String environmentUrl;

    public String getEnvironmentToken() {
        return environmentToken;
    }

    public void setEnvironmentToken(String environmentToken) {
        this.environmentToken = environmentToken;
    }

    public String getEnvironmentUrl() {
        return environmentUrl;
    }

    public void setEnvironmentUrl(String environmentUrl) {
        this.environmentUrl = environmentUrl;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "environmentToken='" + environmentToken + '\'' +
                ", environmentUrl='" + environmentUrl + '\'' +
                '}';
    }
}
