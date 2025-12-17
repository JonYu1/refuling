package com.refueling.controller;

import com.refueling.common.annotation.AnonymousAccess;
import com.refueling.dto.request.LoginRequest;
import com.refueling.dto.response.LoginResponse;
import com.refueling.dto.response.UserResponse;
import com.refueling.common.result.ApiResult;
import com.refueling.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 */
@Api(tags = "认证管理")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final UserService userService;
    
    @ApiOperation("用户登录")
    @PostMapping("/login")
    @AnonymousAccess
    public ApiResult<LoginResponse> login(@Validated @RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return ApiResult.success(response);
    }
    
    @ApiOperation("用户登出")
    @PostMapping("/logout")
    public ApiResult<Void> logout() {
        userService.logout();
        return ApiResult.success();
    }
    
    @ApiOperation("获取当前用户信息")
    @GetMapping("/userinfo")
    public ApiResult<UserResponse> getUserInfo() {
        UserResponse response = userService.getCurrentUserInfo();
        return ApiResult.success(response);
    }
}