package com.example.crud_jpa.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@Entity
public class Student {
    @Id
    private int rno;
    private String name;
    private String gender;
    private String tech;

}
