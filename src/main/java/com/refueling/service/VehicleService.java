package com.refueling.service;

import cn.hutool.db.PageResult;

import com.refueling.dto.response.VehicleResponse;
import com.refueling.entity.Vehicle;

import java.util.List;

/**
 * 车辆服务接口
 */
public interface VehicleService {
    
    /**
     * 分页查询车辆
     */
    PageResult<VehicleResponse> getVehiclePage(Integer pageNum, Integer pageSize, String keyword);
    
    /**
     * 获取所有车辆
     */
    List<VehicleResponse> getAllVehicles();
    
    /**
     * 根据ID获取车辆
     */
    VehicleResponse getVehicleById(Long id);
    
    /**
     * 根据车牌号获取车辆
     */
    VehicleResponse getVehicleByLicensePlate(String licensePlate);
    
    /**
     * 新增车辆
     */
    VehicleResponse addVehicle(Vehicle vehicle);
    
    /**
     * 更新车辆
     */
    VehicleResponse updateVehicle(Vehicle vehicle);
    
    /**
     * 删除车辆
     */
    void deleteVehicle(Long id);
    
    /**
     * 批量删除车辆
     */
    void batchDelete(List<Long> ids);
    
    /**
     * 启用/禁用车辆
     */
    void toggleStatus(Long id, Integer status);
}