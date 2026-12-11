package com.as.textbook.service.impl;

import com.as.textbook.entity.User;
import com.as.textbook.mapper.UserMapper;
import com.as.textbook.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * UserService 实现类
 */
@Service
@Transactional
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public User findById(Integer id) {
        return userMapper.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public User login(String name, String password) {
        return userMapper.login(name, password);
    }

    @Override
    public boolean addUser(User user) {
        // 检查用户名是否已存在
        User exist = userMapper.findByName(user.getName());
        if (exist != null) {
            return false;
        }
        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean updateUser(User user) {
        return userMapper.update(user) > 0;
    }

    @Override
    public boolean deleteUser(Integer id) {
        return userMapper.deleteById(id) > 0;
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findAllTeachers() {
        return userMapper.findByRole("TEACHER");
    }

    @Override
    @Transactional(readOnly = true)
    public int count() {
        return userMapper.count();
    }

    @Override
    public boolean changePassword(Integer id, String oldPassword, String newPassword) {
        // 校验旧密码是否正确
        User user = userMapper.findById(id);
        if (user == null || !user.getPassword().equals(oldPassword)) {
            return false;
        }
        return userMapper.updatePassword(id, newPassword) > 0;
    }
}
