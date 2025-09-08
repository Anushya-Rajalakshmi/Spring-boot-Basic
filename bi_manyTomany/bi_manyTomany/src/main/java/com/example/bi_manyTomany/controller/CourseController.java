package com.example.bi_manyTomany.controller;

import com.example.bi_manyTomany.model.Course;
import com.example.bi_manyTomany.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    CourseService courseService;

    @PostMapping()
    public Course creaateCrs(@RequestBody Course crs){
        return courseService.createCrs(crs);
    }

    @GetMapping()
    public List<Course> getAllCrs(){
        return courseService.getAllCrs();
    }

    @GetMapping("/{courseid}")
    public Optional<Course> getCrsById(@PathVariable Long id){
        return courseService.getCrsById(id);
    }

    @PutMapping("/{courseid}")
    public Course updateCrs(@RequestBody Course c, @PathVariable("courseid") Long id){
        return courseService.updateCrs(c,id);
    }

    @DeleteMapping("/{courseid}")
    public void delCrs(@PathVariable("courseid") Long id){
        courseService.deleteCrs(id);
    }
}
