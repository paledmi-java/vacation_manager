package com.example.vacation_manager.service.employee_service;

import com.example.vacation_manager.entity.Employee;

public interface EmployeeService {
    Employee addOrUpdateEmployee(Employee employee);
    Employee getEmployee(int id);
    void deleteEmployee(int id);
}
