package com.springdemo.SpringDemo.service;
import com.springdemo.SpringDemo.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee addEmployee(Employee employee);

    void deleteEmployee(Long id);
}
