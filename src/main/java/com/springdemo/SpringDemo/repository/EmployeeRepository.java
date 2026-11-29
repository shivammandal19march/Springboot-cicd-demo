package com.springdemo.SpringDemo.repository;

import com.springdemo.SpringDemo.entity.Employee;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {

    private final List<Employee> employees = new ArrayList<>();

    @PostConstruct
    public void loadData() {

        employees.add(new Employee(1L,"John","IT"));
        employees.add(new Employee(2L,"Alex","HR"));
        employees.add(new Employee(3L,"Sam","Finance"));
    }

    public List<Employee> findAll() {
        return employees;
    }

    public Employee save(Employee employee) {
        employees.add(employee);
        return employee;
    }

    public void delete(Employee employee) {
        employees.remove(employee);
    }
}