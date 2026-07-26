package com.example.performancebackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.performancebackend.model.Developer;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DeveloperMapper extends BaseMapper<Developer> {
    int insertSelective(Developer record);

    int updateByPrimaryKeySelective(Developer record);
}