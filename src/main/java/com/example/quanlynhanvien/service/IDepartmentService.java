package com.example.quanlynhanvien.service;



import com.example.quanlynhanvien.entity.Department;

import java.util.List;

public interface IDepartmentService {
    List<Department> getAll();
    Department getById(Integer id);
    Department create(Department department);
    Department update(Integer id, Department department);
    void delete(Integer id);
}
