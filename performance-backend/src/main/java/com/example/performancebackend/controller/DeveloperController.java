package com.example.performancebackend.controller;

import com.example.performancebackend.model.Developer;
import com.example.performancebackend.entity.dto.DeveloperDTO;
import com.example.performancebackend.entity.vo.DeveloperVO;
import com.example.performancebackend.service.DeveloperService;
import com.example.performancebackend.util.DateUtils;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/developers")
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    /**
     * 获取所有人员信息
     */
    @GetMapping
    public List<DeveloperVO> getAllDevelopers() {
        List<Developer> developers = developerService.getAllDevelopers();
        return developers.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    /**
     * 根据ID获取人员信息
     */
    @GetMapping("/{id}")
    public DeveloperVO getDeveloperById(@PathVariable Long id) {
        Developer developer = developerService.getDeveloperById(id);
        return developer != null ? convertToVO(developer) : null;
    }

    /**
     * 添加人员
     */
    @PostMapping
    public DeveloperVO addDeveloper(@RequestBody DeveloperDTO developerDTO) {
        Developer developer = convertToEntity(developerDTO);
        developerService.addDeveloper(developer);
        return convertToVO(developer);
    }

    /**
     * 更新人员信息
     */
    @PutMapping("/{id}")
    public DeveloperVO updateDeveloper(@PathVariable Long id, @RequestBody DeveloperDTO developerDTO) {
        Developer existingDeveloper = developerService.getDeveloperById(id);
        if (existingDeveloper == null) {
            return null;
        }
        // 更新属性
        if (developerDTO.getName() != null) existingDeveloper.setName(developerDTO.getName());
        if (developerDTO.getGitAccount() != null) existingDeveloper.setGitAccount(developerDTO.getGitAccount());
        if (developerDTO.getDevType() != null) existingDeveloper.setDevType(developerDTO.getDevType());
        if (developerDTO.getStatus() != null) existingDeveloper.setStatus(developerDTO.getStatus());
        
        developerService.updateDeveloper(existingDeveloper);
        return convertToVO(existingDeveloper);
    }

    /**
     * 删除人员
     */
    @DeleteMapping("/{id}")
    public boolean deleteDeveloper(@PathVariable Long id) {
        return developerService.deleteDeveloper(id);
    }
    
    private DeveloperVO convertToVO(Developer developer) {
        DeveloperVO developerVO = new DeveloperVO();
        developerVO.setId(developer.getId());
        developerVO.setName(developer.getName());
        developerVO.setGitAccount(developer.getGitAccount());
        developerVO.setDevType(developer.getDevType());
        developerVO.setStatus(developer.getStatus());
        developerVO.setCreatedAt(DateUtils.dateToString(developer.getCreatedAt()));
        developerVO.setUpdatedAt(DateUtils.dateToString(developer.getUpdatedAt()));
        return developerVO;
    }
    
    private Developer convertToEntity(DeveloperDTO developerDTO) {
        Developer developer = new Developer();
        developer.setName(developerDTO.getName());
        developer.setGitAccount(developerDTO.getGitAccount());
        developer.setDevType(developerDTO.getDevType());
        developer.setStatus(developerDTO.getStatus());
        return developer;
    }
}