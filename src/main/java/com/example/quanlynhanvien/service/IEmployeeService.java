package com.example.quanlynhanvien.service;


import com.example.quanlynhanvien.dto.EmployeeSearchRequest;
import com.example.quanlynhanvien.entity.Employee;

import java.util.List;

public interface IEmployeeService {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(String id);
    Employee createEmployee(Employee employee);
    Employee updateEmployee(String id, Employee employee);
    void deleteEmployee(String id);


    List<Employee> search(EmployeeSearchRequest request);
}
