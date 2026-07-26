package com.example.performancebackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.performancebackend.model.ProjectRepoLink;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProjectRepoLinkMapper extends BaseMapper<ProjectRepoLink> {
    int insertSelective(ProjectRepoLink record);

    int updateByPrimaryKeySelective(ProjectRepoLink record);
}