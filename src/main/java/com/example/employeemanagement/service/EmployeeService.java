package com.example.employeemanagement.service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Employee addEmployee(Employee employee) {
        return repository.save(employee);
    }

    // READ ALL
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // READ BY ID
    public Employee getEmployeeById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));
    }

    // UPDATE
    public Employee updateEmployee(Integer id, Employee newEmployee) {

        Employee oldEmployee = getEmployeeById(id);

        oldEmployee.setName(newEmployee.getName());
        oldEmployee.setEmail(newEmployee.getEmail());
        oldEmployee.setDepartment(newEmployee.getDepartment());
        oldEmployee.setSalary(newEmployee.getSalary());

        return repository.save(oldEmployee);
    }

    // DELETE
    public void deleteEmployee(Integer id) {
        Employee employee = getEmployeeById(id);
        repository.delete(employee);
    }
}
