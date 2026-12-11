package com.as.textbook.service;

import com.as.textbook.entity.User;

import java.util.List;

/**
 * UserService 业务层接口
 * 定义用户相关的业务方法
 */
public interface UserService {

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
    User findById(Integer id);

    /**
     * 用户登录验证
     * @param name     用户名
     * @param password 密码
     * @return 登录成功返回用户对象，失败返回null
     */
    User login(String name, String password);

    /**
     * 添加用户（教材科管理员添加教师账号）
     * @param user 用户对象
     * @return true=添加成功，false=用户名已存在
     */
    boolean addUser(User user);

    /**
     * 修改用户信息
     * @param user 用户对象（含ID）
     * @return true=修改成功
     */
    boolean updateUser(User user);

    /**
     * 删除用户
     * @param id 用户ID
     * @return true=删除成功
     */
    boolean deleteUser(Integer id);

    /**
     * 查询所有教师账号
     * @return 教师列表
     */
    List<User> findAllTeachers();

    /**
     * 统计用户总数
     * @return 用户总数
     */
    int count();

    /**
     * 修改用户密码（用户本人修改密码功能）
     * @param id          用户ID
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return true=修改成功，false=旧密码错误
     */
    boolean changePassword(Integer id, String oldPassword, String newPassword);
}
