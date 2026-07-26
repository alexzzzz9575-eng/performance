package com.example.performancebackend.service.impl;

import com.example.performancebackend.model.UserProject;
import com.example.performancebackend.model.Developer;
import com.example.performancebackend.mapper.UserProjectMapper;
import com.example.performancebackend.mapper.DeveloperMapper;
import com.example.performancebackend.service.UserProjectService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
public class UserProjectServiceImpl extends ServiceImpl<UserProjectMapper, UserProject> implements UserProjectService {

    @Autowired
    private DeveloperMapper developerMapper;

    @Override
    public List<Developer> getUsersByProjectId(Long projectId) {
        QueryWrapper<UserProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id", projectId);
        List<UserProject> userProjects = this.list(queryWrapper);
        
        if (userProjects == null || userProjects.isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Long> userIds = userProjects.stream()
                .map(UserProject::getUserId)
                .collect(Collectors.toList());
        
        return developerMapper.selectBatchIds(userIds);
    }

    @Override
    public List<Long> getProjectIdsByUserId(Long userId) {
        QueryWrapper<UserProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        List<UserProject> userProjects = this.list(queryWrapper);
        
        if (userProjects == null || userProjects.isEmpty()) {
            return new ArrayList<>();
        }
        
        return userProjects.stream()
                .map(UserProject::getProjectId)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void saveProjectUsers(Long projectId, List<Long> userIds) {
        QueryWrapper<UserProject> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id", projectId);
        this.remove(queryWrapper);
        
        if (userIds != null && !userIds.isEmpty()) {
            for (Long userId : userIds) {
                UserProject userProject = new UserProject();
                userProject.setProjectId(projectId);
                userProject.setUserId(userId);
                this.save(userProject);
            }
        }
    }
}
