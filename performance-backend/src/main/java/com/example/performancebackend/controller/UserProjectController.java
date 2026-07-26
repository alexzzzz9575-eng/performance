package com.example.performancebackend.controller;

import com.example.performancebackend.model.Project;
import com.example.performancebackend.model.Developer;
import com.example.performancebackend.entity.dto.ProjectUsersDTO;
import com.example.performancebackend.entity.vo.ProjectWithUsersVO;
import com.example.performancebackend.entity.vo.UserSimpleVO;
import com.example.performancebackend.service.ProjectService;
import com.example.performancebackend.service.UserProjectService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/project-users")
public class UserProjectController {

    private final ProjectService projectService;
    private final UserProjectService userProjectService;

    public UserProjectController(ProjectService projectService, UserProjectService userProjectService) {
        this.projectService = projectService;
        this.userProjectService = userProjectService;
    }

    /**
     * 获取所有项目及其关联的人员
     */
    @GetMapping
    public List<ProjectWithUsersVO> getAllProjectsWithUsers() {
        List<Project> projects = projectService.getAllProjects();
        return projects.stream()
                .map(this::convertToProjectWithUsersVO)
                .collect(Collectors.toList());
    }

    /**
     * 根据项目ID获取关联的人员
     */
    @GetMapping("/{projectId}/users")
    public List<UserSimpleVO> getUsersByProjectId(@PathVariable Long projectId) {
        List<Developer> users = userProjectService.getUsersByProjectId(projectId);
        return users.stream()
                .map(this::convertToUserSimpleVO)
                .collect(Collectors.toList());
    }

    /**
     * 保存项目人员关联
     */
    @PostMapping
    public boolean saveProjectUsers(@RequestBody ProjectUsersDTO dto) {
        userProjectService.saveProjectUsers(dto.getProjectId(), dto.getUserIds());
        return true;
    }

    private ProjectWithUsersVO convertToProjectWithUsersVO(Project project) {
        ProjectWithUsersVO vo = new ProjectWithUsersVO();
        vo.setId(project.getId());
        vo.setName(project.getName());
        vo.setCode(project.getCode());
        vo.setStatus(project.getStatus());
        
        List<Developer> users = userProjectService.getUsersByProjectId(project.getId());
        if (users != null && !users.isEmpty()) {
            vo.setUsers(users.stream()
                    .map(this::convertToUserSimpleVO)
                    .collect(Collectors.toList()));
        } else {
            vo.setUsers(new ArrayList<>());
        }
        
        return vo;
    }

    private UserSimpleVO convertToUserSimpleVO(Developer developer) {
        UserSimpleVO vo = new UserSimpleVO();
        vo.setId(developer.getId());
        vo.setName(developer.getName());
        return vo;
    }
}
