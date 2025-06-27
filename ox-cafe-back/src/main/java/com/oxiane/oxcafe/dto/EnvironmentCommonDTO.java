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

import com.oxiane.oxcafe.Constants;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EnvironmentCommonDTO {
    @NotNull(message = "Trainer name is required")
    @Size(min = 1, message = "Trainer name cannot be empty")
    private String trainerName;

    @NotNull(message = "Trainer email is required")
    @Email(message = "Trainer email must be valid")
    private String trainerEmail;


    @NotNull(message = "Start date is required")
    @Size(min = 1, message = "Start date  cannot be empty")
    private String startdate;

    @NotNull(message = "Start time is required")
    @Size(min = 1, message = "Start time cannot be empty")
    private String starttime;

    @NotNull(message = "Duration is required")
    private Integer duration;

    @NotNull(message = "Duration unit is required")
    @Size(min = 1, message = "Duration unit be empty")
    private String durationUnit;

    @NotNull(message = "Environment type is required")
    @Size(min = 1, message = "Type be empty")
    private String type;

    @NotNull(message = "Environment name is required")
    @Size(min = 1, message = "Name cannot be empty")
    @Size(max = Constants.MAX_SIZE_ENVIRONMENT_NAME, message = "Environment name must be at most "
            + Constants.MAX_SIZE_ENVIRONMENT_NAME + " characters long")
    private String name;

    @NotNull(message = "Logical name is required")
    @Size(min = 1, message = "Logical Name cannot be empty")
    private String logicalName;

    public String getLogicalName() {
        return logicalName;
    }

    public void setLogicalName(String logicalName) {
        this.logicalName = logicalName;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public String getTrainerEmail() {
        return trainerEmail;
    }

    public void setTrainerEmail(String trainerEmail) {
        this.trainerEmail = trainerEmail;
    }

    public String getStartdate() {
        return startdate;
    }

    public void setStartdate(String startdate) {
        this.startdate = startdate;
    }

    public String getStarttime() {
        return starttime;
    }

    public void setStarttime(String starttime) {
        this.starttime = starttime;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getDurationUnit() {
        return durationUnit;
    }

    public void setDurationUnit(String durationUnit) {
        this.durationUnit = durationUnit;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
