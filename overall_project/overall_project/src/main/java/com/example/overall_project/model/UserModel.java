package com.example.overall_project.model;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;


@Entity
@Data
public class UserModel implements Serializable {

    private static final Long SerialversionUID=1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userid;
    private String username;
    private String userEmail;
    private String status;

    @OneToOne(mappedBy = "userModel" ,cascade = CascadeType.ALL)
    private OrderModel orderModel;
}
