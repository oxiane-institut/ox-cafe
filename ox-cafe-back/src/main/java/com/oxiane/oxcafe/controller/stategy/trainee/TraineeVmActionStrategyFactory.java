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
package com.oxiane.oxcafe.controller.stategy.trainee;

import com.oxiane.oxcafe.model.Environment;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class TraineeVmActionStrategyFactory {

    private final Map<Environment.Status, TraineeVmActionStrategy> strategyMap;

    public TraineeVmActionStrategyFactory(List<TraineeVmActionStrategy> strategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(TraineeVmActionStrategy::getTargetStatus, Function.identity()));
    }

    public Optional<TraineeVmActionStrategy> getStrategy(Environment.Status status) {
        return Optional.ofNullable(strategyMap.get(status));
    }
}
