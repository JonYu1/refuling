package com.refueling;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@MapperScan("com.refueling.mapper")
@EnableTransactionManagement
@EnableScheduling

@ComponentScan(excludeFilters = {
        @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com.refueling.config.*"),
        @ComponentScan.Filter(type = FilterType.REGEX, pattern = "com.refueling.security.*")
})
public class RefuelingApplication {

    public static void main(String[] args) {
        SpringApplication.run(RefuelingApplication.class, args);
        System.out.println("========================================");
        System.out.println("加油管理系统启动成功！");
        System.out.println("后端地址: http://localhost:8080");
        System.out.println("API文档: http://localhost:8080/doc.html");
        System.out.println("========================================");
    }
    // 测试：只添加一个简单的Bean
    @Bean
    public String test() {
        return "test";
    }

}
