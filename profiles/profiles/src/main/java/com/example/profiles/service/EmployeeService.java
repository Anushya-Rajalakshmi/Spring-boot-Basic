package com.example.profiles.service;


import com.example.profiles.model.Employee;
import com.example.profiles.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo employeeRepository;

    public List<Employee> getAllEmp() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getById(int empId) {
        return employeeRepository.findById(empId);
    }

    public Employee createEmp(Employee emp) {
        return employeeRepository.save(emp);
    }

    public Employee updateEmployee(Employee emp, int empId) {
        Employee found= employeeRepository.findById(empId).orElse(null);
        if(found==null) return null;

        found.setEmp_name(emp.getEmp_name());
        found.setRole(emp.getRole());

        return employeeRepository.save(found);
    }

    public void deleteById(int empId) {
        employeeRepository.deleteById(empId);
    }
}
