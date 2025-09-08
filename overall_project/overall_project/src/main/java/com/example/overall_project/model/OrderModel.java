package com.example.overall_project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

@Entity
@Data
public class OrderModel implements Serializable {

    private static final Long SerialversionUID=1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderid;
    private String productname;
    private int total_amount;
    private int paid_amount;

    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "user_id")
    private UserModel userModel;

    public int getBalance(){
        int balance=total_amount-paid_amount;
        return balance;
    }



}
