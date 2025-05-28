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
                "requesterEmail='" + getRequesterEmail() + '\'' +
                ", trainerName='" + getTrainerName() + '\'' +
                ", trainerEmail='" + getTrainerEmail() + '\'' +
                ", trainerPassword='" + getTrainerPassword() + '\'' +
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
