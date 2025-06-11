package com.oxiane.oxcafe.dto;

import com.oxiane.oxcafe.model.Environment;

import java.net.URL;

public record TraineeEnvironmentDTO(Environment.Status status, URL traineeEnvironmentURL) {
}
