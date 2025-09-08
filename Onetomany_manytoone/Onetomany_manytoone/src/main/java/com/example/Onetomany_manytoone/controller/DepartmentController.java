package com.example.Onetomany_manytoone.controller;


import com.example.Onetomany_manytoone.model.Department;
import com.example.Onetomany_manytoone.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    DepartmentService ds;


    @PostMapping
    public Department createDept(@RequestBody Department d){
        return ds.createDept(d);
    }

    @GetMapping
    public List<Department> getAllDept(){
        return ds.getAllDept();
    }

    @GetMapping("/{id}")
    public Optional<Department> getById(@PathVariable("id") Long d_id){
        return ds.getById(d_id);
    }

    @PutMapping("/{id}")
    public Department updateDept(@RequestBody Department d,@PathVariable("id") Long d_id){
        return ds.updateDept(d,d_id);
    }

    @DeleteMapping("/{id}")
    public void delDept(@PathVariable("id") Long id){
        ds.delDept(id);
    }
}
