package com.oxiane.oxcafe.dto;

import com.oxiane.oxcafe.model.Environment;

import java.net.URI;

public record ActionDTO(Environment.ActionTypes action, URI uri) {
}
