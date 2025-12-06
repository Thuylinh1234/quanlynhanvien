package com.example.quanlynhanvien.repository;



import com.example.quanlynhanvien.entity.Department;

import java.util.List;

public interface IDepartmentRepository {
    List<Department> findAll();
    Department findById(Integer id);
    Department save(Department department);
    boolean delete(Integer id);
}
