package com.oxiane.oxcafe.dto;

import jakarta.validation.constraints.NotNull;

public class EnvironmentDTO extends EnvironmentPayload {

    @NotNull(message = "Id is required")
    private Integer id;

    private String status;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "EnvironmentDTO{" +
                "id='" + id + '\'' +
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
                ", trainees=" + getTrainees() +
                ", status=" + getStatus() +
                '}';
    }
}
