package com.example.Student_crud.Service;

import com.example.Student_crud.Model.StudentModel;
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
        for (int i = 0; i < students.size(); i++) {
            if(students.get(i).getRno()==rollno){
                index=i;
            }

        }
        return students.get(index);
    }

    public void addStd(StudentModel sm) {
        students.add(sm);
    }
}
