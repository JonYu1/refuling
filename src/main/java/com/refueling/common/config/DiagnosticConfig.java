//package com.refueling.common.config;
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.annotation.Order;
//
//@Configuration
//public class DiagnosticConfig {
//
//    @Bean
//    @Order(1)
//    public CommandLineRunner diagnosticRunner(ApplicationContext context) {
//        return args -> {
//            System.out.println("=== 开始诊断 ===");
//
//            // 查找所有Bean定义
//            String[] beanNames = context.getBeanDefinitionNames();
//            System.out.println("总Bean数量: " + beanNames.length);
//
//            // 找出可能是问题源的Bean
//            for (String beanName : beanNames) {
//                try {
//                    Object bean = context.getBean(beanName);
//                    System.out.println("Bean: " + beanName + " -> " + bean.getClass().getName());
//                } catch (Exception e) {
//                    System.out.println("❌ 获取Bean失败: " + beanName + " - " + e.getMessage());
//                }
//            }
//
//            System.out.println("=== 诊断结束 ===");
//        };
//    }
//}