package com.example.Student_get_post.Controller;
import com.example.Student_get_post.Model.StudentModel;
import com.example.Student_get_post.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    public Object addStudent(@RequestBody StudentModel sm){
        ss.addStd(sm);
        return "success";
    }

    @PutMapping("/student")
    public String updateStd(@RequestBody  StudentModel sm){
        return ss.updateStd(sm);
    }

    @DeleteMapping("student/{id}")
    public String delStd(@PathVariable("rno") int rollno){
        return ss.delStd(rollno);
    }
}
