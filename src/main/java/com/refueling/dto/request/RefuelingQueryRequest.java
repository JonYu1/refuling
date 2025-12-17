package com.refueling.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * 加油记录查询请求
 */
@Data
@ApiModel(description = "加油记录查询请求")
public class RefuelingQueryRequest {
    
    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;
    
    @ApiModelProperty(value = "每页大小", example = "10")
    private Integer pageSize = 10;
    
    @ApiModelProperty(value = "开始日期")
    private LocalDate startDate;
    
    @ApiModelProperty(value = "结束日期")
    private LocalDate endDate;
    
    @ApiModelProperty(value = "车牌号")
    private String licensePlate;
    
    @ApiModelProperty(value = "司机ID")
    private Long driverId;
    
    @ApiModelProperty(value = "车辆ID")
    private Long vehicleId;
    
    @ApiModelProperty(value = "是否已签字")
    private Boolean signed;
    
    @ApiModelProperty(value = "签字类型：driver-司机签字，warehouse-仓库签字")
    private String signType;
}