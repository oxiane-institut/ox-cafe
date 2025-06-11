package com.oxiane.oxcafe.model;

import java.net.URL;

public record TraineeEnvironment(Environment.Status status, String ownerName, URL url) {

}
