package com.refueling.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 车辆响应
 */
@Data
@ApiModel(description = "车辆响应")
public class VehicleResponse {
    
    @ApiModelProperty(value = "车辆ID")
    private Long id;
    
    @ApiModelProperty(value = "车牌号")
    private String licensePlate;
    
    @ApiModelProperty(value = "车型")
    private String vehicleModel;
    
    @ApiModelProperty(value = "车辆类型")
    private String vehicleType;
    
    @ApiModelProperty(value = "状态")
    private Integer status;
    
    @ApiModelProperty(value = "备注")
    private String remarks;
    
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    @ApiModelProperty(value = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}