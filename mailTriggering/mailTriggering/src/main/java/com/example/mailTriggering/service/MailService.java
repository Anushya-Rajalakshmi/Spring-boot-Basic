package com.example.mailTriggering.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;
import org.springframework.mail.javamail.JavaMailSender;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendmail(String toMail, String subject , String body){
        SimpleMailMessage msg=new SimpleMailMessage();
        msg.setTo(toMail);
        msg.setSubject(subject);
        msg.setText(body);
        mailSender.send(msg);

        System.out.println("Email sent to"+ toMail);
    }
}
