package com.refueling.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 加油记录实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("refueling_records")
public class RefuelingRecord extends BaseEntity {
    
    /**
     * 加油日期
     */
    private LocalDate refuelDate;
    
    /**
     * 车辆ID
     */
    private Long vehicleId;
    
    /**
     * 司机ID
     */
    private Long driverId;
    
    /**
     * 公租费
     */
    private BigDecimal publicRentalFee;
    
    /**
     * 加油费
     */
    private BigDecimal refuelingFee;
    
    /**
     * 加油量
     */
    private BigDecimal refuelingAmount;
    
    /**
     * 计量单位：L-升，kg-公斤
     */
    private String refuelingUnit;
    
    /**
     * 备注
     */
    private String remarks;
    
    /**
     * 司机签字（Base64图片）
     */
    private String driverSignature;
    
    /**
     * 仓库签字（Base64图片）
     */
    private String warehouseSignature;
    
    // 关联字段
    @TableField(exist = false)
    private String licensePlate;
    
    @TableField(exist = false)
    private String driverName;
    
    @TableField(exist = false)
    private String vehicleModel;
    
    public RefuelingRecord() {
        this.refuelingUnit = "L";
    }
}