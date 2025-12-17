//package com.refueling.common.config;
//
//import com.refueling.common.constant.CommonConstants;
//import com.refueling.entity.Driver;
//import com.refueling.entity.User;
//import com.refueling.entity.Vehicle;
//import com.refueling.mapper.DriverMapper;
//import com.refueling.mapper.UserMapper;
//import com.refueling.mapper.VehicleMapper;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//import java.util.Arrays;
//import java.util.List;
//
///**
// * 数据初始化
// */
//@Slf4j
//@Component
//@RequiredArgsConstructor
//public class DataInitializer implements CommandLineRunner {
//
//    private final UserMapper userMapper;
//    private final DriverMapper driverMapper;
//    private final VehicleMapper vehicleMapper;
//    private final PasswordEncoder passwordEncoder;
//
//    @Override
//    public void run(String... args) {
//        // 初始化管理员用户
//        initAdminUser();
//
//        // 初始化司机数据
//        initDrivers();
//
//        // 初始化车辆数据
//        initVehicles();
//
//        log.info("数据初始化完成");
//    }
//
//    private void initAdminUser() {
//        long count = userMapper.selectCount(null);
//        if (count == 0) {
//            User admin = new User();
//            admin.setUsername("admin");
//            admin.setPassword(passwordEncoder.encode("123456"));
//            admin.setRealName("系统管理员");
//            admin.setRole(CommonConstants.ROLE_ADMIN);
//            admin.setPhone("13800138000");
//            admin.setEmail("admin@refueling.com");
//            admin.setStatus(CommonConstants.ENABLED);
//
//            userMapper.insert(admin);
//            log.info("创建默认管理员用户: admin/123456");
//        }
//    }
//
//    private void initDrivers() {
//        long count = driverMapper.selectCount(null);
//        if (count == 0) {
//            List<Driver> drivers = Arrays.asList(
//                    createDriver("张三", "13800138001", "A123456789"),
//                    createDriver("李四", "13800138002", "B123456789"),
//                    createDriver("王五", "13800138003", "C123456789"),
//                    createDriver("赵六", "13800138004", "D123456789"),
//                    createDriver("孙七", "13800138005", "E123456789")
//            );
//
//            drivers.forEach(driverMapper::insert);
//            log.info("初始化司机数据，共{}条", drivers.size());
//        }
//    }
//
//    private void initVehicles() {
//        long count = vehicleMapper.selectCount(null);
//        if (count == 0) {
//            List<Vehicle> vehicles = Arrays.asList(
//                    createVehicle("浙A12345", "货车", "货运车辆"),
//                    createVehicle("浙B67890", "客车", "客运车辆"),
//                    createVehicle("浙C11223", "轿车", "公务用车"),
//                    createVehicle("浙D33445", "面包车", "货运车辆"),
//                    createVehicle("浙E55667", "SUV", "公务用车")
//            );
//
//            vehicles.forEach(vehicleMapper::insert);
//            log.info("初始化车辆数据，共{}条", vehicles.size());
//        }
//    }
//
//    private Driver createDriver(String name, String phone, String licenseNumber) {
//        Driver driver = new Driver();
//        driver.setDriverName(name);
//        driver.setPhone(phone);
//        driver.setLicenseNumber(licenseNumber);
//        driver.setStatus(CommonConstants.ENABLED);
//        return driver;
//    }
//
//    private Vehicle createVehicle(String licensePlate, String model, String type) {
//        Vehicle vehicle = new Vehicle();
//        vehicle.setLicensePlate(licensePlate);
//        vehicle.setVehicleModel(model);
//        vehicle.setVehicleType(type);
//        vehicle.setStatus(CommonConstants.ENABLED);
//        return vehicle;
//    }
//}