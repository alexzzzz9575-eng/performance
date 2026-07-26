package com.example.performancebackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.performancebackend.model.UserProject;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserProjectMapper extends BaseMapper<UserProject> {
    int insertSelective(UserProject record);

    int updateByPrimaryKeySelective(UserProject record);
}