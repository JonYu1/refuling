package com.refueling.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.refueling.common.constant.CommonConstants;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用户实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("users")
public class User extends BaseEntity {
    
    /**
     * 用户名
     */
    private String username;
    
    /**
     * 密码
     */
    private String password;
    
    /**
     * 真实姓名
     */
    private String realName;
    
    /**
     * 角色：admin-管理员，driver-司机，warehouse-仓库
     */
    private String role;
    
    /**
     * 联系电话
     */
    private String phone;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 头像
     */
    private String avatar;
    
    /**
     * 状态：1-启用，0-禁用
     */
    private Integer status;
    
    /**
     * 备注
     */
    private String remarks;
    
    public User() {
        this.role = CommonConstants.ROLE_ADMIN;
        this.status = CommonConstants.ENABLED;
    }
}