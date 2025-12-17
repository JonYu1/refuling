package com.refueling.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * Excel数据模型
 */
@Data
public class RefuelingExcelData {
    
    @ExcelProperty("日期")
    private String refuelDate;
    
    @ExcelProperty("车牌号")
    private String licensePlate;
    
    @ExcelProperty("司机")
    private String driverName;
    
    @ExcelProperty("公租费")
    private String publicRentalFee;
    
    @ExcelProperty("加油费")
    private String refuelingFee;
    
    @ExcelProperty("加油量")
    private String refuelingAmount;
    
    @ExcelProperty("计量单位")
    private String refuelingUnit;
    
    @ExcelProperty("备注")
    private String remarks;
}