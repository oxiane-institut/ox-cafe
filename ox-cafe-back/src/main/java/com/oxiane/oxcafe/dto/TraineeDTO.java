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

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class TraineeDTO {

    @Email(message = "Trainee email must be valid")
    @NotBlank(message = "Trainee email is required")
    private String email;

    @NotBlank(message = "Trainee password is required")
    private String password;

    private TraineeEnvironmentDTO traineeEnvironmentDTO;

    public TraineeDTO() {
    }

    public TraineeDTO(String email, String password, TraineeEnvironmentDTO traineeEnvironment) {
        this.email = email;
        this.password = password;
        this.traineeEnvironmentDTO = traineeEnvironment;
    }

    public TraineeEnvironmentDTO getTraineeEnvironment() {
        return traineeEnvironmentDTO;
    }

    public void setTraineeEnvironment(TraineeEnvironmentDTO traineeEnvironment) {
        this.traineeEnvironmentDTO = traineeEnvironment;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}