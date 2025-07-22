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
package com.oxiane.oxcafe.model;

import com.oxiane.oxcafe.utils.EmailUtils;
import jakarta.persistence.*;

import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Entity
@Table(name = "environments")
public class Environment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String requesterName;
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
    @Column(name = "is_completed", nullable = false)
    private Boolean isCompleted = false;
    @ElementCollection
    @CollectionTable(name = "environment_trainees", joinColumns = @JoinColumn(name = "environment_id"))
    private List<Trainee> trainees;
    private URL url;
    private String platformId;
    private String logicalName;

    @Transient
    private String release;
    @Transient
    private Status status = Status.UNFOUND;
    @Transient
    private List<Action> actions;

    public String getRequesterName() {
        return requesterName;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }

    public String getLogicalName() {
        return logicalName;
    }

    public void setLogicalName(String logicalName) {
        this.logicalName = logicalName;
    }

    public List<Action> getActions() {
        return actions;
    }

    public void setActions(List<Action> actions) {
        this.actions = actions;
    }

    public URL getUrl() {
        return url;
    }

    public void setUrl(URL url) {
        this.url = url;
    }

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getRelease() {
        return release;
    }

    public void setRelease(String release) {
        this.release = release;
    }

    public Boolean getCompleted() {
        return isCompleted;
    }

    public void setCompleted(Boolean completed) {
        isCompleted = completed;
    }

    public boolean needToBeCompleted() {
        return status == Status.RUNNING && !getCompleted();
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

    public void addTrainee(Trainee trainee) {
        trainees.add(trainee);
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
                '}';
    }

    public Trainer getTrainer() {
        String email = getTrainerEmail();
        String userName = EmailUtils.convertToUserName(email);

        return new Trainer.Builder()
                .username(userName)
                .name(getTrainerName())
                .email(email)
                .password(getTrainerPassword())
                .build();
    }


    public enum Method {
        GET("GET"),
        POST("POST"),
        PUT("PUT"),
        DELETE("DELETE");

        private final String method;

        Method(String method) {
            this.method = method;
        }

        public String getMethod() {
            return method;
        }

        @Override
        public String toString() {
            return method;
        }
    }

    public enum CATEGORY {
        LIFECYCLE("lifecycle"),
        MANAGEMENT("management"),
        RENDERING("rendering");

        private final String category;

        CATEGORY(String category) {
            this.category = category;
        }

        public String getCategory() {
            return category;
        }

        @Override
        public String toString() {
            return category;
        }
    }

    public enum REL {
        START("start"),
        STOP("stop"),
        DELETE("delete"),
        ADD_TRAINEE("add-trainee"),
        PDF("application/pdf"),
        HTML("text/html");

        private final String rel;

        REL(String rel) {
            this.rel = rel;
        }

        public String getRel() {
            return rel;
        }

        @Override
        public String toString() {
            return rel;
        }
    }

    public enum ActionTypes {

        START(REL.START, false, Method.PUT, CATEGORY.LIFECYCLE, "/state?target=running"),
        STOP(REL.STOP, false, Method.PUT, CATEGORY.LIFECYCLE, "/state?target=stopped"),
        DELETE(REL.DELETE, true, Method.PUT, CATEGORY.LIFECYCLE, "/state?target=deleted"),
        PDF_RENDERING(REL.PDF, false, Method.GET, CATEGORY.RENDERING, ""),
        HTML_RENDERING(REL.HTML, false, Method.GET, CATEGORY.RENDERING, ""),
        ADD_TRAINEE(REL.ADD_TRAINEE, false, Method.POST, CATEGORY.MANAGEMENT, "/trainees/add");

        private final REL rel;
        private final boolean shouldBeConfirmed;
        private final Method method;
        private final CATEGORY category;
        private final String urlEnd;

        ActionTypes(REL rel, boolean shouldBeConfirmed, Method method, CATEGORY category, String urlEnd) {
            this.rel = rel;
            this.shouldBeConfirmed = shouldBeConfirmed;
            this.method = method;
            this.category = category;
            this.urlEnd = urlEnd;
        }

        public String getUrlEnd() {
            return urlEnd;
        }

        public String getCategory() {
            return category.getCategory();
        }

        public String getRel() {
            return rel.getRel();
        }

        public boolean isShouldBeConfirmed() {
            return shouldBeConfirmed;
        }

        public String getMethod() {
            return method.getMethod();
        }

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
        UNFOUND("unfound"),
        COMPLETING("completing");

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