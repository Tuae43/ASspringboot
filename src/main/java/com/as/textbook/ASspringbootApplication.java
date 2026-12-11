package com.as.textbook;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ASspringboot 教材管理系统 启动类
 */
@SpringBootApplication
@MapperScan("com.as.textbook.mapper")
public class ASspringbootApplication {

    public static void main(String[] args) {
        SpringApplication.run(ASspringbootApplication.class, args);
    }
}
