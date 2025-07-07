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
package com.oxiane.oxcafe.service.platforms.impl.fake;

import com.oxiane.oxcafe.model.ActionResponse;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.TraineeEnvironment;
import com.oxiane.oxcafe.model.UserSettings;
import com.oxiane.oxcafe.service.platforms.impl.PlatformImpl;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Profile("fake")
@Component
public class FakePlatformImpl implements PlatformImpl {
    @Override
    public Environment createEnvironment(Environment environment) {
        return environment;
    }

    @Override
    public Map<Long, Environment.Status> getStatus(List<Environment> environments) {
        return environments.stream().collect(Collectors.toMap(Environment::getId, env -> Environment.Status.UNFOUND));
    }

    @Override
    public Environment.Status getStatus(Environment environment) {
        return Environment.Status.UNFOUND;
    }

    @Override
    public String getReleases(String environmentName) {
        return "fake v1 for" + environmentName;
    }

    @Override
    public String getRelease(String workspaceName) {
        return "fake v2 for" + workspaceName;
    }

    @Override
    public Environment completeEnvironment(Environment environment) {
        return environment;
    }

    @Override
    public List<TraineeEnvironment> getTraineesEnvironments(Environment environment) {
        try {
            return List.of(new TraineeEnvironment(Environment.Status.UNFOUND, "noOwner", new URI("anywhere").toURL(), List.of()));
        } catch (URISyntaxException | MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public EnumSet<Environment.ActionTypes> getAvailableActionTypesByStatus(Environment.Status status) {
        return EnumSet.noneOf(Environment.ActionTypes.class);
    }


    @Override
    public ActionResponse stopEnvironment(Environment environment) {
        return new ActionResponse.Builder()
                .status(Environment.Status.STOPPING.toString())
                .message("Environment stopping successfully")
                .build();
    }

    @Override
    public ActionResponse startEnvironment(Environment environment) {
        return new ActionResponse.Builder()
                .status(Environment.Status.STARTING.toString())
                .message("Environment starting successfully")
                .build();
    }

    @Override
    public ActionResponse deleteEnvironment(Environment environment) {
        return new ActionResponse.Builder()
                .status(Environment.Status.DELETING.toString())
                .message("Environment deleting successfully")
                .build();
    }

    @Override
    public ActionResponse stopTraineeVMById(Environment environment, String traineeEnvironmentId) {
        return new ActionResponse.Builder()
                .message("Trainee VM with ID " + traineeEnvironmentId + " stopping successfully")
                .build();
    }

    @Override
    public ActionResponse startTraineeVMById(Environment environment, String traineeEnvironmentId) {
        return new ActionResponse.Builder()
                .message("Trainee VM with ID " + traineeEnvironmentId + " starting successfully")
                .build();
    }

    @Override
    public ActionResponse deleteTraineeVMById(Environment environment, String traineeEnvironmentId) {
        return new ActionResponse.Builder()
                .message("Trainee VM with ID " + traineeEnvironmentId + " starting successfully")
                .build();
    }

    @Override
    public UserSettings getCurrentUserSettings() {
        return new UserSettings("name", "email");
    }
}
