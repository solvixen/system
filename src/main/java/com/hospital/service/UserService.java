package com.hospital.service;

import com.hospital.model.User;
import java.util.List;

public interface UserService {
    User login(String username, String password);
    User findById(Integer id);
    User findByUsername(String username);
    List<User> findByRole(String role);
    List<User> findAll();
    boolean register(User user);
    boolean updateUser(User user);
    boolean updateStatus(Integer id, Integer status);
    String getCurrentUserRole();
    Integer getCurrentUserId();
}