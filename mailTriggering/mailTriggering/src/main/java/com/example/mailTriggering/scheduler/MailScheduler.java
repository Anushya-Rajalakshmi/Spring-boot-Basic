package com.example.mailTriggering.scheduler;


import com.example.mailTriggering.service.MailService;
//import org.hibernate.annotations.Collate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MailScheduler {

    @Autowired
    MailService mailService;

    @Scheduled(cron = "0 22 10 12 8 ?")
    public void sendScheduledMail(){
        mailService.sendmail(
                "a",
                "Hello",
                "Good Morning"
        );
    }
}
