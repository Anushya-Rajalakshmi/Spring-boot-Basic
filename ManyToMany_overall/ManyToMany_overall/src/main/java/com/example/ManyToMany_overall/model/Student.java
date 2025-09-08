package com.example.ManyToMany_overall.model;


import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Student implements Serializable {
    private static final Long serialVersionUId=1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int std_id;
    private String std_name;
    private String course;
    private int fee;
    private String email;
    private String status;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "std_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses =new ArrayList<>();
}
