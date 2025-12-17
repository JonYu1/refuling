package com.refueling.service.impl;

import cn.hutool.db.PageResult;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.refueling.common.constant.CommonConstants;
import com.refueling.common.constant.ResultCode;
import com.refueling.common.exception.BusinessException;
import com.refueling.common.utils.BeanCopyUtil;
import com.refueling.common.utils.ExcelUtil;
import com.refueling.common.utils.SecurityUtil;
import com.refueling.dto.excel.RefuelingExcelData;
import com.refueling.dto.request.RefuelingCreateRequest;
import com.refueling.dto.request.RefuelingQueryRequest;
import com.refueling.dto.request.RefuelingUpdateRequest;
import com.refueling.dto.request.SignRequest;

import com.refueling.dto.response.RefuelingResponse;
import com.refueling.dto.response.StatisticsResponse;
import com.refueling.entity.Driver;
import com.refueling.entity.RefuelingRecord;
import com.refueling.entity.Vehicle;
import com.refueling.mapper.DriverMapper;
import com.refueling.mapper.RefuelingMapper;
import com.refueling.mapper.VehicleMapper;
import com.refueling.service.RefuelingService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 加油记录服务实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RefuelingServiceImpl extends BaseServiceImpl<RefuelingMapper, RefuelingRecord>
        implements RefuelingService {
    
    private final DriverMapper driverMapper;
    private final VehicleMapper vehicleMapper;
    
    @Override
    @Transactional(readOnly = true)
    public PageResult<RefuelingResponse> getRefuelingPage(RefuelingQueryRequest queryRequest) {
        Page<RefuelingRecord> page = new Page<>(queryRequest.getPageNum(), queryRequest.getPageSize());
        
        Page<RefuelingRecord> result = (Page<RefuelingRecord>) baseMapper.selectPageWithInfo(
                page,
                queryRequest.getStartDate(),
                queryRequest.getEndDate(),
                queryRequest.getLicensePlate(),
                queryRequest.getDriverId(),
                queryRequest.getVehicleId()
        );
        
        List<RefuelingResponse> responses = result.getRecords().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
        
        return new PageResult<>();
    }
    
    @Override
    @Transactional(readOnly = true)
    public RefuelingResponse getRefuelingById(Long id) {
        RefuelingRecord record = getByIdWithCheck(id);
        
        // 填充关联信息
        fillAssociationInfo(record);
        
        return convertToResponse(record);
    }
    
    @Override
    @Transactional
    public RefuelingResponse addRefueling(RefuelingCreateRequest request) {
        // 检查车辆是否存在
        Vehicle vehicle = vehicleMapper.selectById(request.getVehicleId());
        if (vehicle == null || vehicle.getStatus() == CommonConstants.DISABLED) {
            throw new BusinessException(ResultCode.DATA_NOT_EXIST);
        }
        
        // 检查司机是否存在
        Driver driver = driverMapper.selectById(request.getDriverId());
        if (driver == null || driver.getStatus() == CommonConstants.DISABLED) {
            throw new BusinessException(ResultCode.DATA_NOT_EXIST);
        }
        
        // 创建加油记录
        RefuelingRecord record = BeanCopyUtil.copy(request, RefuelingRecord.class);
        save(record);
        
        log.info("新增加油记录: 车牌号={}, 司机={}, 加油费={}",
                vehicle.getLicensePlate(),
                driver.getDriverName(),
                request.getRefuelingFee());
        
        return getRefuelingById(record.getId());
    }
    
    @Override
    @Transactional
    public RefuelingResponse updateRefueling(RefuelingUpdateRequest request) {
        // 检查记录是否存在
        RefuelingRecord existingRecord = getByIdWithCheck(request.getId());
        
        // 检查车辆（如果修改了车辆）
        if (request.getVehicleId() != null && !request.getVehicleId().equals(existingRecord.getVehicleId())) {
            Vehicle vehicle = vehicleMapper.selectById(request.getVehicleId());
            if (vehicle == null || vehicle.getStatus() == CommonConstants.DISABLED) {
                throw new BusinessException(ResultCode.DATA_NOT_EXIST);
            }
        }
        
        // 检查司机（如果修改了司机）
        if (request.getDriverId() != null && !request.getDriverId().equals(existingRecord.getDriverId())) {
            Driver driver = driverMapper.selectById(request.getDriverId());
            if (driver == null || driver.getStatus() == CommonConstants.DISABLED) {
                throw new BusinessException(ResultCode.DATA_NOT_EXIST);
            }
        }
        
        // 更新记录
        BeanCopyUtil.copyProperties(request, existingRecord);
        updateById(existingRecord);
        
        log.info("更新加油记录: ID={}", existingRecord.getId());
        
        return getRefuelingById(existingRecord.getId());
    }
    
    @Override
    @Transactional
    public void deleteRefueling(Long id) {
        // 检查记录是否存在
        RefuelingRecord record = getByIdWithCheck(id);
        
        // 删除记录
        removeById(id);
        
        log.info("删除加油记录: ID={}", id);
    }
    
    @Override
    @Transactional
    public void batchDelete(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new BusinessException(ResultCode.BAD_REQUEST);
        }
        
        removeByIds(ids);
        
        log.info("批量删除加油记录，数量: {}", ids.size());
    }
    
    @Override
    @Transactional
    public void signRefueling(SignRequest request) {
        // 检查记录是否存在
        RefuelingRecord record = getByIdWithCheck(request.getId());
        
        // 检查权限
        String currentUserRole = SecurityUtil.getCurrentUsername();
        if (CommonConstants.SIGN_TYPE_DRIVER.equals(request.getType()) && !SecurityUtil.isDriver()) {
            throw new BusinessException(ResultCode.FORBIDDEN
            );
        }
        if (CommonConstants.SIGN_TYPE_WAREHOUSE.equals(request.getType()) && !SecurityUtil.isWarehouse()) {
            throw new BusinessException(ResultCode.FORBIDDEN);
        }
        
        // 保存签字
        if (CommonConstants.SIGN_TYPE_DRIVER.equals(request.getType())) {
            record.setDriverSignature(request.getSignature());
        } else if (CommonConstants.SIGN_TYPE_WAREHOUSE.equals(request.getType())) {
            record.setWarehouseSignature(request.getSignature());
        } else {
            throw new BusinessException(ResultCode.BAD_REQUEST);
        }
        
        updateById(record);
        
        log.info("加油记录签字: ID={}, 类型={}", record.getId(), request.getType());
    }
    
    @Override
    @Transactional
    public void importExcel(MultipartFile file) {
        if (file.isEmpty()) {
            throw new BusinessException(ResultCode.BAD_REQUEST);
        }
        
        List<RefuelingExcelData> excelDataList;
        try {
            excelDataList = EasyExcel.read(file.getInputStream())
                    .head(RefuelingExcelData.class)
                    .sheet()
                    .doReadSync();
        } catch (IOException e) {
            throw new BusinessException(ResultCode.FILE_UPLOAD_FAILED);
        }
        
        if (excelDataList.isEmpty()) {
            throw new BusinessException(ResultCode.BAD_REQUEST);
        }
        
        int successCount = 0;
        int failCount = 0;
        List<String> errorMessages = new ArrayList<>();
        
        for (int i = 0; i < excelDataList.size(); i++) {
            RefuelingExcelData excelData = excelDataList.get(i);
            int rowNum = i + 2; // Excel行号（从1开始，表头占一行）
            
            try {
                // 解析日期
                LocalDate refuelDate;
                try {
                    refuelDate = LocalDate.parse(excelData.getRefuelDate(), 
                            DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                } catch (Exception e) {
                    throw new BusinessException("第" + rowNum + "行: 日期格式错误");
                }
                
                // 检查车辆
                Vehicle vehicle = vehicleMapper.selectByLicensePlate(excelData.getLicensePlate());
                if (vehicle == null) {
                    // 如果车辆不存在，创建新车辆
                    vehicle = new Vehicle();
                    vehicle.setLicensePlate(excelData.getLicensePlate());
                    vehicleMapper.insert(vehicle);
                }
                
                // 检查司机
                Driver driver;
                if (StringUtils.hasText(excelData.getDriverName())) {
                    driver = driverMapper.selectOne(
                            new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Driver>()
                                    .eq("driver_name", excelData.getDriverName())
                    );
                    
                    if (driver == null) {
                        // 如果司机不存在，创建新司机
                        driver = new Driver();
                        driver.setDriverName(excelData.getDriverName());
                        driverMapper.insert(driver);
                    }
                } else {
                    throw new BusinessException("第" + rowNum + "行: 司机姓名不能为空");
                }
                
                // 创建加油记录
                RefuelingRecord record = new RefuelingRecord();
                record.setRefuelDate(refuelDate);
                record.setVehicleId(vehicle.getId());
                record.setDriverId(driver.getId());
                
                try {
                    record.setPublicRentalFee(new BigDecimal(excelData.getPublicRentalFee()));
                } catch (Exception e) {
                    throw new BusinessException("第" + rowNum + "行: 公租费格式错误");
                }
                
                try {
                    record.setRefuelingFee(new BigDecimal(excelData.getRefuelingFee()));
                } catch (Exception e) {
                    throw new BusinessException("第" + rowNum + "行: 加油费格式错误");
                }
                
                try {
                    record.setRefuelingAmount(new BigDecimal(excelData.getRefuelingAmount()));
                } catch (Exception e) {
                    throw new BusinessException("第" + rowNum + "行: 加油量格式错误");
                }
                
                record.setRefuelingUnit(excelData.getRefuelingUnit());
                record.setRemarks(excelData.getRemarks());
                
                save(record);
                successCount++;
                
            } catch (BusinessException e) {
                failCount++;
                errorMessages.add(e.getMessage());
                log.error("导入第{}行失败: {}", rowNum, e.getMessage());
            } catch (Exception e) {
                failCount++;
                errorMessages.add("第" + rowNum + "行: 未知错误");
                log.error("导入第{}行失败: {}", rowNum, e.getMessage());
            }
        }
        
        log.info("Excel导入完成: 成功{}条，失败{}条", successCount, failCount);
        
        if (failCount > 0) {
            throw new BusinessException("导入完成，成功" + successCount + "条，失败" + failCount + "条。错误信息: " + 
                    String.join("; ", errorMessages));
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public void exportExcel(RefuelingQueryRequest queryRequest, HttpServletResponse response) {
        // 查询数据
        List<RefuelingRecord> records = getExportData(queryRequest);
        
        // 转换为Excel数据
        List<RefuelingExcelData> excelDataList = records.stream()
                .map(this::convertToExcelData)
                .collect(Collectors.toList());
        
        // 导出Excel
        String fileName = "加油记录_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".xlsx";
        ExcelUtil.export(response, fileName, "加油记录", RefuelingExcelData.class, excelDataList);
    }
    
    @Override
    @Transactional(readOnly = true)
    public StatisticsResponse getStatistics(LocalDate startDate, LocalDate endDate) {
        StatisticsResponse statistics = new StatisticsResponse();
        
        // 总加油费用
        BigDecimal totalFuelCost = baseMapper.selectTotalFuelCost(startDate, endDate);
        statistics.setTotalFuelCost(totalFuelCost != null ? totalFuelCost : BigDecimal.ZERO);
        
        // 总公租费用
        BigDecimal totalRentalFee = baseMapper.selectTotalRentalFee(startDate, endDate);
        statistics.setTotalRentalFee(totalRentalFee != null ? totalRentalFee : BigDecimal.ZERO);
        
        // 车辆统计
        statistics.setVehicleStatistics(baseMapper.selectVehicleStatistics(startDate, endDate));
        
        // 司机统计
        statistics.setDriverStatistics(baseMapper.selectDriverStatistics(startDate, endDate));
        
        // 月度统计
        statistics.setMonthlyStatistics(baseMapper.selectMonthlyStatistics(null, null));
        
        // 车辆总数
        Long vehicleCount = vehicleMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Vehicle>()
                        .eq("status", CommonConstants.ENABLED)
        );
        statistics.setVehicleCount(vehicleCount != null ? vehicleCount.intValue() : 0);
        
        // 司机总数
        Long driverCount = driverMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<Driver>()
                        .eq("status", CommonConstants.ENABLED)
        );
        statistics.setDriverCount(driverCount != null ? driverCount.intValue() : 0);
        
        // 本月加油次数
        LocalDate monthStart = LocalDate.now().withDayOfMonth(1);
        Long monthRefuelingCount = baseMapper.selectCount(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<RefuelingRecord>()
                        .ge("refuel_date", monthStart)
        );
        statistics.setMonthRefuelingCount(monthRefuelingCount != null ? monthRefuelingCount.intValue() : 0);
        
        // 本月加油量
        List<RefuelingRecord> monthRecords = baseMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<RefuelingRecord>()
                        .ge("refuel_date", monthStart)
        );
        BigDecimal monthRefuelingAmount = monthRecords.stream()
                .map(RefuelingRecord::getRefuelingAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        statistics.setMonthRefuelingAmount(monthRefuelingAmount);
        
        return statistics;
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<RefuelingResponse> getRecentRecords(int limit) {
        List<RefuelingRecord> records = baseMapper.selectRecentRecords(limit);
        return records.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * 获取导出数据
     */
    private List<RefuelingRecord> getExportData(RefuelingQueryRequest queryRequest) {
        Page<RefuelingRecord> page = new Page<>(1, Integer.MAX_VALUE);
        
        Page<RefuelingRecord> result = (Page<RefuelingRecord>) baseMapper.selectPageWithInfo(
                page,
                queryRequest.getStartDate(),
                queryRequest.getEndDate(),
                queryRequest.getLicensePlate(),
                queryRequest.getDriverId(),
                queryRequest.getVehicleId()
        );
        
        return result.getRecords();
    }
    
    /**
     * 填充关联信息
     */
    private void fillAssociationInfo(RefuelingRecord record) {
        if (record.getVehicleId() != null) {
            Vehicle vehicle = vehicleMapper.selectById(record.getVehicleId());
            if (vehicle != null) {
                record.setLicensePlate(vehicle.getLicensePlate());
                record.setVehicleModel(vehicle.getVehicleModel());
            }
        }
        
        if (record.getDriverId() != null) {
            Driver driver = driverMapper.selectById(record.getDriverId());
            if (driver != null) {
                record.setDriverName(driver.getDriverName());
            }
        }
    }
    
    /**
     * 转换为响应对象
     */
    private RefuelingResponse convertToResponse(RefuelingRecord record) {
        RefuelingResponse response = BeanCopyUtil.copy(record, RefuelingResponse.class);
        
        // 填充关联信息
        fillAssociationInfo(record);
        
        if (record.getLicensePlate() != null) {
            response.setLicensePlate(record.getLicensePlate());
        }
        
        if (record.getDriverName() != null) {
            response.setDriverName(record.getDriverName());
        }
        
        if (record.getVehicleModel() != null) {
            response.setVehicleModel(record.getVehicleModel());
        }
        
        return response;
    }
    
    /**
     * 转换为Excel数据对象
     */
    private RefuelingExcelData convertToExcelData(RefuelingRecord record) {
        RefuelingExcelData excelData = new RefuelingExcelData();
        
        // 填充关联信息
        fillAssociationInfo(record);
        
        excelData.setRefuelDate(record.getRefuelDate().toString());
        excelData.setLicensePlate(record.getLicensePlate());
        excelData.setDriverName(record.getDriverName());
        excelData.setPublicRentalFee(record.getPublicRentalFee().toString());
        excelData.setRefuelingFee(record.getRefuelingFee().toString());
        excelData.setRefuelingAmount(record.getRefuelingAmount().toString());
        excelData.setRefuelingUnit(record.getRefuelingUnit());
        excelData.setRemarks(record.getRemarks());
        
        return excelData;
    }
}