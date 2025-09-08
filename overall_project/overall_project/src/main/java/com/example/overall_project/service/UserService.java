package com.example.overall_project.service;

import com.example.overall_project.dao.UserRepo;
import com.example.overall_project.model.UserModel;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

    @Transactional
    public List<UserModel> getAllUser() {
        return userRepo.findAll();
    }

    @Transactional
    @Cacheable(value = "users" , key = "#userid")
    public Optional<UserModel> getUserById(int userid) {
        return userRepo.findById(userid);
    }

    @Transactional
    @Cacheable(value = "users" , key = "#userid")
    public List<UserModel> getBalance(int userid) {
        return userRepo.userBalance(userid);
    }

    @Transactional
    @CachePut(value = "users" , key = "#userModel.userid")
    public UserModel createUser(UserModel userModel) {
        if(userModel.getOrderModel()!=null){
            userModel.getOrderModel().setUserModel(userModel);
        }
        return userRepo.save(userModel);
    }

    @Transactional
    @CachePut(value = "users" , key = "#userModel.userid")
    public UserModel updateUser(UserModel userModel, int userid) {
        UserModel found=userRepo.findById(userid).orElse(null);
        if(found==null) return null;

        found.setUsername(userModel.getUsername());
        found.setStatus(userModel.getStatus());
        found.setUserEmail(userModel.getUserEmail());
        found.setOrderModel(userModel.getOrderModel());

        return userRepo.save(found);
    }

    @Transactional
    @CacheEvict(value = "users" , key = "#userid")
    public void deleteUser(int userid) {
        userRepo.deleteById(userid);
    }


    @Autowired
    JavaMailSender mailSender;

    public void sendMail(String from,String to,String subject,String body){
        SimpleMailMessage msg=new SimpleMailMessage();
        msg.setFrom(from);
        msg.setTo(to);
        msg.setSubject(subject);
        msg.setText(body);

        mailSender.send(msg);
    }

}
