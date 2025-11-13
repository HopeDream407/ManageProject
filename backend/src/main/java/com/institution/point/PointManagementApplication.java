package com.institution.point;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 机构积分管理系统启动类
 * 
 * @author System
 */
@SpringBootApplication
@MapperScan("com.institution.point.mapper")
@EnableScheduling
public class PointManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(PointManagementApplication.class, args);
        System.out.println("========================================");
        System.out.println("机构积分管理系统启动成功！");
        System.out.println("========================================");
    }

}
