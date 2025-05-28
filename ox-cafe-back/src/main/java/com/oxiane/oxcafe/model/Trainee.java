package com.oxiane.oxcafe.model;

import com.oxiane.oxcafe.utils.EmailUtils;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Transient;

@Embeddable
public class Trainee implements User {

    @Column(name = "email", nullable = false)
    private String email;
    @Column(name = "password", nullable = false)
    private String password;
    @Transient
    private TraineeEnvironment traineeEnvironment;

    public Trainee() {
    }

    public Trainee(String email, String password) {
        this.email = email;
        this.password = password;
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

    public TraineeEnvironment getTraineeEnvironment() {
        return traineeEnvironment;
    }

    public void setTraineeEnvironment(TraineeEnvironment traineeEnvironment) {
        this.traineeEnvironment = traineeEnvironment;
    }
}
