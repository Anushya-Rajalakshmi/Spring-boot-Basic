package com.example.ManyToMany_overall.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Course implements Serializable {

    private static final Long serialVersionUId=1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int course_id;
    private String course_name;

    @JsonIgnore
    @ManyToMany(mappedBy = "courses")
    private List<Student> student=new ArrayList<>();
}
