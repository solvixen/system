package com.hospital.service.impl;

import com.hospital.mapper.UserMapper;
import com.hospital.model.User;
import com.hospital.service.UserService;
import com.hospital.util.MD5Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpSession;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        String encrypted = MD5Util.md5(password);
        return userMapper.login(username, encrypted);
    }

    @Override
    public User findById(Integer id) {
        return userMapper.findById(id);
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public List<User> findByRole(String role) {
        return userMapper.findByRole(role);
    }

    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    @Transactional
    public boolean register(User user) {
        User exist = userMapper.findByUsername(user.getUsername());
        if (exist != null) return false;
        user.setPassword(MD5Util.md5(user.getPassword()));
        user.setStatus(1);
        return userMapper.insert(user) > 0;
    }

    @Override
    @Transactional
    public boolean updateUser(User user) {
        return userMapper.update(user) > 0;
    }

    @Override
    @Transactional
    public boolean updateStatus(Integer id, Integer status) {
        return userMapper.updateStatus(id, status) > 0;
    }

    @Override
    public String getCurrentUserRole() {
        HttpSession session = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest().getSession();
        User user = (User) session.getAttribute("currentUser");
        return user != null ? user.getRole() : null;
    }

    @Override
    public Integer getCurrentUserId() {
        HttpSession session = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest().getSession();
        User user = (User) session.getAttribute("currentUser");
        return user != null ? user.getId() : null;
    }
}