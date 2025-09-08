package com.example.transactional.controller;

import com.example.transactional.model.User;
import com.example.transactional.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping
    public List<User> getAllUser(){
        return userService.getAllUser();
    }

    @GetMapping("/{userId}")
    public Optional<User> getById(@PathVariable("userId") Long userId){
        return userService.getById(userId);
    }

    @PostMapping("/batch")
    public String createMultiple(@RequestBody List<User> users){
        if(users.size()!=2){
            return "exactly 2 users";
        }
        try{
            userService.createMultiple(users);
            return "2 users saved";
        }
        catch (Exception e){
            return e.getMessage();
        }
    }

    @PostMapping("/user")
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    @PutMapping("/{userId}")
    public User updateUser(@RequestBody User user, @PathVariable("userId") Long userId){
        return userService.updateUser(user,userId);
    }

    @DeleteMapping("/{userId}")
    public void deleteUser( @PathVariable("userId") Long userId){
        userService.deleteUser(userId);
    }


}

