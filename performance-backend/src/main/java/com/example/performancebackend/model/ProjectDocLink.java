package com.example.performancebackend.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;

/**
 * 项目文档链接表
 */
@TableName(value = "project_doc_link")
public class ProjectDocLink {
    /**
     * 链接ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 项目ID
     */
    @TableField(value = "project_id")
    private Long projectId;

    /**
     * 类型: requirement-需求文档, design-设计文档, api-接口文档, other-其他文档
     */
    @TableField(value = "`type`")
    private String type;

    /**
     * 链接名称/描述
     */
    @TableField(value = "`name`")
    private String name;

    /**
     * 文档URL
     */
    @TableField(value = "url")
    private String url;

    /**
     * 创建时间
     */
    @TableField(value = "created_at")
    private Date createdAt;

    /**
     * 更新时间
     */
    @TableField(value = "updated_at")
    private Date updatedAt;

    /**
     * 获取链接ID
     *
     * @return id - 链接ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置链接ID
     *
     * @param id 链接ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取项目ID
     *
     * @return project_id - 项目ID
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * 设置项目ID
     *
     * @param projectId 项目ID
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * 获取类型: requirement-需求文档, design-设计文档, api-接口文档, other-其他文档
     *
     * @return type - 类型: requirement-需求文档, design-设计文档, api-接口文档, other-其他文档
     */
    public String getType() {
        return type;
    }

    /**
     * 设置类型: requirement-需求文档, design-设计文档, api-接口文档, other-其他文档
     *
     * @param type 类型: requirement-需求文档, design-设计文档, api-接口文档, other-其他文档
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * 获取链接名称/描述
     *
     * @return name - 链接名称/描述
     */
    public String getName() {
        return name;
    }

    /**
     * 设置链接名称/描述
     *
     * @param name 链接名称/描述
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取文档URL
     *
     * @return url - 文档URL
     */
    public String getUrl() {
        return url;
    }

    /**
     * 设置文档URL
     *
     * @param url 文档URL
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * 获取创建时间
     *
     * @return created_at - 创建时间
     */
    public Date getCreatedAt() {
        return createdAt;
    }

    /**
     * 设置创建时间
     *
     * @param createdAt 创建时间
     */
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * 获取更新时间
     *
     * @return updated_at - 更新时间
     */
    public Date getUpdatedAt() {
        return updatedAt;
    }

    /**
     * 设置更新时间
     *
     * @param updatedAt 更新时间
     */
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }
}