package com.example.performancebackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.performancebackend.model.ProjectDocLink;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProjectDocLinkMapper extends BaseMapper<ProjectDocLink> {
    int insertSelective(ProjectDocLink record);

    int updateByPrimaryKeySelective(ProjectDocLink record);
}