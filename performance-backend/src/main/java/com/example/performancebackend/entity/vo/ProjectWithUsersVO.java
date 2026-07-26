package com.example.performancebackend.entity.vo;

import java.util.List;

public class ProjectWithUsersVO {
    private Long id;
    private String name;
    private String code;
    private String status;
    private List<UserSimpleVO> users;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<UserSimpleVO> getUsers() {
        return users;
    }

    public void setUsers(List<UserSimpleVO> users) {
        this.users = users;
    }
}
