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
package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.model.Environment;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

public final class CoderWorkspaceActionRegistry {

    private static final Map<Environment.Status, EnumSet<Environment.ActionTypes>> ACTIONS_BY_STATUS = new EnumMap<>(Environment.Status.class);

    static {
        ACTIONS_BY_STATUS.put(Environment.Status.PENDING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.STARTING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.RUNNING, EnumSet.of(
                        Environment.ActionTypes.STOP
                        , Environment.ActionTypes.DELETE
                        , Environment.ActionTypes.PDF_RENDERING
                        , Environment.ActionTypes.HTML_RENDERING
                        , Environment.ActionTypes.ADD_TRAINEE
                )
        );
        ACTIONS_BY_STATUS.put(Environment.Status.STOPPING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.STOPPED, EnumSet.of(
                        Environment.ActionTypes.START
                        , Environment.ActionTypes.DELETE
                        , Environment.ActionTypes.PDF_RENDERING
                        , Environment.ActionTypes.HTML_RENDERING
                )
        );
        ACTIONS_BY_STATUS.put(Environment.Status.FAILED, EnumSet.of(Environment.ActionTypes.DELETE));
        ACTIONS_BY_STATUS.put(Environment.Status.CANCELING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.CANCELED, EnumSet.of(Environment.ActionTypes.DELETE));
        ACTIONS_BY_STATUS.put(Environment.Status.DELETING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.DELETED, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.UNKNOWN, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.UNFOUND, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.COMPLETING, EnumSet.noneOf(Environment.ActionTypes.class));
    }

    private CoderWorkspaceActionRegistry() {
    }

    static EnumSet<Environment.ActionTypes> getAvailableActionTypesByStatus(Environment.Status status) {
        return ACTIONS_BY_STATUS.getOrDefault(status, EnumSet.noneOf(Environment.ActionTypes.class));
    }

    static boolean isActionAllowed(Environment.Status status, Environment.ActionTypes action) {
        return getAvailableActionTypesByStatus(status).contains(action);
    }

    static boolean isNotActionAllowed(Environment.Status status, Environment.ActionTypes action) {
        return !isActionAllowed(status, action);
    }
}
