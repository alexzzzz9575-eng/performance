package com.example.performancebackend.controller;

import com.example.performancebackend.model.Project;
import com.example.performancebackend.model.ProjectRepoLink;
import com.example.performancebackend.model.ProjectDocLink;
import com.example.performancebackend.entity.dto.ProjectDTO;
import com.example.performancebackend.entity.dto.LinkDTO;
import com.example.performancebackend.entity.vo.ProjectVO;
import com.example.performancebackend.entity.vo.LinkVO;
import com.example.performancebackend.service.ProjectService;
import com.example.performancebackend.util.DateUtils;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /**
     * 获取所有项目信息
     */
    @GetMapping
    public List<ProjectVO> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();
        return projects.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 根据ID获取项目信息
     */
    @GetMapping("/{id}")
    public ProjectVO getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        return project != null ? convertToVO(project) : null;
    }

    /**
     * 添加项目
     */
    @PostMapping
    public ProjectVO addProject(@RequestBody ProjectDTO projectDTO) {
        Project project = convertToEntity(projectDTO);
        projectService.addProject(project);
        
        // 保存代码链接
        if (projectDTO.getRepoLinks() != null) {
            List<ProjectRepoLink> repoLinks = projectDTO.getRepoLinks().stream()
                    .map(this::convertToRepoLink)
                    .collect(Collectors.toList());
            projectService.saveRepoLinks(project.getId(), repoLinks);
        }
        
        // 保存文档链接
        if (projectDTO.getDocLinks() != null) {
            List<ProjectDocLink> docLinks = projectDTO.getDocLinks().stream()
                    .map(this::convertToDocLink)
                    .collect(Collectors.toList());
            projectService.saveDocLinks(project.getId(), docLinks);
        }
        
        return convertToVO(project);
    }

    /**
     * 更新项目信息
     */
    @PutMapping("/{id}")
    public ProjectVO updateProject(@PathVariable Long id, @RequestBody ProjectDTO projectDTO) {
        Project existingProject = projectService.getProjectById(id);
        if (existingProject == null) {
            return null;
        }
        // 更新属性
        if (projectDTO.getName() != null) existingProject.setName(projectDTO.getName());
        if (projectDTO.getCode() != null) existingProject.setCode(projectDTO.getCode());
        if (projectDTO.getStatus() != null) existingProject.setStatus(projectDTO.getStatus());
        
        projectService.updateProject(existingProject);
        
        // 更新代码链接
        if (projectDTO.getRepoLinks() != null) {
            List<ProjectRepoLink> repoLinks = projectDTO.getRepoLinks().stream()
                    .map(this::convertToRepoLink)
                    .collect(Collectors.toList());
            projectService.saveRepoLinks(id, repoLinks);
        }
        
        // 更新文档链接
        if (projectDTO.getDocLinks() != null) {
            List<ProjectDocLink> docLinks = projectDTO.getDocLinks().stream()
                    .map(this::convertToDocLink)
                    .collect(Collectors.toList());
            projectService.saveDocLinks(id, docLinks);
        }
        
        return convertToVO(existingProject);
    }

    /**
     * 删除项目
     */
    @DeleteMapping("/{id}")
    public boolean deleteProject(@PathVariable Long id) {
        return projectService.deleteProject(id);
    }
    
    private ProjectVO convertToVO(Project project) {
        ProjectVO projectVO = new ProjectVO();
        projectVO.setId(project.getId());
        projectVO.setName(project.getName());
        projectVO.setCode(project.getCode());
        projectVO.setStatus(project.getStatus());
        projectVO.setCreatedAt(DateUtils.dateToString(project.getCreatedAt()));
        projectVO.setUpdatedAt(DateUtils.dateToString(project.getUpdatedAt()));
        
        // 获取代码链接
        List<ProjectRepoLink> repoLinks = projectService.getRepoLinksByProjectId(project.getId());
        if (repoLinks != null && !repoLinks.isEmpty()) {
            projectVO.setRepoLinks(repoLinks.stream()
                    .map(this::convertRepoLinkToVO)
                    .collect(Collectors.toList()));
        } else {
            projectVO.setRepoLinks(new ArrayList<>());
        }
        
        // 获取文档链接
        List<ProjectDocLink> docLinks = projectService.getDocLinksByProjectId(project.getId());
        if (docLinks != null && !docLinks.isEmpty()) {
            projectVO.setDocLinks(docLinks.stream()
                    .map(this::convertDocLinkToVO)
                    .collect(Collectors.toList()));
        } else {
            projectVO.setDocLinks(new ArrayList<>());
        }
        
        return projectVO;
    }
    
    private Project convertToEntity(ProjectDTO projectDTO) {
        Project project = new Project();
        project.setName(projectDTO.getName());
        project.setCode(projectDTO.getCode());
        project.setStatus(projectDTO.getStatus());
        return project;
    }
    
    private ProjectRepoLink convertToRepoLink(LinkDTO linkDTO) {
        ProjectRepoLink repoLink = new ProjectRepoLink();
        repoLink.setType(linkDTO.getType());
        repoLink.setName(linkDTO.getName());
        repoLink.setUrl(linkDTO.getUrl());
        return repoLink;
    }
    
    private ProjectDocLink convertToDocLink(LinkDTO linkDTO) {
        ProjectDocLink docLink = new ProjectDocLink();
        docLink.setType(linkDTO.getType());
        docLink.setName(linkDTO.getName());
        docLink.setUrl(linkDTO.getUrl());
        return docLink;
    }
    
    private LinkVO convertRepoLinkToVO(ProjectRepoLink repoLink) {
        LinkVO linkVO = new LinkVO();
        linkVO.setId(repoLink.getId());
        linkVO.setType(repoLink.getType());
        linkVO.setName(repoLink.getName());
        linkVO.setUrl(repoLink.getUrl());
        return linkVO;
    }
    
    private LinkVO convertDocLinkToVO(ProjectDocLink docLink) {
        LinkVO linkVO = new LinkVO();
        linkVO.setId(docLink.getId());
        linkVO.setType(docLink.getType());
        linkVO.setName(docLink.getName());
        linkVO.setUrl(docLink.getUrl());
        return linkVO;
    }
}