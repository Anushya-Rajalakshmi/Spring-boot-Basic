package com.example.onetoOne.controller;

import com.example.onetoOne.model.AddressModel;
import com.example.onetoOne.model.UserModel;
import com.example.onetoOne.service.UserService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class HomeController {
    @Autowired
    UserService us;

    @PostMapping("/user")
    public UserModel addUser(@RequestBody UserModel u){
        return us.addUser(u);
    }

    @GetMapping("/user")
    public List<UserModel> getAllUser(){
        return us.getAllUser();
    }

    @GetMapping("/user/{id}")
    public Optional<UserModel> getById(@PathVariable("id") int user_id){
        return us.getUserById(user_id);
    }

    @PutMapping("/user/{id}")
    public UserModel updateUser(@RequestBody UserModel um, @PathVariable("id") int userId){
        return us.updateUser(um, userId);
    }

    @DeleteMapping("/user/{id}")
    public void delUser(@PathVariable("id") int id){
        us.deleteUser(id);
    }


}




