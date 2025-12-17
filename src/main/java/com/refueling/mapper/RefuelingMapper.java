package com.refueling.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.refueling.dto.response.StatisticsResponse;
import com.refueling.entity.RefuelingRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 加油记录Mapper
 */
@Mapper
public interface RefuelingMapper extends BaseMapper<RefuelingRecord> {
    
    /**
     * 分页查询加油记录（带关联信息）
     */
    @Select("<script>" +
            "SELECT r.*, v.license_plate, d.driver_name " +
            "FROM refueling_records r " +
            "LEFT JOIN vehicles v ON r.vehicle_id = v.id " +
            "LEFT JOIN drivers d ON r.driver_id = d.id " +
            "WHERE 1=1 " +
            "<if test='startDate != null'> AND r.refuel_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null'> AND r.refuel_date &lt;= #{endDate} </if>" +
            "<if test='licensePlate != null and licensePlate != \"\"'> " +
            "   AND v.license_plate LIKE CONCAT('%', #{licensePlate}, '%') " +
            "</if>" +
            "<if test='driverId != null'> AND r.driver_id = #{driverId} </if>" +
            "<if test='vehicleId != null'> AND r.vehicle_id = #{vehicleId} </if>" +
            "ORDER BY r.refuel_date DESC, r.create_time DESC" +
            "</script>")
    IPage<RefuelingRecord> selectPageWithInfo(Page<RefuelingRecord> page,
                                              @Param("startDate") LocalDate startDate,
                                              @Param("endDate") LocalDate endDate,
                                              @Param("licensePlate") String licensePlate,
                                              @Param("driverId") Long driverId,
                                              @Param("vehicleId") Long vehicleId);
    
    /**
     * 获取总加油费用
     */
    @Select("<script>" +
            "SELECT COALESCE(SUM(refueling_fee), 0) " +
            "FROM refueling_records " +
            "WHERE 1=1 " +
            "<if test='startDate != null'> AND refuel_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null'> AND refuel_date &lt;= #{endDate} </if>" +
            "</script>")
    BigDecimal selectTotalFuelCost(@Param("startDate") LocalDate startDate,
                                   @Param("endDate") LocalDate endDate);
    
    /**
     * 获取总公租费
     */
    @Select("<script>" +
            "SELECT COALESCE(SUM(public_rental_fee), 0) " +
            "FROM refueling_records " +
            "WHERE 1=1 " +
            "<if test='startDate != null'> AND refuel_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null'> AND refuel_date &lt;= #{endDate} </if>" +
            "</script>")
    BigDecimal selectTotalRentalFee(@Param("startDate") LocalDate startDate,
                                    @Param("endDate") LocalDate endDate);
    
    /**
     * 统计车辆加油情况
     */
    @Select("<script>" +
            "SELECT v.license_plate, " +
            "       COUNT(r.id) as refueling_count, " +
            "       COALESCE(SUM(r.refueling_fee), 0) as total_fuel_cost, " +
            "       COALESCE(SUM(r.refueling_amount), 0) as total_refueling_amount " +
            "FROM vehicles v " +
            "LEFT JOIN refueling_records r ON v.id = r.vehicle_id " +
            "WHERE v.status = 1 " +
            "<if test='startDate != null'> AND r.refuel_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null'> AND r.refuel_date &lt;= #{endDate} </if>" +
            "GROUP BY v.id " +
            "ORDER BY total_fuel_cost DESC " +
            "LIMIT 10" +
            "</script>")
    List<StatisticsResponse.VehicleStatistics> selectVehicleStatistics(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);
    
    /**
     * 统计司机加油情况
     */
    @Select("<script>" +
            "SELECT d.driver_name, " +
            "       COUNT(r.id) as refueling_count, " +
            "       COALESCE(SUM(r.refueling_fee), 0) as total_fuel_cost, " +
            "       COALESCE(SUM(r.public_rental_fee), 0) as total_rental_fee " +
            "FROM drivers d " +
            "LEFT JOIN refueling_records r ON d.id = r.driver_id " +
            "WHERE d.status = 1 " +
            "<if test='startDate != null'> AND r.refuel_date &gt;= #{startDate} </if>" +
            "<if test='endDate != null'> AND r.refuel_date &lt;= #{endDate} </if>" +
            "GROUP BY d.id " +
            "ORDER BY total_fuel_cost DESC " +
            "LIMIT 10" +
            "</script>")
    List<StatisticsResponse.DriverStatistics> selectDriverStatistics(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);
    
    /**
     * 月度统计
     */
    @Select("<script>" +
            "SELECT DATE_FORMAT(refuel_date, '%Y-%m') as month, " +
            "       COALESCE(SUM(refueling_fee), 0) as fuel_cost, " +
            "       COALESCE(SUM(public_rental_fee), 0) as rental_fee, " +
            "       COUNT(id) as refueling_count " +
            "FROM refueling_records " +
            "WHERE refuel_date &gt;= DATE_SUB(CURDATE(), INTERVAL 6 MONTH) " +
            "<if test='vehicleId != null'> AND vehicle_id = #{vehicleId} </if>" +
            "<if test='driverId != null'> AND driver_id = #{driverId} </if>" +
            "GROUP BY DATE_FORMAT(refuel_date, '%Y-%m') " +
            "ORDER BY month" +
            "</script>")
    List<StatisticsResponse.MonthlyStatistics> selectMonthlyStatistics(
            @Param("vehicleId") Long vehicleId,
            @Param("driverId") Long driverId);
    
    /**
     * 获取最近记录
     */
    @Select("SELECT r.*, v.license_plate, d.driver_name " +
            "FROM refueling_records r " +
            "LEFT JOIN vehicles v ON r.vehicle_id = v.id " +
            "LEFT JOIN drivers d ON r.driver_id = d.id " +
            "ORDER BY r.refuel_date DESC, r.create_time DESC " +
            "LIMIT #{limit}")
    List<RefuelingRecord> selectRecentRecords(@Param("limit") int limit);
}