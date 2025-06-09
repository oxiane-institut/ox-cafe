package com.oxiane.oxcafe.dto;

import com.oxiane.oxcafe.model.Environment;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.net.URL;
import java.util.List;

public class EnvironmentDTO extends EnvironmentCommonDTO {

    @NotNull(message = "Id is required")
    private Long id;
    @NotNull(message = "Requester email is required")
    @Email(message = "Requester email must be valid")
    private String requesterEmail;
    @NotNull(message = "Requester password is required")
    private String requesterPassword;
    @NotNull(message = "Trainer password is required")
    @Size(min = 1, message = "Trainer password cannot be empty")
    private String trainerPassword;
    @NotNull(message = "Requester username is required")
    private String requesterUsername;
    private Environment.Status status;
    @NotNull(message = "Trainees list is required")
    @Size(min = 1, message = "At least one trainee email must be provided")
    @Valid
    private List<TraineeDTO> traineesDTO;
    @NotNull(message = "URL is required")
    private URL url;
    @NotNull(message = "platformRelease is required")
    private String platformRelease;

    public String getRequesterUsername() {
        return requesterUsername;
    }

    public void setRequesterUsername(String requesterUsername) {
        this.requesterUsername = requesterUsername;
    }

    public String getPlatformRelease() {
        return platformRelease;
    }

    public void setPlatformRelease(String platformRelease) {
        this.platformRelease = platformRelease;
    }

    public URL getUrl() {
        return url;
    }

    public void setUrl(URL url) {
        this.url = url;
    }

    public String getTrainerPassword() {
        return trainerPassword;
    }

    public void setTrainerPassword(String trainerPassword) {
        this.trainerPassword = trainerPassword;
    }

    public String getRequesterEmail() {
        return requesterEmail;
    }

    public void setRequesterEmail(String requesterEmail) {
        this.requesterEmail = requesterEmail;
    }

    public String getRequesterPassword() {
        return requesterPassword;
    }

    public void setRequesterPassword(String requesterPassword) {
        this.requesterPassword = requesterPassword;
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
                "requesterEmail='" + requesterEmail + '\'' +
                "requesterPassword='" + requesterPassword + '\'' +
                ", trainerName='" + getTrainerName() + '\'' +
                ", trainerEmail='" + getTrainerEmail() + '\'' +
                ", trainerPassword='" + trainerPassword + '\'' +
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
