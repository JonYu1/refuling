package com.refueling.controller;

import cn.hutool.db.PageResult;
import com.refueling.common.annotation.RequiresPermissions;
import com.refueling.dto.request.RefuelingCreateRequest;
import com.refueling.dto.request.RefuelingQueryRequest;
import com.refueling.dto.request.RefuelingUpdateRequest;
import com.refueling.dto.request.SignRequest;

import com.refueling.dto.response.RefuelingResponse;
import com.refueling.dto.response.StatisticsResponse;
import com.refueling.common.result.ApiResult;
import com.refueling.service.RefuelingService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;

/**
 * 加油记录控制器
 */
@Api(tags = "加油记录管理")
@RestController
@RequestMapping("/refueling")
@RequiredArgsConstructor
@Validated
public class RefuelingController {
    
    private final RefuelingService refuelingService;
    
    @ApiOperation("分页查询加油记录")
    @GetMapping("/list")
    @RequiresPermissions("refueling:view")
    public ApiResult<PageResult<RefuelingResponse>> getRefuelingPage(@Valid RefuelingQueryRequest request) {
        PageResult<RefuelingResponse> result = refuelingService.getRefuelingPage(request);
        return ApiResult.success(result);
    }
    
    @ApiOperation("获取加油记录详情")
    @GetMapping("/{id}")
    @RequiresPermissions("refueling:view")
    public ApiResult<RefuelingResponse> getRefuelingById(@PathVariable Long id) {
        RefuelingResponse response = refuelingService.getRefuelingById(id);
        return ApiResult.success(response);
    }
    
    @ApiOperation("新增加油记录")
    @PostMapping
    @RequiresPermissions("refueling:add")
    public ApiResult<RefuelingResponse> addRefueling(@Valid @RequestBody RefuelingCreateRequest request) {
        RefuelingResponse response = refuelingService.addRefueling(request);
        return ApiResult.success(response);
    }
    
    @ApiOperation("更新加油记录")
    @PutMapping
    @RequiresPermissions("refueling:edit")
    public ApiResult<RefuelingResponse> updateRefueling(@Valid @RequestBody RefuelingUpdateRequest request) {
        RefuelingResponse response = refuelingService.updateRefueling(request);
        return ApiResult.success(response);
    }
    
    @ApiOperation("删除加油记录")
    @DeleteMapping("/{id}")
    @RequiresPermissions("refueling:delete")
    public ApiResult<Void> deleteRefueling(@PathVariable Long id) {
        refuelingService.deleteRefueling(id);
        return ApiResult.success();
    }
    
    @ApiOperation("批量删除加油记录")
    @DeleteMapping("/batch")
    @RequiresPermissions("refueling:delete")
    public ApiResult<Void> batchDelete(@RequestBody List<Long> ids) {
        refuelingService.batchDelete(ids);
        return ApiResult.success();
    }
    
    @ApiOperation("签字")
    @PostMapping("/sign")
    public ApiResult<Void> signRefueling(@Valid @RequestBody SignRequest request) {
        refuelingService.signRefueling(request);
        return ApiResult.success();
    }
    
    @ApiOperation("导入Excel数据")
    @PostMapping("/import")
    @RequiresPermissions("refueling:import")
    public ApiResult<Void> importExcel(@RequestParam("file") MultipartFile file) {
        refuelingService.importExcel(file);
        return ApiResult.success();
    }
    
    @ApiOperation("导出Excel数据")
    @GetMapping("/export")
    @RequiresPermissions("refueling:export")
    public void exportExcel(@Valid RefuelingQueryRequest request, HttpServletResponse response) {
        refuelingService.exportExcel(request, response);
    }
    
    @ApiOperation("获取统计信息")
    @GetMapping("/statistics")
    @RequiresPermissions("refueling:view")
    public ApiResult<StatisticsResponse> getStatistics(
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        StatisticsResponse response = refuelingService.getStatistics(startDate, endDate);
        return ApiResult.success(response);
    }
    
    @ApiOperation("获取最近记录")
    @GetMapping("/recent")
    @RequiresPermissions("refueling:view")
    public ApiResult<List<RefuelingResponse>> getRecentRecords(
            @RequestParam(defaultValue = "10") int limit) {
        List<RefuelingResponse> responses = refuelingService.getRecentRecords(limit);
        return ApiResult.success(responses);
    }
}