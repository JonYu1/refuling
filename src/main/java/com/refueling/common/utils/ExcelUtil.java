package com.refueling.common.utils;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.refueling.common.exception.BusinessException;
import com.refueling.dto.excel.RefuelingExcelData;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Excel工具类
 */
@Slf4j
public class ExcelUtil {
    
    /**
     * 导出Excel
     */
    public static <T> void export(HttpServletResponse response, String fileName,
                                  String sheetName, Class<RefuelingExcelData> clazz, List<RefuelingExcelData> data) {
        try {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");
            
            EasyExcel.write(response.getOutputStream(), clazz)
                    .sheet(sheetName)
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .doWrite(data);
        } catch (IOException e) {
            log.error("Excel导出失败: {}", e.getMessage(), e);
            throw new BusinessException("Excel导出失败");
        }
    }
    
    /**
     * 导入Excel
     */
    public static <T> List<T> importExcel(MultipartFile file, Class<T> clazz) {
        try {
            return EasyExcel.read(file.getInputStream())
                    .head(clazz)
                    .sheet()
                    .doReadSync();
        } catch (IOException e) {
            log.error("Excel导入失败: {}", e.getMessage(), e);
            throw new BusinessException("Excel导入失败");
        }
    }
    
    /**
     * 读取Excel文件
     */
    public static List<Object> readExcel(MultipartFile file) {
        try {
            return EasyExcel.read(file.getInputStream())
                    .sheet()
                    .doReadSync();
        } catch (IOException e) {
            log.error("Excel读取失败: {}", e.getMessage(), e);
            throw new BusinessException("Excel读取失败");
        }
    }


}