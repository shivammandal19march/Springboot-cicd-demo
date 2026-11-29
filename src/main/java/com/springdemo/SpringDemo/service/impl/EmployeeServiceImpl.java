package com.springdemo.SpringDemo.service.impl;

import com.springdemo.SpringDemo.entity.Employee;
import com.springdemo.SpringDemo.exception.EmployeeNotFoundException;
import com.springdemo.SpringDemo.repository.EmployeeRepository;
import com.springdemo.SpringDemo.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {
        try {
            return repository.findAll()
                    .stream()
                    .filter(emp -> emp.getId().equals(id))
                    .findFirst()
                    .orElseThrow(() ->
                            new EmployeeNotFoundException("Employee not found : " + id));
        } catch (EmployeeNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        repository.delete(employee);
    }
}