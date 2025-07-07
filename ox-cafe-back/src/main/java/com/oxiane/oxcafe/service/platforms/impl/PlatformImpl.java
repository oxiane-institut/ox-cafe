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
package com.oxiane.oxcafe.service.platforms.impl;

import com.oxiane.oxcafe.model.ActionResponse;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.TraineeEnvironment;
import com.oxiane.oxcafe.model.UserSettings;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;

public interface PlatformImpl {
    Environment createEnvironment(Environment environment);

    Map<Long, Environment.Status> getStatus(List<Environment> environments);

    Environment.Status getStatus(Environment environment);

    String getReleases(String environmentName);

    String getRelease(String environmentName);

    Environment completeEnvironment(Environment environment);

    List<TraineeEnvironment> getTraineesEnvironments(Environment environment);

    EnumSet<Environment.ActionTypes> getAvailableActionTypesByStatus(Environment.Status status);

    ActionResponse stopEnvironment(Environment environment);

    ActionResponse startEnvironment(Environment environment);

    ActionResponse deleteEnvironment(Environment environment);

    ActionResponse stopTraineeVMById(Environment environment, String traineeEnvironmentId);

    ActionResponse startTraineeVMById(Environment environment, String idTraineeVM);

    ActionResponse deleteTraineeVMById(Environment environment, String idTraineeVM);

    UserSettings getCurrentUserSettings();
}
