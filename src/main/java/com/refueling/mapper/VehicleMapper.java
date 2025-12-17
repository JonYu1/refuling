package com.refueling.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.refueling.entity.Vehicle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 车辆Mapper
 */
@Mapper
public interface VehicleMapper extends BaseMapper<Vehicle> {
    
    @Select("SELECT * FROM vehicles WHERE license_plate = #{licensePlate} AND status = 1")
    Vehicle selectByLicensePlate(@Param("licensePlate") String licensePlate);
    
    @Select("SELECT * FROM vehicles WHERE status = 1 ORDER BY create_time DESC")
    List<Vehicle> selectAllActive();
    
    @Select("SELECT * FROM vehicles WHERE license_plate LIKE CONCAT('%', #{licensePlate}, '%') AND status = 1")
    List<Vehicle> selectByLicensePlateLike(@Param("licensePlate") String licensePlate);
    
    @Select("SELECT * FROM vehicles WHERE status = 1 ORDER BY create_time DESC")
    IPage<Vehicle> selectPage(Page<Vehicle> page);
}