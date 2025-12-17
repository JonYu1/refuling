package com.refueling.service;

import cn.hutool.db.PageResult;
import com.refueling.dto.request.RefuelingCreateRequest;
import com.refueling.dto.request.RefuelingQueryRequest;
import com.refueling.dto.request.RefuelingUpdateRequest;
import com.refueling.dto.request.SignRequest;

import com.refueling.dto.response.RefuelingResponse;
import com.refueling.dto.response.StatisticsResponse;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.util.List;

/**
 * 加油记录服务接口
 */
public interface RefuelingService {
    
    /**
     * 分页查询加油记录
     */
    PageResult<RefuelingResponse> getRefuelingPage(RefuelingQueryRequest queryRequest);
    
    /**
     * 根据ID获取加油记录
     */
    RefuelingResponse getRefuelingById(Long id);
    
    /**
     * 新增加油记录
     */
    RefuelingResponse addRefueling(RefuelingCreateRequest request);
    
    /**
     * 更新加油记录
     */
    RefuelingResponse updateRefueling(RefuelingUpdateRequest request);
    
    /**
     * 删除加油记录
     */
    void deleteRefueling(Long id);
    
    /**
     * 批量删除加油记录
     */
    void batchDelete(List<Long> ids);
    
    /**
     * 签字
     */
    void signRefueling(SignRequest request);
    
    /**
     * 导入Excel数据
     */
    void importExcel(MultipartFile file);
    
    /**
     * 导出Excel数据
     */
    void exportExcel(RefuelingQueryRequest queryRequest, HttpServletResponse response);
    
    /**
     * 获取统计信息
     */
    StatisticsResponse getStatistics(LocalDate startDate, LocalDate endDate);
    
    /**
     * 获取最近记录
     */
    List<RefuelingResponse> getRecentRecords(int limit);
}