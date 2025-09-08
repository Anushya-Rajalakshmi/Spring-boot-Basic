package com.example.ManyToMany_overall.controller;

import com.example.ManyToMany_overall.model.Student;
import com.example.ManyToMany_overall.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/std")
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping
    public ResponseEntity<List<Student>> getAllStd(){
        List<Student> students=studentService.getAllStd();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{std_id}")
    public ResponseEntity<Object> getStdById(@PathVariable("std_id") int std_id){
        return studentService.getStdById(std_id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> createStd(@RequestBody Student student){
        Student found=studentService.createStd(student);
        URI location = URI.create("/student/"+found.getStd_id());
        return ResponseEntity.created(location).body(found);
    }

    @PutMapping("/{std_id}")
    public ResponseEntity<Object> updateEmp(@RequestBody Student student, @PathVariable("std_id") int std_id) {
        return studentService.updateEmp(student,std_id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());

    }

    @DeleteMapping("/{std_id}")
    public ResponseEntity<Void> deleteStd(@PathVariable("std_id") int std_id){
        if(studentService.deletestd(std_id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/fee")
    public ResponseEntity<Object> getStdbyFee(@Param("std_id") int std_id){
        return studentService.getStdByFee(std_id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }


}
