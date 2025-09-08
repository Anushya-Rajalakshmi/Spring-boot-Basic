package com.example.Student_crud.Controller;


import com.example.Student_crud.Model.StudentModel;
import com.example.Student_crud.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService ss;

    @GetMapping("/student")
    public List<StudentModel>  getAllStd(){
        return ss.getAllStd();
    }

    @GetMapping("/student/{rno}")
    public StudentModel getStdByRno(@PathVariable("rno") int rollno){
        return ss.getStdbyRno(rollno);
    }

    @PostMapping("/student")
    public Object addStudent(StudentModel sm){
        ss.addStd(sm);
        return "success";
    }
}
