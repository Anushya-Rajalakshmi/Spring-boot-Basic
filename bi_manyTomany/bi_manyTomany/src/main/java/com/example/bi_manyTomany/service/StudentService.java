package com.example.bi_manyTomany.service;

import com.example.bi_manyTomany.dao.CourseRepo;
import com.example.bi_manyTomany.dao.StudentRepo;
import com.example.bi_manyTomany.model.Course;
import com.example.bi_manyTomany.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class StudentService {
    
    @Autowired
    StudentRepo studentRepo;


    public List<Student> getAllStd() {
        return studentRepo.findAll();
    }

    public Student getStdById(Long id) {
        return studentRepo.findById(id).orElse(null);
    }

    public Student createStd(Student student) {
        return studentRepo.save(student);
    }

    public Student updatestd(Long id, Student s) {
        Student found=studentRepo.findById(id).orElse(null);

        if(found==null) return null;
        found.setCourses(s.getCourses());
        found.setStdname(s.getStdname());

        return studentRepo.save(found);
    }

    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }
}
