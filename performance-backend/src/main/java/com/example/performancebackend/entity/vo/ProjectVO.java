package com.example.performancebackend.entity.vo;

import java.util.List;

public class ProjectVO {
    private Long id;
    private String name;
    private String code;
    private String status;
    private String createdAt;
    private String updatedAt;
    private List<LinkVO> repoLinks;
    private List<LinkVO> docLinks;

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

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<LinkVO> getRepoLinks() {
        return repoLinks;
    }

    public void setRepoLinks(List<LinkVO> repoLinks) {
        this.repoLinks = repoLinks;
    }

    public List<LinkVO> getDocLinks() {
        return docLinks;
    }

    public void setDocLinks(List<LinkVO> docLinks) {
        this.docLinks = docLinks;
    }
}