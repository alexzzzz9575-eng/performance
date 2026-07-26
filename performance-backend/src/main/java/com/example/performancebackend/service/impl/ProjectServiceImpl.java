package com.example.performancebackend.service.impl;

import com.example.performancebackend.model.Project;
import com.example.performancebackend.model.ProjectRepoLink;
import com.example.performancebackend.model.ProjectDocLink;
import com.example.performancebackend.mapper.ProjectMapper;
import com.example.performancebackend.mapper.ProjectRepoLinkMapper;
import com.example.performancebackend.mapper.ProjectDocLinkMapper;
import com.example.performancebackend.service.ProjectService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ProjectServiceImpl extends ServiceImpl<ProjectMapper, Project> implements ProjectService {

    @Autowired
    private ProjectRepoLinkMapper repoLinkMapper;

    @Autowired
    private ProjectDocLinkMapper docLinkMapper;

    @Override
    public List<Project> getAllProjects() {
        return this.list();
    }

    @Override
    public Project getProjectById(Long id) {
        return this.getById(id);
    }

    @Override
    public boolean addProject(Project project) {
        return this.save(project);
    }

    @Override
    public boolean updateProject(Project project) {
        return this.updateById(project);
    }

    @Override
    public boolean deleteProject(Long id) {
        return this.removeById(id);
    }

    @Override
    public List<ProjectRepoLink> getRepoLinksByProjectId(Long projectId) {
        QueryWrapper<ProjectRepoLink> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id", projectId);
        return repoLinkMapper.selectList(queryWrapper);
    }

    @Override
    public List<ProjectDocLink> getDocLinksByProjectId(Long projectId) {
        QueryWrapper<ProjectDocLink> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id", projectId);
        return docLinkMapper.selectList(queryWrapper);
    }

    @Override
    @Transactional
    public void saveRepoLinks(Long projectId, List<ProjectRepoLink> repoLinks) {
        QueryWrapper<ProjectRepoLink> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id", projectId);
        repoLinkMapper.delete(queryWrapper);
        
        if (repoLinks != null && !repoLinks.isEmpty()) {
            for (ProjectRepoLink link : repoLinks) {
                link.setProjectId(projectId);
                repoLinkMapper.insert(link);
            }
        }
    }

    @Override
    @Transactional
    public void saveDocLinks(Long projectId, List<ProjectDocLink> docLinks) {
        QueryWrapper<ProjectDocLink> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id", projectId);
        docLinkMapper.delete(queryWrapper);
        
        if (docLinks != null && !docLinks.isEmpty()) {
            for (ProjectDocLink link : docLinks) {
                link.setProjectId(projectId);
                docLinkMapper.insert(link);
            }
        }
    }
}