package com.example.cache_default.service;

import com.example.cache_default.dao.StudentRepo;
import com.example.cache_default.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepo sr;


    public List<Student> getAllStd() {
        return sr.findAll();
    }

    @Cacheable(value = "Students", key = "#rollno")
    public Student getById(Long rollno) {
        return sr.findById(rollno).orElse(new Student());
    }

    @CachePut(value = "Students",key = "#Student.rollno" )
    public Student addStd(Student s) {
        return sr.save(s);
    }

    @CachePut(value = "Students",key = "#rno" )
    public Student updateStd(Student s, Long rno) {
        Student found=sr.findById(rno).orElse(new Student());
        if(found==null) return null;

        found.setName(s.getName());
        found.setTech(s.getTech());
        found.setGender(s.getGender());
        return sr.save(found);
    }

    @CacheEvict(value = "Students",key = "#rollno" )
    public void delById(Long rollno) {
        sr.deleteById(rollno);
    }
}
