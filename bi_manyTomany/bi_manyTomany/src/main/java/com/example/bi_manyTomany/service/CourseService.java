package com.example.bi_manyTomany.service;

import com.example.bi_manyTomany.dao.CourseRepo;
import com.example.bi_manyTomany.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    public Course createCrs(Course crs) {
        return courseRepo.save(crs);
    }

    public List<Course> getAllCrs() {
        return courseRepo.findAll();
    }

    public Optional<Course> getCrsById(Long id) {
        return courseRepo.findById(id);
    }

    public Course updateCrs(Course c, Long id) {
        Course found= courseRepo.findById(id).orElse(null);
        if(found==null) return null;
        found.setCourseName(c.getCourseName());
        found.setStudents(c.getStudents());

        return courseRepo.save(found);
    }

    public void deleteCrs(Long id) {
        courseRepo.deleteById(id);
    }
}
