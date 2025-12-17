package com.refueling.controller;

import cn.hutool.db.PageResult;
import com.refueling.common.annotation.RequiresPermissions;

import com.refueling.dto.response.VehicleResponse;
import com.refueling.common.result.ApiResult;
import com.refueling.entity.Vehicle;
import com.refueling.service.VehicleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


import java.util.List;

/**
 * 车辆控制器
 */
@Api(tags = "车辆管理")
@RestController
@RequestMapping("/vehicle")
@RequiredArgsConstructor
@Validated
public class VehicleController {
    
    private final VehicleService vehicleService;
    
    @ApiOperation("分页查询车辆")
    @GetMapping("/list")
    @RequiresPermissions("vehicle:view")
    public ApiResult<PageResult<VehicleResponse>> getVehiclePage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {
        PageResult<VehicleResponse> result = vehicleService.getVehiclePage(pageNum, pageSize, keyword);
        return ApiResult.success(result);
    }
    
    @ApiOperation("获取所有车辆")
    @GetMapping("/all")
    @RequiresPermissions("vehicle:view")
    public ApiResult<List<VehicleResponse>> getAllVehicles() {
        List<VehicleResponse> responses = vehicleService.getAllVehicles();
        return ApiResult.success(responses);
    }
    
    @ApiOperation("获取车辆详情")
    @GetMapping("/{id}")
    @RequiresPermissions("vehicle:view")
    public ApiResult<VehicleResponse> getVehicleById(@PathVariable Long id) {
        VehicleResponse response = vehicleService.getVehicleById(id);
        return ApiResult.success(response);
    }
    
    @ApiOperation("根据车牌号获取车辆")
    @GetMapping("/license/{licensePlate}")
    @RequiresPermissions("vehicle:view")
    public ApiResult<VehicleResponse> getVehicleByLicensePlate(@PathVariable String licensePlate) {
        VehicleResponse response = vehicleService.getVehicleByLicensePlate(licensePlate);
        return ApiResult.success(response);
    }
    
    @ApiOperation("新增车辆")
    @PostMapping
    @RequiresPermissions("vehicle:add")
    public ApiResult<VehicleResponse> addVehicle(@Valid @RequestBody Vehicle vehicle) {
        VehicleResponse response = vehicleService.addVehicle(vehicle);
        return ApiResult.success(response);
    }
    
    @ApiOperation("更新车辆")
    @PutMapping
    @RequiresPermissions("vehicle:edit")
    public ApiResult<VehicleResponse> updateVehicle(@Valid @RequestBody Vehicle vehicle) {
        VehicleResponse response = vehicleService.updateVehicle(vehicle);
        return ApiResult.success(response);
    }
    
    @ApiOperation("删除车辆")
    @DeleteMapping("/{id}")
    @RequiresPermissions("vehicle:delete")
    public ApiResult<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ApiResult.success();
    }
    
    @ApiOperation("批量删除车辆")
    @DeleteMapping("/batch")
    @RequiresPermissions("vehicle:delete")
    public ApiResult<Void> batchDelete(@RequestBody List<Long> ids) {
        vehicleService.batchDelete(ids);
        return ApiResult.success();
    }
    
    @ApiOperation("启用/禁用车辆")
    @PutMapping("/status/{id}")
    @RequiresPermissions("vehicle:edit")
    public ApiResult<Void> toggleStatus(@PathVariable Long id, @RequestParam Integer status) {
        vehicleService.toggleStatus(id, status);
        return ApiResult.success();
    }
}