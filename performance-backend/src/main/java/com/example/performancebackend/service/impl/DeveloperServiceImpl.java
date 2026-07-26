package com.example.performancebackend.service.impl;

import com.example.performancebackend.model.Developer;
import com.example.performancebackend.mapper.DeveloperMapper;
import com.example.performancebackend.service.DeveloperService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DeveloperServiceImpl extends ServiceImpl<DeveloperMapper, Developer> implements DeveloperService {

    @Override
    public List<Developer> getAllDevelopers() {
        return this.list();
    }

    @Override
    public Developer getDeveloperById(Long id) {
        return this.getById(id);
    }

    @Override
    public boolean addDeveloper(Developer developer) {
        return this.save(developer);
    }

    @Override
    public boolean updateDeveloper(Developer developer) {
        return this.updateById(developer);
    }

    @Override
    public boolean deleteDeveloper(Long id) {
        return this.removeById(id);
    }
}