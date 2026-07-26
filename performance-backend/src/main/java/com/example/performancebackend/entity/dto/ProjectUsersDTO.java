package com.example.performancebackend.entity.dto;

import java.util.List;

public class ProjectUsersDTO {
    private Long projectId;
    private List<Long> userIds;

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public List<Long> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<Long> userIds) {
        this.userIds = userIds;
    }
}
