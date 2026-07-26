package com.example.performancebackend.service;

import com.example.performancebackend.model.UserProject;
import com.example.performancebackend.model.Developer;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

public interface UserProjectService extends IService<UserProject> {
    /**
     * 根据项目ID获取关联的人员列表
     */
    List<Developer> getUsersByProjectId(Long projectId);

    /**
     * 根据人员ID获取关联的项目ID列表
     */
    List<Long> getProjectIdsByUserId(Long userId);

    /**
     * 保存项目人员关联（先删除旧的，再插入新的）
     */
    void saveProjectUsers(Long projectId, List<Long> userIds);
}
