package com.refueling.service.impl;

import cn.hutool.db.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.refueling.common.constant.CommonConstants;
import com.refueling.common.constant.ResultCode;
import com.refueling.common.exception.BusinessException;
import com.refueling.common.utils.BeanCopyUtil;

import com.refueling.dto.response.VehicleResponse;
import com.refueling.entity.Vehicle;
import com.refueling.mapper.VehicleMapper;
import com.refueling.service.VehicleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 车辆服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleServiceImpl extends BaseServiceImpl<VehicleMapper, Vehicle> implements VehicleService {
    
    @Override
    @Transactional(readOnly = true)
    public PageResult<VehicleResponse> getVehiclePage(Integer pageNum, Integer pageSize, String keyword) {
        Page<Vehicle> page = new Page<>(pageNum, pageSize);
        
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Vehicle::getStatus, CommonConstants.ENABLED);
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Vehicle::getLicensePlate, keyword)
                   .or()
                   .like(Vehicle::getVehicleModel, keyword)
                   .or()
                   .like(Vehicle::getVehicleType, keyword);
        }
        
        wrapper.orderByDesc(Vehicle::getCreateTime);
        
        Page<Vehicle> vehiclePage = page(page, wrapper);
        
        List<VehicleResponse> vehicleResponses = vehiclePage.getRecords().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
        
        return new PageResult<>();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<VehicleResponse> getAllVehicles() {
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Vehicle::getStatus, CommonConstants.ENABLED)
               .orderByDesc(Vehicle::getCreateTime);
        
        return list(wrapper).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getVehicleById(Long id) {
        Vehicle vehicle = getByIdWithCheck(id);
        return convertToResponse(vehicle);
    }
    
    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getVehicleByLicensePlate(String licensePlate) {
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Vehicle::getLicensePlate, licensePlate)
               .eq(Vehicle::getStatus, CommonConstants.ENABLED);
        
        Vehicle vehicle = getOne(wrapper);
        if (vehicle == null) {
            return null;
        }
        
        return convertToResponse(vehicle);
    }
    
    @Override
    @Transactional
    public VehicleResponse addVehicle(Vehicle vehicle) {
        // 检查车牌号是否已存在
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Vehicle::getLicensePlate, vehicle.getLicensePlate());
        
        if (count(wrapper) > 0) {
            throw new BusinessException(ResultCode.VEHICLE_EXIST);
        }
        
        // 设置默认状态
        vehicle.setStatus(CommonConstants.ENABLED);
        
        // 保存车辆
        save(vehicle);
        
        log.info("新增车辆: {}", vehicle.getLicensePlate());
        
        return convertToResponse(vehicle);
    }
    
    @Override
    @Transactional
    public VehicleResponse updateVehicle(Vehicle vehicle) {
        // 检查车辆是否存在
        Vehicle existingVehicle = getByIdWithCheck(vehicle.getId());
        
        // 检查车牌号是否冲突（如果修改了车牌号）
        if (!existingVehicle.getLicensePlate().equals(vehicle.getLicensePlate())) {
            LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Vehicle::getLicensePlate, vehicle.getLicensePlate())
                   .ne(Vehicle::getId, vehicle.getId());
            
            if (count(wrapper) > 0) {
                throw new BusinessException(ResultCode.VEHICLE_EXIST);
            }
        }
        
        // 更新车辆信息
        BeanCopyUtil.copyProperties(vehicle, existingVehicle);
        updateById(existingVehicle);
        
        log.info("更新车辆信息: {}", existingVehicle.getLicensePlate());
        
        return convertToResponse(existingVehicle);
    }
    
    @Override
    @Transactional
    public void deleteVehicle(Long id) {
        // 检查车辆是否存在
        Vehicle vehicle = getByIdWithCheck(id);
        
        // 逻辑删除（修改状态为停用）
        vehicle.setStatus(CommonConstants.DISABLED);
        updateById(vehicle);
        
        log.info("删除车辆: {}", vehicle.getLicensePlate());
    }
    
    @Override
    @Transactional
    public void batchDelete(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new BusinessException(ResultCode.BAD_REQUEST);
        }
        
        LambdaQueryWrapper<Vehicle> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(Vehicle::getId, ids);
        
        List<Vehicle> vehicles = list(wrapper);
        vehicles.forEach(vehicle -> vehicle.setStatus(CommonConstants.DISABLED));
        
        updateBatchById(vehicles);
        
        log.info("批量删除车辆，数量: {}", vehicles.size());
    }
    
    @Override
    @Transactional
    public void toggleStatus(Long id, Integer status) {
        Vehicle vehicle = getByIdWithCheck(id);
        vehicle.setStatus(status);
        updateById(vehicle);
        
        log.info("修改车辆状态: {} -> {}", vehicle.getLicensePlate(), status);
    }
    
    /**
     * 转换为响应对象
     */
    private VehicleResponse convertToResponse(Vehicle vehicle) {
        return BeanCopyUtil.copy(vehicle, VehicleResponse.class);
    }
}