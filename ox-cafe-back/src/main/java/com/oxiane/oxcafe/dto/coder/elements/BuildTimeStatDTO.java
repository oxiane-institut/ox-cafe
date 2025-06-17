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

public class BuildTimeStatDTO {
    @JsonProperty("p50")
    private int p50;

    @JsonProperty("p95")
    private int p95;

    public int getP50() {
        return p50;
    }

    public void setP50(int p50) {
        this.p50 = p50;
    }

    public int getP95() {
        return p95;
    }

    public void setP95(int p95) {
        this.p95 = p95;
    }
}
