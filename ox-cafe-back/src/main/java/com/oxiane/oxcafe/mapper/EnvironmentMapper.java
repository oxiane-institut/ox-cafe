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

import com.oxiane.oxcafe.Constants;
import com.oxiane.oxcafe.dto.EnvironmentDTO;
import com.oxiane.oxcafe.dto.EnvironmentPayload;
import com.oxiane.oxcafe.model.Environment;
import com.oxiane.oxcafe.model.Trainee;
import com.oxiane.oxcafe.utils.DateUtils;
import com.oxiane.oxcafe.utils.PasswordGenerator;
import com.oxiane.oxcafe.utils.StringUtils;
import com.oxiane.oxcafe.utils.TrigramGenerator;
import jakarta.validation.constraints.NotNull;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.UUID;

@Mapper(componentModel = "spring", uses = {TraineeMapper.class, DateMapper.class, ActionMapper.class})
public interface EnvironmentMapper {
    @Named("fixEnvironmentName")
    static String fixEnvironmentName(@NotNull String name) {
        if (name.length() >= Constants.MAX_SIZE_ENVIRONMENT_NAME)
            return name.substring(0, Constants.MAX_SIZE_ENVIRONMENT_NAME);
        return generateEnvironmentFixedName(name);
    }

    @Named("generateEnvironmentFixedName")
    private static String generateEnvironmentFixedName(String base) {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        return (base + "-" + uuid).substring(0, Constants.MAX_SIZE_ENVIRONMENT_NAME);
    }

    @Named("addTraineesPassword")
    static List<Trainee> addTraineesPassword(List<String> emails) {
        if (emails == null) return List.of();
        return emails.stream()
                .map(email -> new Trainee(email, PasswordGenerator.generatePasswordFromEmail(email)))
                .toList();
    }

    @Named("composeEnvironmentName")
    static String composeEnvironmentName(Environment env) {
        if (StringUtils.isNullOrBlank(env.getLogicalName())) {

            String type = env.getType() != null ? capitalize(env.getType()) : "";
            String date = DateUtils.formatDate(env.getStartDate());
            String trigram = TrigramGenerator.generateTrigram(env.getTrainerName());

            return String.format("%s %s %s", type, date, trigram).trim();
        } else {
            return env.getLogicalName();
        }
    }

    @Named("capitalize")
    private static String capitalize(String input) {
        if (input == null || input.isEmpty()) return input;
        return input.substring(0, 1).toUpperCase() + input.substring(1);
    }

    @Mapping(source = "startdate", target = "startDate", qualifiedByName = "stringToLocalDate")
    @Mapping(source = "starttime", target = "startTime", qualifiedByName = "stringToLocalTime")
    @Mapping(source = "trainees", target = "trainees", qualifiedByName = "addTraineesPassword")
    @Mapping(source = "name", target = "name", qualifiedByName = "fixEnvironmentName")
    @Mapping(target = "requesterPassword", expression = "java(com.oxiane.oxcafe.utils.PasswordGenerator.generatePasswordFromEmail(com.oxiane.oxcafe.utils.UserContextService.getCurrentUserEmail()))")
    @Mapping(target = "requesterEmail", expression = "java(com.oxiane.oxcafe.utils.UserContextService.getCurrentUserEmail())")
    @Mapping(target = "requesterName", expression = "java(com.oxiane.oxcafe.utils.UserContextService.getCurrentName())")
    @Mapping(target = "trainerPassword", expression = "java(com.oxiane.oxcafe.utils.PasswordGenerator.generatePasswordFromEmail(dto.getTrainerEmail()))")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "url", ignore = true)
    @Mapping(target = "release", ignore = true)
    @Mapping(target = "platformId", ignore = true)
    @Mapping(source = "logicalName", target = "logicalName")
    Environment toEntity(EnvironmentPayload dto);

    @Mapping(source = "startDate", target = "startdate", qualifiedByName = "localDateToString")
    @Mapping(source = "startTime", target = "starttime", qualifiedByName = "localTimeToString")
    @Mapping(source = "requesterPassword", target = "requesterPassword")
    @Mapping(source = "url", target = "url")
    @Mapping(source = "release", target = "release")
    @Mapping(source = "actions", target = "actions")
    @Mapping(source = "requesterName", target = "requesterName")
    @Mapping(source = ".", target = "name", qualifiedByName = "composeEnvironmentName")
    EnvironmentDTO toDto(Environment entity);
}