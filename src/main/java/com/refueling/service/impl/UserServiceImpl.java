package com.refueling.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.refueling.common.constant.ResultCode;
import com.refueling.common.exception.BusinessException;
import com.refueling.common.utils.BeanCopyUtil;
import com.refueling.common.utils.JwtUtil;
import com.refueling.common.utils.SecurityUtil;
import com.refueling.dto.request.LoginRequest;
import com.refueling.dto.response.LoginResponse;
import com.refueling.dto.response.UserResponse;
import com.refueling.entity.User;
import com.refueling.mapper.UserMapper;
import com.refueling.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends BaseServiceImpl<UserMapper, User> implements UserService {
    
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        // 验证用户是否存在
        User user = getByUsername(request.getUsername());
        if (user == null) {
            throw new BusinessException(String.valueOf(ResultCode.USER_NOT_EXIST));
        }

        // 验证用户状态
        if (user.getStatus() == null || user.getStatus() != 1) {
            throw new BusinessException(ResultCode.USER_DISABLED);
        }

        // 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        }
        
        // 生成Token
        String token = jwtUtil.generateToken(
                user.getId(),
                user.getUsername(),
                user.getRole()
        );
        
        // 构建用户响应
        UserResponse userResponse = BeanCopyUtil.copy(user, UserResponse.class);
        
        log.info("用户 {} 登录成功", user.getUsername());
        
        return new LoginResponse(token, userResponse);
    }
    
    @Override
    public void logout() {
        // JWT是无状态的，这里只需要客户端清除Token即可
        log.info("用户 {} 登出", SecurityUtil.getCurrentUsername());
    }
    
    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUserInfo() {
        String username = SecurityUtil.getCurrentUsername();
        User user = getByUsername(username);
        
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        }
        
        return BeanCopyUtil.copy(user, UserResponse.class);
    }
    
    @Override
    @Transactional(readOnly = true)
    public User getByUsername(String username) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public UserResponse updateUser(User user) {
        // 检查用户是否存在
        User existingUser = getByIdWithCheck(user.getId());
        
        // 更新用户信息
        BeanCopyUtil.copyProperties(user, existingUser);
        updateById(existingUser);
        
        log.info("用户 {} 信息更新成功", existingUser.getUsername());
        
        return BeanCopyUtil.copy(existingUser, UserResponse.class);
    }
    
    @Override
    @Transactional
    public void changePassword(Long userId, String oldPassword, String newPassword) {
        User user = getByIdWithCheck(userId);

        // 验证旧密码
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        }
        
        // 更新密码
        user.setPassword(passwordEncoder.encode(newPassword));
        updateById(user);
        
        log.info("用户 {} 修改密码成功", user.getUsername());
    }
}