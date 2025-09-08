package com.example.cache_default.controller;

import com.example.cache_default.model.Student;
import com.example.cache_default.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")

public class StudentController {
    @Autowired
    StudentService ss;

    @GetMapping
    public List<Student> getAllStd() {
        return ss.getAllStd();
    }

    @GetMapping("/{rno}")
    public Student getById(@PathVariable("rno") Long rollno) {
        return ss.getById(rollno);
    }

    @PostMapping
    public Student addStd(@RequestBody Student s) {
        return ss.addStd(s);
    }

    @PutMapping("/update/{rno}")
    public Student updateStd(@RequestBody Student s,@PathVariable("rno") Long rno) {
        return ss.updateStd(s,rno);
    }

    @DeleteMapping("/delete/{rno}")
    public void delById(@PathVariable("rno") Long rollno) {
        ss.delById(rollno);
    }
}
