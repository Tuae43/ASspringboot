package com.as.textbook.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * 用户实体类
 * 与数据库表 t_users 对应，体现对象关系映射（ORM）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    /** 主键，int类型，自动增长 */
    private Integer id;

    /** 用户名（登录账号） */
    private String name;

    /** 密码 */
    private String password;

    /**
     * 用户角色
     * ADMIN   = 教材科管理员
     * TEACHER = 教师
     */
    private String role;
}
