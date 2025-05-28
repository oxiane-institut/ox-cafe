package com.oxiane.oxcafe.dto;

import com.oxiane.oxcafe.Constants;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EnvironmentCommonDTO {
    @NotNull(message = "Requester email is required")
    @Email(message = "Requester email must be valid")
    private String requesterEmail;

    @NotNull(message = "Trainer name is required")
    @Size(min = 1, message = "Trainer name cannot be empty")
    private String trainerName;

    @NotNull(message = "Trainer email is required")
    @Email(message = "Trainer email must be valid")
    private String trainerEmail;

    @NotNull(message = "Trainer password is required")
    @Size(min = 1, message = "Trainer password cannot be empty")
    private String trainerPassword;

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

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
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

    public String getTrainerPassword() {
        return trainerPassword;
    }

    public void setTrainerPassword(String trainerPassword) {
        this.trainerPassword = trainerPassword;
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
