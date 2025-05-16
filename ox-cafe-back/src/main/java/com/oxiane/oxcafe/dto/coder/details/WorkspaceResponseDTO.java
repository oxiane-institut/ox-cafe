package com.oxiane.oxcafe.dto.coder.details;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class WorkspaceResponseDTO {
    @JsonProperty("workspaces") // aligne avec le JSON réel
    private List<WorkspaceDTO> workspaceDTOS;

    private int count;

    public List<WorkspaceDTO> getWorkspaceDTOS() {
        return workspaceDTOS;
    }

    public void setWorkspaceDTOS(List<WorkspaceDTO> workspaceDTOS) {
        this.workspaceDTOS = workspaceDTOS;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
