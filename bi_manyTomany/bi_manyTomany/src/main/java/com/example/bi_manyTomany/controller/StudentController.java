package com.example.bi_manyTomany.controller;


import com.example.bi_manyTomany.model.Student;
import com.example.bi_manyTomany.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/std")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping
    public Student creaateStd(@RequestBody Student student){
        return studentService.createStd(student);
    }

    @GetMapping
    public List<Student> getAllStd(){
        return studentService.getAllStd();
    }

    @GetMapping("/{std_id}")
    public Student getStudent(@PathVariable("std_id") Long id) {
        return studentService.getStdById(id);
    }

    @PutMapping("/{std_id}")
    public Student updateStd (@PathVariable("std_id") Long id,@RequestBody Student s){
        return studentService.updatestd(id,s);
    }

    @DeleteMapping("/{std_id}")
    public void deleteStudent(@PathVariable("std_id") Long id) {
        studentService.deleteStudent(id);
    }

}
