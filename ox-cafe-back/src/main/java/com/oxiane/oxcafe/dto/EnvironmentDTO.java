package com.oxiane.oxcafe.dto;

import com.oxiane.oxcafe.Constants;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class EnvironmentDTO {

    @NotNull(message = "Requester email is required")
    @Email(message = "Requester email must be valid")
    private String requesterEmail;

    @NotNull(message = "Trainer name is required")
    @Size(min = 1, message = "Trainer name cannot be empty")
    private String trainerName;

    @NotNull(message = "Trainer email is required")
    @Email(message = "Trainer email must be valid")
    private String trainerEmail;

    @NotNull(message = "Password is required")
    @Size(min = 1, message = "Password cannot be empty")
    private String password;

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
    @Size(min = 1, message = "Environment type be empty")
    private String environmentType;

    @NotNull(message = "Environment name is required")
    @Size(min = 1, message = "Environment name cannot be empty")
    @Size(max = Constants.MAX_SIZE_ENVIRONMENT_NAME, message = "Environment name must be at most " + Constants.MAX_SIZE_ENVIRONMENT_NAME +" characters long")
    private String environmentName;

    @NotNull(message = "Trainees list is required")
    @Size(min = 1, message = "At least one trainee email must be provided")
    @Valid
    private List<@Email(message = "Each trainee must have a valid email address") String> trainees;

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public List<String> getTrainees() {
        return trainees;
    }

    public void setTrainees(List<String> trainees) {
        this.trainees = trainees;
    }

    public String getRequesterEmail() {
        return requesterEmail;
    }

    public void setRequesterEmail(String requesterEmail) {
        this.requesterEmail = requesterEmail;
    }

    public String getTrainerEmail() {
        return trainerEmail;
    }

    public void setTrainerEmail(String trainerEmail) {
        this.trainerEmail = trainerEmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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

    public String getEnvironmentType() {
        return environmentType;
    }

    public void setEnvironmentType(String environmentType) {
        this.environmentType = environmentType;
    }

    public String getEnvironmentName() {
        return environmentName;
    }

    public void setEnvironmentName(String environmentName) {
        this.environmentName = environmentName;
    }

    @Override
    public String toString() {
        return "EnvironmentDTO{" +
                "requesterEmail='" + requesterEmail + '\'' +
                ", trainerName='" + trainerName + '\'' +
                ", trainerEmail='" + trainerEmail + '\'' +
                ", password='" + password + '\'' +
                ", startdate='" + startdate + '\'' +
                ", starttime='" + starttime + '\'' +
                ", duration=" + duration +
                ", durationUnit='" + durationUnit + '\'' +
                ", environmentType='" + environmentType + '\'' +
                ", environmentName='" + environmentName + '\'' +
                ", trainees=" + trainees +
                '}';
    }
}
