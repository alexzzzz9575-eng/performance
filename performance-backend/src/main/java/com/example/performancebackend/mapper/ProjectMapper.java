package com.example.performancebackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.performancebackend.model.Project;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProjectMapper extends BaseMapper<Project> {
    int insertSelective(Project record);

    int updateByPrimaryKeySelective(Project record);
}