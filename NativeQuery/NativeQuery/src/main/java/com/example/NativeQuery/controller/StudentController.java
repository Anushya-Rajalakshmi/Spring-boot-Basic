package com.example.NativeQuery.controller;


import com.example.NativeQuery.model.Student;
import com.example.NativeQuery.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping
    public List<Student> getAllStd(){
        return studentService.getAllStd();
    }

    @GetMapping("/{studid}")
    public Optional<Student> getStdById(@PathVariable("studid") int stdid){
        return studentService.getById(stdid);
    }

    @GetMapping("/GenderAndTech")
    public List<Student> getStdByGenderAndTech(@Param("gender") String gender, @Param("technology") String tech){
        return studentService.getStdByGenderAndTech(gender,tech);
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return studentService.createStudent(student);
    }

    @PutMapping("/{studid}")
    public Student updateStd(@RequestBody Student student, @PathVariable("studid") int stdid){
        return studentService.updateStud(student,stdid);
    }

    @DeleteMapping("/{studid}")
    public void deleteStd(@PathVariable("studid") int stdid){
        studentService.deleteStd(stdid);
    }
}
