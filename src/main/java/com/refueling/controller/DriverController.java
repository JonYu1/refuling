package com.refueling.controller;

import cn.hutool.db.PageResult;
import com.refueling.common.annotation.RequiresPermissions;
import com.refueling.dto.response.DriverResponse;

import com.refueling.common.result.ApiResult;
import com.refueling.entity.Driver;
import com.refueling.service.DriverService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import java.util.List;

/**
 * 司机控制器
 */
@Api(tags = "司机管理")
@RestController
@RequestMapping("/driver")
@RequiredArgsConstructor
@Validated
public class DriverController {
    
    private final DriverService driverService;
    
    @ApiOperation("分页查询司机")
    @GetMapping("/list")
    @RequiresPermissions("driver:view")
    public ApiResult<PageResult<DriverResponse>> getDriverPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {
        PageResult<DriverResponse> result = driverService.getDriverPage(pageNum, pageSize, keyword);
        return ApiResult.success(result);
    }
    
    @ApiOperation("获取所有司机")
    @GetMapping("/all")
    @RequiresPermissions("driver:view")
    public ApiResult<List<DriverResponse>> getAllDrivers() {
        List<DriverResponse> responses = driverService.getAllDrivers();
        return ApiResult.success(responses);
    }
    
    @ApiOperation("获取司机详情")
    @GetMapping("/{id}")
    @RequiresPermissions("driver:view")
    public ApiResult<DriverResponse> getDriverById(@PathVariable Long id) {
        DriverResponse response = driverService.getDriverById(id);
        return ApiResult.success(response);
    }
    
    @ApiOperation("新增司机")
    @PostMapping
    @RequiresPermissions("driver:add")
    public ApiResult<DriverResponse> addDriver(@Valid @RequestBody Driver driver) {
        DriverResponse response = driverService.addDriver(driver);
        return ApiResult.success(response);
    }
    
    @ApiOperation("更新司机")
    @PutMapping
    @RequiresPermissions("driver:edit")
    public ApiResult<DriverResponse> updateDriver(@Valid @RequestBody Driver driver) {
        DriverResponse response = driverService.updateDriver(driver);
        return ApiResult.success(response);
    }
    
    @ApiOperation("删除司机")
    @DeleteMapping("/{id}")
    @RequiresPermissions("driver:delete")
    public ApiResult<Void> deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return ApiResult.success();
    }
    
    @ApiOperation("批量删除司机")
    @DeleteMapping("/batch")
    @RequiresPermissions("driver:delete")
    public ApiResult<Void> batchDelete(@RequestBody List<Long> ids) {
        driverService.batchDelete(ids);
        return ApiResult.success();
    }
    
    @ApiOperation("启用/禁用司机")
    @PutMapping("/status/{id}")
    @RequiresPermissions("driver:edit")
    public ApiResult<Void> toggleStatus(@PathVariable Long id, @RequestParam Integer status) {
        driverService.toggleStatus(id, status);
        return ApiResult.success();
    }
}