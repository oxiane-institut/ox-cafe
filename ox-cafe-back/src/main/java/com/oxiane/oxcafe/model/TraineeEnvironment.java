package com.oxiane.oxcafe.model;

import java.net.URL;

public record TraineeEnvironment(String name, Environment.Status status, String ownerName, URL traineeEnvironmentURL) {

}
