package com.tka.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.Entity.Employee;
import com.tka.Repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee insertEmployee(Employee e) {
        return employeeRepository.save(e);
    }
    public Employee getOneEmployee(int id) {
        return employeeRepository.findById(id).orElse(null);
    }
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}