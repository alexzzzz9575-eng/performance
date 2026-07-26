package com.example.performancebackend.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;

/**
 * 开发人员表
 */
@TableName(value = "developer")
public class Developer {
    /**
     * 人员ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 人员名称
     */
    @TableField(value = "`name`")
    private String name;

    /**
     * Git账号
     */
    @TableField(value = "git_account")
    private String gitAccount;

    /**
     * 开发类型: frontend-前端, backend-后端, fullstack-全栈
     */
    @TableField(value = "dev_type")
    private String devType;

    /**
     * 状态: active-在职, leave-请假, resigned-离职
     */
    @TableField(value = "`status`")
    private String status;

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
     * 获取人员ID
     *
     * @return id - 人员ID
     */
    public Long getId() {
        return id;
    }

    /**
     * 设置人员ID
     *
     * @param id 人员ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 获取人员名称
     *
     * @return name - 人员名称
     */
    public String getName() {
        return name;
    }

    /**
     * 设置人员名称
     *
     * @param name 人员名称
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取Git账号
     *
     * @return git_account - Git账号
     */
    public String getGitAccount() {
        return gitAccount;
    }

    /**
     * 设置Git账号
     *
     * @param gitAccount Git账号
     */
    public void setGitAccount(String gitAccount) {
        this.gitAccount = gitAccount;
    }

    /**
     * 获取开发类型: frontend-前端, backend-后端, fullstack-全栈
     *
     * @return dev_type - 开发类型: frontend-前端, backend-后端, fullstack-全栈
     */
    public String getDevType() {
        return devType;
    }

    /**
     * 设置开发类型: frontend-前端, backend-后端, fullstack-全栈
     *
     * @param devType 开发类型: frontend-前端, backend-后端, fullstack-全栈
     */
    public void setDevType(String devType) {
        this.devType = devType;
    }

    /**
     * 获取状态: active-在职, leave-请假, resigned-离职
     *
     * @return status - 状态: active-在职, leave-请假, resigned-离职
     */
    public String getStatus() {
        return status;
    }

    /**
     * 设置状态: active-在职, leave-请假, resigned-离职
     *
     * @param status 状态: active-在职, leave-请假, resigned-离职
     */
    public void setStatus(String status) {
        this.status = status;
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