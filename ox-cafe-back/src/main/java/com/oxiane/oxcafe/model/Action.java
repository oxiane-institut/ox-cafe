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

public class Action {

    private final String rel;
    private final String href;
    private final String method;
    private final boolean enabled;
    private final String category;
    private final boolean shouldBeConfirmed;

    private Action(Builder builder) {
        this.rel = builder.rel;
        this.href = builder.href;
        this.method = builder.method;
        this.enabled = builder.enabled;
        this.category = builder.category;
        this.shouldBeConfirmed = builder.shouldBeConfirmed;
    }

    public String getRel() {
        return rel;
    }

    public String getHref() {
        return href;
    }

    public String getMethod() {
        return method;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getCategory() {
        return category;
    }

    public boolean isShouldBeConfirmed() {
        return shouldBeConfirmed;
    }
    
    public static class Builder {
        private String rel;
        private String href;
        private String method;
        private boolean enabled;
        private String category;
        private boolean shouldBeConfirmed;

        public Builder rel(String rel) {
            this.rel = rel;
            return this;
        }

        public Builder href(String href) {
            this.href = href;
            return this;
        }

        public Builder method(String method) {
            this.method = method;
            return this;
        }

        public Builder enabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public Builder category(String category) {
            this.category = category;
            return this;
        }

        public Builder shouldBeConfirmed(boolean shouldBeConfirmed) {
            this.shouldBeConfirmed = shouldBeConfirmed;
            return this;
        }

        public Action build() {
            return new Action(this);
        }
    }
}