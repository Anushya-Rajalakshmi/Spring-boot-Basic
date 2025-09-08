package com.example.onetoOne.service;


import com.example.onetoOne.model.AddressModel;
import com.example.onetoOne.model.UserModel;
import com.example.onetoOne.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepo ur;


    public UserModel addUser(UserModel u) {
        return ur.save(u);
    }

    public List<UserModel> getAllUser() {
        return ur.findAll();
    }

    public Optional<UserModel> getUserById(int userId) {
        return ur.findById(userId);
    }

    public UserModel updateUser(UserModel um, int userId) {
        UserModel found=ur.findById(userId).orElse(null);
        if(found==null)return null;

        found.setName(um.getName());
        //updated name set

        AddressModel am = um.getAddress();
        if(found.getAddress()!=null){
            found.getAddress().setUser(am.getUser());  //address set
            //user kulla ulla address kulla ulla user set panrom
        }
        return ur.save(found);
    }

    public void deleteUser(int id) {
        ur.deleteById(id);
    }
}
