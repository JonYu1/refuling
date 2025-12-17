package com.refueling.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.refueling.common.constant.CommonConstants;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 车辆实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("vehicles")
public class Vehicle extends BaseEntity {
    
    /**
     * 车牌号
     */
    private String licensePlate;
    
    /**
     * 车型
     */
    private String vehicleModel;
    
    /**
     * 车辆类型
     */
    private String vehicleType;
    
    /**
     * 状态：1-正常，0-停用
     */
    private Integer status;
    
    /**
     * 备注
     */
    private String remarks;
    
    public Vehicle() {
        this.status = CommonConstants.ENABLED;
    }
}