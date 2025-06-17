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
package com.oxiane.oxcafe.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class EnvironmentPayload extends EnvironmentCommonDTO {

    @NotNull(message = "Trainees list is required")
    @Size(min = 1, message = "At least one trainee email must be provided")
    @Valid
    private List<@Email(message = "Each trainee must have a valid email address") String> trainees;

    public List<String> getTrainees() {
        return trainees;
    }

    public void setTrainees(List<String> trainees) {
        this.trainees = trainees;
    }

    public String toString() {
        return "EnvironmentPayload{" +
                ", trainerName='" + getTrainerName() + '\'' +
                ", trainerEmail='" + getTrainerEmail() + '\'' +
                ", startdate='" + getStartdate() + '\'' +
                ", starttime='" + getStarttime() + '\'' +
                ", duration=" + getDuration() +
                ", durationUnit='" + getDurationUnit() + '\'' +
                ", type='" + getType() + '\'' +
                ", name='" + getName() + '\'' +
                ", trainees=" + trainees +
                '}';
    }

}
