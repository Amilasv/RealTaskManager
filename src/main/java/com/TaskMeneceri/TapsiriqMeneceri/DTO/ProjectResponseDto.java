package com.TaskMeneceri.TapsiriqMeneceri.DTO;

import java.time.LocalDateTime;

public class ProjectResponseDto {

    private Long projectId;
    private LocalDateTime createdAt;

    private String projectName;
    public String getProjectName() {
        return projectName;
    }

    public Long getProjectId() {
        return projectId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
}
