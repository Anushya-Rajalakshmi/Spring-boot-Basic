package com.example.ManyToMany_overall.service;

import com.example.ManyToMany_overall.dao.StudentRepo;
import com.example.ManyToMany_overall.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public List<Student> getAllStd() {
        return studentRepo.findAll();
    }

    public Optional<Object> getStdById(int stdId) {
        return Optional.of(studentRepo.findById(stdId));
    }

    public Student createStd(Student student) {
        return studentRepo.save(student);
    }

    public Optional<Object> updateEmp(Student student, int stdId) {
        Student found= studentRepo.findById(stdId).orElse(null);
        if(found==null) return null;
        found.setStd_name(student.getStd_name());
        found.setFee(student.getFee());
        found.setCourse(student.getCourse());
        found.setCourses(student.getCourses());
        return Optional.of(studentRepo.save(found));
    }

    public boolean deletestd(int stdId) {
        if(studentRepo.existsById(stdId)){
            studentRepo.deleteById(stdId);
            return true;
        }
        return false;
    }

    public Optional<Object> getStdByFee(int stdId) {
        return studentRepo.findByFee_above(stdId);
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
