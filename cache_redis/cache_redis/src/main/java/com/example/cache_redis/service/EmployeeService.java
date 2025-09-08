package com.example.cache_redis.service;

import com.example.cache_redis.dao.EmployeeRepository;
import com.example.cache_redis.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public List<Employee> getAllEmp() {
        return employeeRepository.findAll();
    }

    @Cacheable(value = "Cache", key = "#empId")
    public Optional<Employee> getById(int empId) {
        return employeeRepository.findById(empId);
    }

    @CachePut(value = "Cache", key = "#emp.empId")
    public Employee createEmp(Employee emp) {
        return employeeRepository.save(emp);
    }

    @CachePut(value = "Cache", key = "#emp.empId")
    public Employee updateEmployee(Employee emp, int empId) {
        Employee found= employeeRepository.findById(empId).orElse(null);
        if(found==null) return null;

        found.setEmp_name(emp.getEmp_name());
        found.setRole(emp.getRole());

        return employeeRepository.save(found);
    }

    @CacheEvict(value = "Cache", key = "#empId")
    public void deleteById(int empId) {
        employeeRepository.deleteById(empId);
    }
}
