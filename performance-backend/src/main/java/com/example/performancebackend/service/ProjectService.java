package com.example.performancebackend.service;

import com.example.performancebackend.model.Project;
import com.example.performancebackend.model.ProjectRepoLink;
import com.example.performancebackend.model.ProjectDocLink;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

public interface ProjectService extends IService<Project> {
    /**
     * 获取所有项目信息
     */
    List<Project> getAllProjects();

    /**
     * 根据ID获取项目信息
     */
    Project getProjectById(Long id);

    /**
     * 添加项目
     */
    boolean addProject(Project project);

    /**
     * 更新项目信息
     */
    boolean updateProject(Project project);

    /**
     * 删除项目
     */
    boolean deleteProject(Long id);

    /**
     * 根据项目ID获取代码链接
     */
    List<ProjectRepoLink> getRepoLinksByProjectId(Long projectId);

    /**
     * 根据项目ID获取文档链接
     */
    List<ProjectDocLink> getDocLinksByProjectId(Long projectId);

    /**
     * 保存项目代码链接（先删除旧的，再插入新的）
     */
    void saveRepoLinks(Long projectId, List<ProjectRepoLink> repoLinks);

    /**
     * 保存项目文档链接（先删除旧的，再插入新的）
     */
    void saveDocLinks(Long projectId, List<ProjectDocLink> docLinks);
}