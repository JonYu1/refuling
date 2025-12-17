package com.refueling.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 加油记录更新请求
 */
@Data
@ApiModel(description = "加油记录更新请求")
public class RefuelingUpdateRequest {
    
    @NotNull(message = "记录ID不能为空")
    @ApiModelProperty(value = "记录ID", required = true)
    private Long id;
    
    @ApiModelProperty(value = "加油日期")
    private LocalDate refuelDate;
    
    @ApiModelProperty(value = "车辆ID")
    private Long vehicleId;
    
    @ApiModelProperty(value = "司机ID")
    private Long driverId;
    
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
}