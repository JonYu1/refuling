package com.refueling.dto.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 统计响应
 */
@Data
@ApiModel(description = "统计响应")
public class StatisticsResponse {
    
    @ApiModelProperty(value = "总加油费用")
    private BigDecimal totalFuelCost;
    
    @ApiModelProperty(value = "总公租费用")
    private BigDecimal totalRentalFee;
    
    @ApiModelProperty(value = "车辆总数")
    private Integer vehicleCount;
    
    @ApiModelProperty(value = "司机总数")
    private Integer driverCount;
    
    @ApiModelProperty(value = "本月加油次数")
    private Integer monthRefuelingCount;
    
    @ApiModelProperty(value = "本月加油量")
    private BigDecimal monthRefuelingAmount;
    
    @ApiModelProperty(value = "车辆加油排行")
    private List<VehicleStatistics> vehicleStatistics;
    
    @ApiModelProperty(value = "司机加油排行")
    private List<DriverStatistics> driverStatistics;
    
    @ApiModelProperty(value = "月度费用趋势")
    private List<MonthlyStatistics> monthlyStatistics;
    
    @Data
    public static class VehicleStatistics {
        @ApiModelProperty(value = "车牌号")
        private String licensePlate;
        
        @ApiModelProperty(value = "加油次数")
        private Integer refuelingCount;
        
        @ApiModelProperty(value = "总加油费用")
        private BigDecimal totalFuelCost;
        
        @ApiModelProperty(value = "总加油量")
        private BigDecimal totalRefuelingAmount;
    }
    
    @Data
    public static class DriverStatistics {
        @ApiModelProperty(value = "司机姓名")
        private String driverName;
        
        @ApiModelProperty(value = "加油次数")
        private Integer refuelingCount;
        
        @ApiModelProperty(value = "总加油费用")
        private BigDecimal totalFuelCost;
        
        @ApiModelProperty(value = "总公租费")
        private BigDecimal totalRentalFee;
    }
    
    @Data
    public static class MonthlyStatistics {
        @ApiModelProperty(value = "月份")
        private String month;
        
        @ApiModelProperty(value = "加油费用")
        private BigDecimal fuelCost;
        
        @ApiModelProperty(value = "公租费用")
        private BigDecimal rentalFee;
        
        @ApiModelProperty(value = "加油次数")
        private Integer refuelingCount;
    }
}