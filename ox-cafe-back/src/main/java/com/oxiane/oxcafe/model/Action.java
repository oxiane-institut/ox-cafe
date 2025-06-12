package com.oxiane.oxcafe.model;

import java.net.URI;

public record Action(Environment.ActionTypes action, URI uri) {
}
