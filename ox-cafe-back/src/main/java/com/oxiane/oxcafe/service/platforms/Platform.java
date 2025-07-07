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
package com.oxiane.oxcafe.service.platforms;

import com.oxiane.oxcafe.mapper.ActionTypesMapper;
import com.oxiane.oxcafe.model.*;
import com.oxiane.oxcafe.service.platforms.impl.PlatformImpl;
import org.springframework.stereotype.Component;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;

@Component
public class Platform {
    private final PlatformImpl platformImpl;

    public Platform(PlatformImpl platformImpl) {
        this.platformImpl = platformImpl;
    }

    public Environment createEnvironment(Environment environment) {
        return platformImpl.createEnvironment(environment);
    }

    public Map<Long, Environment.Status> getStatus(List<Environment> environments) {
        return platformImpl.getStatus(environments);
    }

    public Environment.Status getStatus(Environment environment) {
        return platformImpl.getStatus(environment);
    }

    public String getRelease(Environment environment) {
        if (environment.getStatus() != Environment.Status.UNFOUND) {
            return platformImpl.getRelease(environment.getName());
        }
        return "";
    }

    public String getReleases(String environmentName) {
        return platformImpl.getReleases(environmentName);
    }

    public Environment completeEnvironment(Environment environment) {
        return platformImpl.completeEnvironment(environment);
    }

    public List<TraineeEnvironment> getTraineesEnvironments(Environment environment) {
        return platformImpl.getTraineesEnvironments(environment);
    }

    public List<Action> getAvailableActions(Environment environment) {
        EnumSet<Environment.ActionTypes> availableActionTypes = platformImpl.getAvailableActionTypesByStatus(environment.getStatus());

        return ActionTypesMapper.mapToEnvironmentActions(platformImpl.getAvailableActionTypesByStatus(environment.getStatus()), environment.getId());
    }

    public ActionResponse stopEnvironment(Environment environment) {
        return platformImpl.stopEnvironment(environment);
    }

    public ActionResponse startEnvironment(Environment environment) {
        return platformImpl.startEnvironment(environment);
    }

    public ActionResponse deleteEnvironment(Environment environment) {
        return platformImpl.deleteEnvironment(environment);
    }

    public ActionResponse stopTraineeVMById(Environment environment, String idTraineeVM) {
        return platformImpl.stopTraineeVMById(environment, idTraineeVM);
    }

    public ActionResponse startTraineeVMById(Environment environment, String idTraineeVM) {
        return platformImpl.startTraineeVMById(environment, idTraineeVM);
    }

    public ActionResponse deleteTraineeVMById(Environment environment, String idTraineeVM) {
        return platformImpl.deleteTraineeVMById(environment, idTraineeVM);
    }

    public UserSettings getCurrentUserSettings() {
        return platformImpl.getCurrentUserSettings();
    }
}
