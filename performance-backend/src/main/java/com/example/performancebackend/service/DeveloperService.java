package com.example.performancebackend.service;

import com.example.performancebackend.model.Developer;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

public interface DeveloperService extends IService<Developer> {
    /**
     * 获取所有人员信息
     */
    List<Developer> getAllDevelopers();

    /**
     * 根据ID获取人员信息
     */
    Developer getDeveloperById(Long id);

    /**
     * 添加人员
     */
    boolean addDeveloper(Developer developer);

    /**
     * 更新人员信息
     */
    boolean updateDeveloper(Developer developer);

    /**
     * 删除人员
     */
    boolean deleteDeveloper(Long id);
}