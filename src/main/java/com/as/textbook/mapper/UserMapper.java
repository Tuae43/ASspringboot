package com.as.textbook.mapper;

import com.as.textbook.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * UserMapper 数据访问接口
 * 负责 t_users 表的 CRUD 操作
 */
@Mapper
public interface UserMapper {

    /**
     * 查询所有用户
     * @return 用户列表
     */
    List<User> findAll();

    /**
     * 根据ID查询用户
     * @param id 用户ID
     * @return 用户对象
     */
    User findById(@Param("id") Integer id);

    /**
     * 根据用户名查询用户（用于登录验证）
     * @param name 用户名
     * @return 用户对象
     */
    User findByName(@Param("name") String name);

    /**
     * 根据用户名和密码查询（登录）
     * @param name     用户名
     * @param password 密码
     * @return 用户对象，不存在返回null
     */
    User login(@Param("name") String name, @Param("password") String password);

    /**
     * 新增用户（教材科管理员添加教师账号）
     * @param user 用户对象
     * @return 影响行数
     */
    int insert(User user);

    /**
     * 修改用户信息
     * @param user 用户对象（含ID）
     * @return 影响行数
     */
    int update(User user);

    /**
     * 根据ID删除用户
     * @param id 用户ID
     * @return 影响行数
     */
    int deleteById(@Param("id") Integer id);

    /**
     * 根据角色查询用户列表
     * @param role 角色（ADMIN / TEACHER）
     * @return 用户列表
     */
    List<User> findByRole(@Param("role") String role);

    /**
     * 统计用户总数
     * @return 用户总数
     */
    int count();

    /**
     * 按角色统计用户数量（仪表盘使用）
     * @param role 角色（ADMIN / TEACHER）
     * @return 数量
     */
    int countByRole(@Param("role") String role);

    /**
     * 修改用户密码（用户本人修改密码功能）
     * @param id          用户ID
     * @param password    新密码
     * @return 影响行数
     */
    int updatePassword(@Param("id") Integer id, @Param("password") String password);
}
