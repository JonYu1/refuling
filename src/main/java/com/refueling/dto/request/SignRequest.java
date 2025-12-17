package com.refueling.dto.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;



/**
 * 签字请求
 */
@Data
@ApiModel(description = "签字请求")
public class SignRequest {
    
    @NotNull(message = "记录ID不能为空")
    @ApiModelProperty(value = "加油记录ID", required = true)
    private Long id;
    
    @NotBlank(message = "签字类型不能为空")
    @ApiModelProperty(value = "签字类型：driver-司机签字，warehouse-仓库签字", required = true)
    private String type;
    
    @NotBlank(message = "签字图片不能为空")
    @ApiModelProperty(value = "签字图片（Base64编码）", required = true)
    private String signature;
}