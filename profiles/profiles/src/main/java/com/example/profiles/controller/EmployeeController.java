package com.example.profiles.controller;




import com.example.profiles.model.Employee;
import com.example.profiles.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
    @Autowired
    EmployeeService employeeService;

    @GetMapping
    public List<Employee> getAllEmp(){
        return employeeService.getAllEmp();
    }

    @GetMapping("/{empId}")
    public Optional<Employee> getEmpByID(@PathVariable("empId") int empId){
        return employeeService.getById(empId);
    }

    @PostMapping
    public Employee createEmp(@RequestBody Employee emp){
        return employeeService.createEmp(emp);
    }

    @PutMapping("/{empId}")
    public Employee updateEmp(@RequestBody Employee emp, @PathVariable("empId") int empId){
        return employeeService.updateEmployee(emp,empId);
    }

    @DeleteMapping("/{empId}")
    public void deleteEmp(@PathVariable("empId") int empId){
        employeeService.deleteById(empId);
    }
}

