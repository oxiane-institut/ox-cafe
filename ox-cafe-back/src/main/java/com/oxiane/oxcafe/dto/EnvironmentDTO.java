package com.oxiane.oxcafe.dto;

import com.oxiane.oxcafe.model.Environment;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EnvironmentDTO extends EnvironmentCommonDTO {

    @NotNull(message = "Id is required")
    private Long id;

    private Environment.Status status;
    @NotNull(message = "Trainees list is required")
    @Size(min = 1, message = "At least one trainee email must be provided")
    @Valid
    private List<TraineeDTO> traineesDTO;

    private Map<String, String> platformParams = new HashMap<>();

    public Map<String, String> getPlatformParams() {
        return platformParams;
    }

    public void setPlatformParams(Map<String, String> platformParams) {
        this.platformParams = platformParams;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Environment.Status getStatus() {
        return status;
    }

    public void setStatus(Environment.Status status) {
        this.status = status;
    }

    public List<TraineeDTO> getTrainees() {
        return traineesDTO;
    }

    public void setTrainees(List<TraineeDTO> traineesDTO) {
        this.traineesDTO = traineesDTO;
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
                ", traineesDTO=" + traineesDTO.stream().map(TraineeDTO::toString) +
                ", status=" + status +
                '}';
    }
}
