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
package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.model.Action;
import com.oxiane.oxcafe.model.Environment;

import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class ActionTypesMapper {

    private static final String BASE_PATH = "/api/environments";

    private ActionTypesMapper() {
    }


    public static List<Action> mapToEnvironmentActions(Set<Environment.ActionTypes> enabledActionTypes, long environmentId) {
        return Arrays.stream(Environment.ActionTypes.values())
                .map(type -> new Action.Builder()
                        .rel(type.getRel())
                        .href(URI.create(BASE_PATH + "/" + environmentId + "/" + type.getUrlEnd()).toASCIIString())
                        .method(type.getMethod())
                        .enabled(enabledActionTypes.contains(type))
                        .category(type.getCategory())
                        .shouldBeConfirmed(type.isShouldBeConfirmed())
                        .build())
                .toList();
    }

    public static List<Action> mapToTraineeEnvironmentActions(Set<Environment.ActionTypes> enabledActionTypes, long environmentId, String traineeId) {
        return Arrays.stream(Environment.ActionTypes.values())
                .filter(type -> type.getCategory().equals(Environment.CATEGORY.LIFECYCLE.getCategory()))
                .map(type -> new Action.Builder()
                        .rel(type.getRel())
                        .href(URI.create(BASE_PATH + "/" + environmentId + "/vm/" + traineeId + "/" + type.getUrlEnd()).toASCIIString())
                        .method(type.getMethod())
                        .enabled(enabledActionTypes.contains(type))
                        .category(type.getCategory())
                        .shouldBeConfirmed(type.isShouldBeConfirmed())
                        .build())
                .toList();
    }
}
