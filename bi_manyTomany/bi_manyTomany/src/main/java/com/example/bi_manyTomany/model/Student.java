package com.example.bi_manyTomany.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long std_id;
    private String stdname;


    @JsonIgnore
    @ManyToMany(mappedBy = "students")

    private List<Course> courses=new ArrayList<>();

}
