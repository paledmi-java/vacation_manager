package com.example.vacation_manager.DAO.employee_dao;


import com.example.vacation_manager.entity.Employee;

public interface EmployeeDAO {
    Employee addOrUpdateEmployee(Employee employee);
    Employee getEmployee(int id);
    void deleteEmployee(int id);
}
