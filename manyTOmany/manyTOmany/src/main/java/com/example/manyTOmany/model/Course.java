package com.example.manyTOmany.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long crs_id;
    private String crs_name;

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public String getCrs_name() {
        return crs_name;
    }

    public void setCrs_name(String crs_name) {
        this.crs_name = crs_name;
    }

    public Long getCrs_id() {
        return crs_id;
    }

    public void setCrs_id(Long crs_id) {
        this.crs_id = crs_id;
    }

    @JsonIgnore
    @ManyToMany(mappedBy = "course")
    private List<Student> students=new ArrayList<>();
}
