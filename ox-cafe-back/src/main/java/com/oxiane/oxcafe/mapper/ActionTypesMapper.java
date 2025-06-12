package com.oxiane.oxcafe.mapper;

import com.oxiane.oxcafe.model.Action;
import com.oxiane.oxcafe.model.Environment;

import java.net.URI;
import java.util.EnumSet;
import java.util.List;

public class ActionTypesMapper {

    private static final String BASE_PATH = "/api/environments";

    public static List<Action> mapToActions(EnumSet<Environment.ActionTypes> actionTypes, long environmentId) {
        return actionTypes.stream()
                .map(type -> new Action(type, URI.create(BASE_PATH + "/" + environmentId + "/" + type.getValue())))
                .toList();
    }
}
