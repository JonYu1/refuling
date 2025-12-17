package com.refueling.service;

import cn.hutool.db.PageResult;
import com.refueling.dto.response.DriverResponse;

import com.refueling.entity.Driver;

import java.util.List;

/**
 * 司机服务接口
 */
public interface DriverService {
    
    /**
     * 分页查询司机
     */
    PageResult<DriverResponse> getDriverPage(Integer pageNum, Integer pageSize, String keyword);
    
    /**
     * 获取所有司机
     */
    List<DriverResponse> getAllDrivers();
    
    /**
     * 根据ID获取司机
     */
    DriverResponse getDriverById(Long id);
    
    /**
     * 新增司机
     */
    DriverResponse addDriver(Driver driver);
    
    /**
     * 更新司机
     */
    DriverResponse updateDriver(Driver driver);
    
    /**
     * 删除司机
     */
    void deleteDriver(Long id);
    
    /**
     * 批量删除司机
     */
    void batchDelete(List<Long> ids);
    
    /**
     * 启用/禁用司机
     */
    void toggleStatus(Long id, Integer status);
}