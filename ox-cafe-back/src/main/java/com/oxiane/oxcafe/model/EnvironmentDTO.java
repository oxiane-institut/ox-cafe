package com.oxiane.oxcafe.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public class EnvironmentDTO {

    @NotNull(message = "Requester email is required")
    @Email(message = "Requester email must be valid")
    private String requesterEmail;

    @NotNull(message = "Trainer email is required")
    @Email(message = "Trainer email must be valid")
    private String trainerEmail;

    @NotNull(message = "Password is required")
    private String password;

    @NotNull(message = "Start date is required")
    private String startdate;

    @NotNull(message = "Start time is required")
    private String starttime;

    @NotNull(message = "Duration is required")
    private Integer duration;

    @NotNull(message = "Duration unit is required")
    private String durationUnit;

    @NotNull(message = "Environment type is required")
    private String environmentType;

    @NotNull(message = "Environment name is required")
    @Size(min = 1, message = "Environment name cannot be empty")
    private String environmentName;

    @NotNull(message = "The list of trainees must not be null")
    @Size(min = 1, message = "There must be at least one trainee")
    private List<String> trainees;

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
}
