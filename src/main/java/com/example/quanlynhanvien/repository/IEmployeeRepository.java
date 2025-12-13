package com.example.quanlynhanvien.repository;



import com.example.quanlynhanvien.dto.EmployeeSearchRequest;
import com.example.quanlynhanvien.entity.Employee;

import java.util.List;

public interface IEmployeeRepository {
    List<Employee> findAll();
    Employee findById(String id);
    Employee save(Employee employee);
    boolean delete(String id);
    List<Employee> search(EmployeeSearchRequest request);
}
