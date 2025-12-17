package com.refueling.service;

import com.refueling.dto.request.LoginRequest;
import com.refueling.dto.response.LoginResponse;
import com.refueling.dto.response.UserResponse;
import com.refueling.entity.User;

/**
 * 用户服务接口
 */
public interface UserService {
    
    /**
     * 用户登录
     */
    LoginResponse login(LoginRequest request);
    
    /**
     * 用户登出
     */
    void logout();
    
    /**
     * 获取当前用户信息
     */
    UserResponse getCurrentUserInfo();
    
    /**
     * 根据用户名获取用户
     */
    User getByUsername(String username);
    
    /**
     * 更新用户信息
     */
    UserResponse updateUser(User user);
    
    /**
     * 修改密码
     */
    void changePassword(Long userId, String oldPassword, String newPassword);
}