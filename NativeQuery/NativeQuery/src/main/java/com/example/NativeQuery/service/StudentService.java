package com.example.NativeQuery.service;

import com.example.NativeQuery.dao.StudentRepo;
import com.example.NativeQuery.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;


    public List<Student> getAllStd() {
        return studentRepo.findAll();
    }

    public Optional<Student> getById(int stdid) {
        return studentRepo.findById(stdid);
    }

    public List<Student> getStdByGenderAndTech(String gender, String tech) {
        return studentRepo.findByGenderAndTech(gender,tech);
    }

    public Student createStudent(Student student) {
        return studentRepo.save(student);
    }

    public Student updateStud(Student student, int stdid) {
        Student found=studentRepo.findById(stdid).orElse(null);
        if(found==null) return null;

        found.setStudname(student.getStudname());
        found.setGender(student.getGender());
        found.setTech(student.getTech());

        return studentRepo.save(found);
    }

    public void deleteStd(int stdid) {
        studentRepo.deleteById(stdid);
    }
}
