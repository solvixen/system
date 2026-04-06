package com.hospital.mapper;

import com.hospital.model.User;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface UserMapper {
    User findById(Integer id);
    User findByUsername(String username);
    User login(@Param("username") String username, @Param("password") String password);
    List<User> findByRole(String role);
    List<User> findAll();
    int insert(User user);
    int update(User user);
    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
    int delete(Integer id);
}