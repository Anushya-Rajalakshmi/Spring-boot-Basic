package com.example.ResponseEntity.controller;


import com.example.ResponseEntity.model.EmployeeModel;
import com.example.ResponseEntity.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("emp")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeModel>> getAllEmp(){
        List<EmployeeModel> employee=employeeService.getAllEmp();
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/{empId}")
    public ResponseEntity<EmployeeModel> getEmpById(@PathVariable("empId") int empId){
        return employeeService.getById(empId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EmployeeModel> createEmp(@RequestBody EmployeeModel emp){
        EmployeeModel found=employeeService.createEmp(emp);
        URI location = URI.create("/orders/"+found.getEmpId());
        return ResponseEntity.created(location).body(found);
    }

    @PutMapping("/{empId}")
    public ResponseEntity<EmployeeModel> updateEmp(@RequestBody EmployeeModel emp,@PathVariable("empId") int empId) {
        return employeeService.updateEmp(emp,empId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());

    }

    @DeleteMapping("/{empId}")
    public ResponseEntity<Void> deleteEmp(@PathVariable("empId") int empId){
        if(employeeService.deleteEmp(empId)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }


    }
