package com.example.crud_jpa.controller;

import com.example.crud_jpa.model.Student;
import com.example.crud_jpa.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService ss;

    @GetMapping("/student")
    public List<Student> getAllStd() {
        return ss.getAllStd();
    }

    @GetMapping("/student/{rno}")
    public Student getById(@PathVariable("rno") int rollno) {
        return ss.getById(rollno);
    }

    @PostMapping("/student")
    public String addStd(@RequestBody Student s) {
        ss.addStd(s);
        return "added";
    }

    @PutMapping("/student")
    public String updateStd(@RequestBody Student s) {
        ss.updateStd(s);
        return "updated";
    }

    @DeleteMapping("/student/{rno}")
    public String delById(@PathVariable("rno") int rollno) {
        ss.delById(rollno);
        return "Deleted";

    }


}
