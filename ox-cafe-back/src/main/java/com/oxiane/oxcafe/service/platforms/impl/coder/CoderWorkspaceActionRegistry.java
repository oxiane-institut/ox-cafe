package com.oxiane.oxcafe.service.platforms.impl.coder;

import com.oxiane.oxcafe.model.Environment;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

public final class CoderWorkspaceActionRegistry {

    private static final Map<Environment.Status, EnumSet<Environment.ActionTypes>> ACTIONS_BY_STATUS = new EnumMap<>(Environment.Status.class);

    static {
        ACTIONS_BY_STATUS.put(Environment.Status.PENDING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.STARTING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.RUNNING, EnumSet.of(Environment.ActionTypes.STOP, Environment.ActionTypes.DELETE));
        ACTIONS_BY_STATUS.put(Environment.Status.STOPPING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.STOPPED, EnumSet.of(Environment.ActionTypes.START, Environment.ActionTypes.DELETE));
        ACTIONS_BY_STATUS.put(Environment.Status.FAILED, EnumSet.of(Environment.ActionTypes.DELETE));
        ACTIONS_BY_STATUS.put(Environment.Status.CANCELING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.CANCELED, EnumSet.of(Environment.ActionTypes.DELETE));
        ACTIONS_BY_STATUS.put(Environment.Status.DELETING, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.DELETED, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.UNKNOWN, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.UNFOUND, EnumSet.noneOf(Environment.ActionTypes.class));
        ACTIONS_BY_STATUS.put(Environment.Status.COMPLETING, EnumSet.noneOf(Environment.ActionTypes.class));
    }

    private CoderWorkspaceActionRegistry() {
    }

    public static EnumSet<Environment.ActionTypes> getAvailableActionTypesByStatus(Environment.Status status) {
        return ACTIONS_BY_STATUS.getOrDefault(status, EnumSet.noneOf(Environment.ActionTypes.class));
    }

    public static boolean isActionAllowed(Environment.Status status, Environment.ActionTypes action) {
        return getAvailableActionTypesByStatus(status).contains(action);
    }
}
