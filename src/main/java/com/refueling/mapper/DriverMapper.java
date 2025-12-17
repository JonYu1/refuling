package com.refueling.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.refueling.entity.Driver;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 司机Mapper
 */
@Mapper
public interface DriverMapper extends BaseMapper<Driver> {
    
    @Select("SELECT * FROM drivers WHERE status = 1 ORDER BY create_time DESC")
    List<Driver> selectAllActive();
    
    @Select("SELECT * FROM drivers WHERE driver_name LIKE CONCAT('%', #{name}, '%') AND status = 1")
    List<Driver> selectByName(@Param("name") String name);
    
    @Select("SELECT * FROM drivers WHERE status = 1 ORDER BY create_time DESC")
    IPage<Driver> selectPage(Page<Driver> page);
}