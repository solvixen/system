package com.hospital.mapper;

import com.hospital.model.Department;
import java.util.List;

public interface DepartmentMapper {
    Department findById(Integer id);
    List<Department> findAll();
    List<Department> findActive();
    int insert(Department department);
    int update(Department department);
    int delete(Integer id);
}