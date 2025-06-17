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

public class MatchedProvisionersDTO {
    private int count;

    private int available;

    @JsonProperty("most_recently_seen")
    private OffsetDateTime mostRecentlySeen;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public int getAvailable() {
        return available;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public OffsetDateTime getMostRecentlySeen() {
        return mostRecentlySeen;
    }

    public void setMostRecentlySeen(OffsetDateTime mostRecentlySeen) {
        this.mostRecentlySeen = mostRecentlySeen;
    }
}
