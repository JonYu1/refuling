package com.refueling.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.refueling.common.constant.CommonConstants;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 司机实体类
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("drivers")
public class Driver extends BaseEntity {
    
    /**
     * 司机姓名
     */
    private String driverName;
    
    /**
     * 联系电话
     */
    private String phone;
    
    /**
     * 驾驶证号
     */
    private String licenseNumber;
    
    /**
     * 状态：1-在职，0-离职
     */
    private Integer status;
    
    /**
     * 备注
     */
    private String remarks;
    
    public Driver() {
        this.status = CommonConstants.ENABLED;
    }
}