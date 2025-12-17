package com.refueling.service.impl;

import cn.hutool.db.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.refueling.common.constant.CommonConstants;
import com.refueling.common.constant.ResultCode;
import com.refueling.common.exception.BusinessException;
import com.refueling.common.utils.BeanCopyUtil;
import com.refueling.dto.response.DriverResponse;

import com.refueling.entity.Driver;
import com.refueling.mapper.DriverMapper;
import com.refueling.service.DriverService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 司机服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DriverServiceImpl extends BaseServiceImpl<DriverMapper, Driver> implements DriverService {
    
    @Override
    @Transactional(readOnly = true)
    public PageResult<DriverResponse> getDriverPage(Integer pageNum, Integer pageSize, String keyword) {
        Page<Driver> page = new Page<>(pageNum, pageSize);
        
        LambdaQueryWrapper<Driver> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Driver::getStatus, CommonConstants.ENABLED);
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Driver::getDriverName, keyword)
                   .or()
                   .like(Driver::getPhone, keyword)
                   .or()
                   .like(Driver::getLicenseNumber, keyword);
        }
        
        wrapper.orderByDesc(Driver::getCreateTime);
        
        Page<Driver> driverPage = page(page, wrapper);
        
        List<DriverResponse> driverResponses = driverPage.getRecords().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
        
        return new PageResult<>();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<DriverResponse> getAllDrivers() {
        LambdaQueryWrapper<Driver> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Driver::getStatus, CommonConstants.ENABLED)
               .orderByDesc(Driver::getCreateTime);
        
        return list(wrapper).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public DriverResponse getDriverById(Long id) {
        Driver driver = getByIdWithCheck(id);
        return convertToResponse(driver);
    }
    
    @Override
    @Transactional
    public DriverResponse addDriver(Driver driver) {
        // 检查司机是否已存在（根据姓名和电话）
        LambdaQueryWrapper<Driver> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Driver::getDriverName, driver.getDriverName())
               .eq(Driver::getPhone, driver.getPhone());
        
        if (count(wrapper) > 0) {
            throw new BusinessException(ResultCode.DRIVER_EXIST);
        }
        
        // 设置默认状态
        driver.setStatus(CommonConstants.ENABLED);
        
        // 保存司机
        save(driver);
        
        log.info("新增司机: {}", driver.getDriverName());
        
        return convertToResponse(driver);
    }
    
    @Override
    @Transactional
    public DriverResponse updateDriver(Driver driver) {
        // 检查司机是否存在
        Driver existingDriver = getByIdWithCheck(driver.getId());
        
        // 更新司机信息
        BeanCopyUtil.copyProperties(driver, existingDriver);
        updateById(existingDriver);
        
        log.info("更新司机信息: {}", existingDriver.getDriverName());
        
        return convertToResponse(existingDriver);
    }
    
    @Override
    @Transactional
    public void deleteDriver(Long id) {
        // 检查司机是否存在
        Driver driver = getByIdWithCheck(id);
        
        // 逻辑删除（修改状态为禁用）
        driver.setStatus(CommonConstants.DISABLED);
        updateById(driver);
        
        log.info("删除司机: {}", driver.getDriverName());
    }
    
    @Override
    @Transactional
    public void batchDelete(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new BusinessException(ResultCode.BAD_REQUEST);
        }
        
        LambdaQueryWrapper<Driver> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(Driver::getId, ids);
        
        List<Driver> drivers = list(wrapper);
        drivers.forEach(driver -> driver.setStatus(CommonConstants.DISABLED));
        
        updateBatchById(drivers);
        
        log.info("批量删除司机，数量: {}", drivers.size());
    }
    
    @Override
    @Transactional
    public void toggleStatus(Long id, Integer status) {
        Driver driver = getByIdWithCheck(id);
        driver.setStatus(status);
        updateById(driver);
        
        log.info("修改司机状态: {} -> {}", driver.getDriverName(), status);
    }
    
    /**
     * 转换为响应对象
     */
    private DriverResponse convertToResponse(Driver driver) {
        return BeanCopyUtil.copy(driver, DriverResponse.class);
    }
}