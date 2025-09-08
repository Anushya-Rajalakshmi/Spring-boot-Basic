package com.example.overall_project.controller;


import com.example.overall_project.model.UserModel;
import com.example.overall_project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @GetMapping
    public List<UserModel> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/{userid}")
    public Optional<UserModel> getUserByID(@PathVariable("userid") int userid){
        return userService.getUserById(userid);
    }

    @PostMapping
    public UserModel createUser(@RequestBody UserModel userModel){
        return userService.createUser(userModel);
    }

    @PutMapping("/{userid}")
    public UserModel updateUser(@RequestBody UserModel userModel, @PathVariable("userid") int userid){
        return userService.updateUser(userModel,userid);
    }

    @DeleteMapping("/{userid}")
    public void deleteUser(@PathVariable("userid") int userid){
        userService.deleteUser(userid);
    }

    @GetMapping("/balance")
    public List<UserModel> balanceAmount(@Param("userid") int userid){
        return userService.getBalance(userid);
    }
}
