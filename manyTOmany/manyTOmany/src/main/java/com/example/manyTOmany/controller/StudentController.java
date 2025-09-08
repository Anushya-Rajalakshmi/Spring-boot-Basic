package com.example.manyTOmany.controller;


import com.example.manyTOmany.model.Student;
import com.example.manyTOmany.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentService ss;

    @PostMapping()
    public Student creaateStd(@RequestBody Student std){
        return ss.createStd(std);
    }

    @GetMapping()
    public List<Student> getAllStd(){
        return ss.getAllStd();
    }

    @GetMapping("/{std_id}")
    public Student getStdById(@PathVariable Long id){
        return ss.getStdById(id);
    }

    @PutMapping("/{std_id}")
    public Student updateStd(@RequestBody Student s, @PathVariable("std_id") Long id){
        return ss.updateStd(s,id);
    }

    @DeleteMapping("/{std_id}")
    public void delStd(@PathVariable("std_id") Long id){
        ss.deleteStd(id);
    }
}
