package com.example.manyTOmany.service;

import com.example.manyTOmany.dao.StudentRepo;
import com.example.manyTOmany.model.Course;
import com.example.manyTOmany.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentService {

    @Autowired
    StudentRepo sr;
    public Student createStd(Student std) {
        return sr.save(std);
    }

    public List<Student> getAllStd() {
        return sr.findAll();
    }

    public Student getStdById(Long id) {
        return sr.findById(id).orElse(null);
    }


    public void deleteStd(Long id) {
        sr.deleteById(id);
    }

    public Student updateStd(Student std,Long id) {
        Student found=sr.findById(id).orElse(null);
        if(found==null) return null;
        found.setStdname(std.getStdname());
        found.setCourse(std.getCourse());


        return sr.save(found);
    }
}
