package com.oxiane.oxcafe.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Entity
@Table(name = "environments")
public class Environment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String requesterEmail;
    private String requesterPassword;
    private String trainerName;
    private String trainerEmail;
    private String trainerPassword;
    private LocalDate startDate;
    private LocalTime startTime;
    private Integer duration;
    private String durationUnit;
    private String name;
    private String type;
    @Transient
    private Status status;
    @ElementCollection
    @CollectionTable(name = "environment_trainees", joinColumns = @JoinColumn(name = "environment_id"))
    private List<Trainee> trainees;

    @ElementCollection
    @CollectionTable(name = "platform_params", joinColumns = @JoinColumn(name = "environment_id"))
    @MapKeyColumn(name = "param_key")
    @Column(name = "param_value")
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

    public void addTraineesEnvironments(List<TraineeEnvironment> traineeEnvironments) {
        Map<String, TraineeEnvironment> envMap = traineeEnvironments.stream()
                .collect(Collectors.toMap(TraineeEnvironment::ownerName, Function.identity()));

        trainees.forEach(trainee ->
                Optional.ofNullable(envMap.get(trainee.getUsername()))
                        .ifPresent(trainee::setTraineeEnvironment)
        );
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

    public String getTrainerPassword() {
        return trainerPassword;
    }

    public void setTrainerPassword(String trainerPassword) {
        this.trainerPassword = trainerPassword;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Trainee> getTrainees() {
        return trainees;
    }

    public void setTrainees(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Environment{" +
                "id=" + id +
                ", requesterEmail='" + requesterEmail + '\'' +
                ", trainerName='" + trainerName + '\'' +
                ", trainerEmail='" + trainerEmail + '\'' +
                ", trainerPassword='" + trainerPassword + '\'' +
                ", startDate=" + startDate +
                ", startTime=" + startTime +
                ", duration=" + duration +
                ", durationUnit='" + durationUnit + '\'' +
                ", type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", trainees=" + trainees +
                ", platformParams" + platformParams +
                '}';
    }


    /**** AJOUT ***/
    public Trainer getTrainer() {
        String email = getTrainerEmail();
        String userName = email.substring(0, email.indexOf('@'));

        return new Trainer.Builder().username(userName)
                .name(getTrainerName())
                .email(email)
                .password(getTrainerPassword())
                .build();
    }

    public enum Status {
        PENDING("pending"),
        STARTING("starting"),
        RUNNING("running"),
        STOPPING("stopping"),
        STOPPED("stopped"),
        FAILED("failed"),
        CANCELING("canceling"),
        CANCELED("canceled"),
        DELETING("deleting"),
        DELETED("deleted"),
        UNKNOWN("unknown"),
        UNFOUND("unfound");

        private final String value;

        Status(String value) {
            this.value = value;
        }

        public static Status fromValueOrUnknown(String value) {
            return Arrays.stream(values())
                    .filter(s -> s.value.equalsIgnoreCase(value))
                    .findFirst()
                    .orElse(UNKNOWN);
        }

        @Override
        public String toString() {
            return value;
        }
    }
}