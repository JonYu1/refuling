package com.refueling.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 加油记录响应
 */
@Data
@ApiModel(description = "加油记录响应")
public class RefuelingResponse {
    
    @ApiModelProperty(value = "记录ID")
    private Long id;
    
    @ApiModelProperty(value = "加油日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate refuelDate;
    
    @ApiModelProperty(value = "车辆ID")
    private Long vehicleId;
    
    @ApiModelProperty(value = "车牌号")
    private String licensePlate;
    
    @ApiModelProperty(value = "车型")
    private String vehicleModel;
    
    @ApiModelProperty(value = "司机ID")
    private Long driverId;
    
    @ApiModelProperty(value = "司机姓名")
    private String driverName;
    
    @ApiModelProperty(value = "公租费")
    private BigDecimal publicRentalFee;
    
    @ApiModelProperty(value = "加油费")
    private BigDecimal refuelingFee;
    
    @ApiModelProperty(value = "加油量")
    private BigDecimal refuelingAmount;
    
    @ApiModelProperty(value = "计量单位")
    private String refuelingUnit;
    
    @ApiModelProperty(value = "备注")
    private String remarks;
    
    @ApiModelProperty(value = "司机签字")
    private String driverSignature;
    
    @ApiModelProperty(value = "仓库签字")
    private String warehouseSignature;
    
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}