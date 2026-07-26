package com.example.performancebackend.entity.dto;

import java.util.List;

public class ProjectDTO {
    private String name;
    private String code;
    private String status;
    private List<LinkDTO> repoLinks;
    private List<LinkDTO> docLinks;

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

    public List<LinkDTO> getRepoLinks() {
        return repoLinks;
    }

    public void setRepoLinks(List<LinkDTO> repoLinks) {
        this.repoLinks = repoLinks;
    }

    public List<LinkDTO> getDocLinks() {
        return docLinks;
    }

    public void setDocLinks(List<LinkDTO> docLinks) {
        this.docLinks = docLinks;
    }
}