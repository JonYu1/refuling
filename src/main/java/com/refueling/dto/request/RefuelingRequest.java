package com.refueling.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class RefuelingRequest {
    private Long id;
    @NotNull(message = "加油日期不能为空")
    private LocalDate refuelDate;

    @NotNull(message = "车辆不能为空")
    private Long vehicleId;

    @NotNull(message = "司机不能为空")
    private Long driverId;

    @NotNull(message = "公租费不能为空")
    @DecimalMin(value = "0.0", message = "公租费不能为负数")
    private BigDecimal publicRentalFee;

    @NotNull(message = "加油费不能为空")
    @DecimalMin(value = "0.0", message = "加油费不能为负数")
    private BigDecimal refuelingFee;

    @NotNull(message = "加油量不能为空")
    @DecimalMin(value = "0.0", message = "加油量不能为负数")
    private BigDecimal refuelingAmount;

    private String refuelingUnit = "L";
    private String remarks;
}
