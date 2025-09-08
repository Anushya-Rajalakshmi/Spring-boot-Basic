package com.example.transactional.service;

import com.example.transactional.dao.UserRepo;
import com.example.transactional.model.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class UserService {

    @Autowired
    UserRepo userRepo;


    public List<User> getAllUser() {
        return userRepo.findAll();
    }

    public Optional<User> getById(Long userId) {
        return userRepo.findById(userId);
    }

    @Transactional
    public User createUser(User user) {
        return userRepo.save(user);
    }

    @Transactional
    public User updateUser(User user, Long userId) {
        User found=userRepo.findById(userId).orElse(null);
        if(found==null) return null;

        found.setUserName(user.getUserName());
        found.setEmail(user.getEmail());

        return userRepo.save(found);
    }

    @Transactional
    public void deleteUser(Long userId) {
        userRepo.deleteById(userId);
    }

    @Transactional
    public void createMultiple(List<User> users) {

        for(User user:users) {
            userRepo.save(user);
            if (user.getUserName().equalsIgnoreCase("XXX")) {
                throw new RuntimeException("roll back");
            }
        }
    }
}
