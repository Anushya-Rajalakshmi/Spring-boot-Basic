package com.example.Student_get_post.Service;
import com.example.Student_get_post.Model.StudentModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {


    List<StudentModel> students=new ArrayList<>(
            Arrays.asList(
                    new StudentModel(1,"AA","C"),
                    new StudentModel(2,"BB","C++"),
                    new StudentModel(3,"CC","C#"),
                    new StudentModel(4,"DD","Java")
            )
    );

    public List<StudentModel> getAllStd() {
        return students;
    }

    public StudentModel getStdbyRno(int rollno) {
        int index=0;
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if(students.get(i).getRno()==rollno){
                index=i;
                found = true;
                break;
            }

        }
        if(found){
            return students.get(index);
        }
        else{
            return "no such student";
        }
    }

    public void addStd(StudentModel sm) {
        students.add(sm);
    }

    public String updateStd(StudentModel sm) {
        int index=0;
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if(students.get(i).getRno()==sm.getRno()){
                index=i;
                found = true;
                break;
            }

        }
        if(found){
            return students.set(index,sm);
        }
        else {
            return "no such student";
        }
    }


    public String delStd(int rollno) {
        int index = 0;
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getRno() == rollno) {
                index = i;
                found = true;
                break;
            }

        }
        if (found) {
            students.remove(index);
        }

            return "no such students";
