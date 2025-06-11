package com.oxiane.oxcafe.dto.coder.elements;

public class WorkspaceTransitionDTO {
    private String transition;

    public WorkspaceTransitionDTO() {
    }

    public WorkspaceTransitionDTO(String transition) {
        this.transition = transition;
    }

    public String getTransition() {
        return transition;
    }

    public void setTransition(String transition) {
        this.transition = transition;
    }
}
