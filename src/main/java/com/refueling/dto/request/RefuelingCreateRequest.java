package com.refueling.dto.request;

import com.refueling.common.constant.CommonConstants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 加油记录创建请求
 */
@Data
@ApiModel(description = "加油记录创建请求")
public class RefuelingCreateRequest {
    
    @NotNull(message = "加油日期不能为空")
    @ApiModelProperty(value = "加油日期", required = true)
    private LocalDate refuelDate;
    
    @NotNull(message = "车辆ID不能为空")
    @ApiModelProperty(value = "车辆ID", required = true)
    private Long vehicleId;
    
    @NotNull(message = "司机ID不能为空")
    @ApiModelProperty(value = "司机ID", required = true)
    private Long driverId;
    
    @NotNull(message = "公租费不能为空")
    @DecimalMin(value = "0.0", message = "公租费不能为负数")
    @ApiModelProperty(value = "公租费", required = true)
    private BigDecimal publicRentalFee;
    
    @NotNull(message = "加油费不能为空")
    @DecimalMin(value = "0.0", message = "加油费不能为负数")
    @ApiModelProperty(value = "加油费", required = true)
    private BigDecimal refuelingFee;
    
    @NotNull(message = "加油量不能为空")
    @DecimalMin(value = "0.0", message = "加油量不能为负数")
    @ApiModelProperty(value = "加油量", required = true)
    private BigDecimal refuelingAmount;
    
    @ApiModelProperty(value = "计量单位")
    private String refuelingUnit = CommonConstants.UNIT_LITER;
    
    @ApiModelProperty(value = "备注")
    private String remarks;
}