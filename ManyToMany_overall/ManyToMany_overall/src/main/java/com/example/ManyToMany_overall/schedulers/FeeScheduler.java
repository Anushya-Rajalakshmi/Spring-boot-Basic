package com.example.ManyToMany_overall.schedulers;

import com.example.ManyToMany_overall.dao.StudentRepo;
import com.example.ManyToMany_overall.model.Student;
import com.example.ManyToMany_overall.service.StudentService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FeeScheduler {

    @Autowired
    StudentService studentService;

    @Autowired
    StudentRepo studentRepo;

    @Transactional(rollbackOn = Exception.class)
    @Scheduled(cron = "0 0/2 * * * ?")
    public void sendMail(){
        try {
            List<Student> students = studentRepo.findByStatus("pending");
            students.forEach(s -> {
                studentService.sendMail(
                        "anushyamaharaja158@gmail.com",
                        s.getEmail(),
                        "Reminder for fee pending",
                        "Pay remaining amount"
                );
                s.setStatus("reminder_sent");
                studentRepo.save(s);
            });


        }
        catch (Exception e){
            System.out.println(e);
            throw e;
        }
    }
}
