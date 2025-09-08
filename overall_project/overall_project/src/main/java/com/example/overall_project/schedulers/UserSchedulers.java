package com.example.overall_project.schedulers;

import com.example.overall_project.dao.UserRepo;
import com.example.overall_project.model.UserModel;
import com.example.overall_project.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserSchedulers {

    @Autowired
    UserService userService;

    @Autowired
    UserRepo userRepo;


    UserModel userModel;

    @Transactional(rollbackOn = Exception.class)
    @Scheduled(cron = "0 0 17 12 8 ?")
    public void sendmail(){
        try {
            List<UserModel> um = userRepo.findByStatus("pending");
            um.forEach(userModel -> {
                userService.sendMail(
                        "anushyamaharaja158@gmail.com",
                        userModel.getUserEmail(),
                        "Remainder",
                        "You have pending balance"

                );
                userModel.setStatus("reminder_sent");
                userRepo.save(userModel);

            });
        }

        catch (Exception e){
            System.out.println(e);
            throw e;
        }

    }
}
