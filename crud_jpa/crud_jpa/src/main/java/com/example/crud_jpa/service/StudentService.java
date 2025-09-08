package com.example.crud_jpa.service;

import com.example.crud_jpa.dao.StudentRepo;
import com.example.crud_jpa.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class StudentService {
    
    @Autowired
    StudentRepo sr;
    public List<Student> getAllStd() {
        return sr.findAll();
    }

    public Student getById(int rollno) {
        return sr.findById(rollno).orElse(new Student());
    }

    public void addStd(Student s) {
        sr.save(s);
    }

    public void updateStd(Student s) {
        sr.save(s);
    }

    public void delById(int rollno) {
        sr.deleteById(rollno);
    }
}
