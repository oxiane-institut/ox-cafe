package com.oxiane.oxcafe.dto;

import com.oxiane.oxcafe.utils.EmailUtils;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class TraineeDTO {

    @Email(message = "Trainee email must be valid")
    @NotBlank(message = "Trainee email is required")
    private String email;

    @NotBlank(message = "Trainee password is required")
    private String password;

    private TraineeEnvironmentDTO traineeEnvironment;

    public TraineeDTO() {
    }

    public TraineeDTO(String email, String password, TraineeEnvironmentDTO traineeEnvironment) {
        this.email = email;
        this.password = password;
        this.traineeEnvironment = traineeEnvironment;
    }

    public TraineeEnvironmentDTO getTraineeEnvironment() {
        return traineeEnvironment;
    }

    public void setTraineeEnvironment(TraineeEnvironmentDTO traineeEnvironment) {
        this.traineeEnvironment = traineeEnvironment;
    }

    public String getUsername() {
        return email.substring(0, email.indexOf('@'));
    }

    public String getName() {
        return EmailUtils.formatEmailPrefixWithSpaces(getUsername());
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