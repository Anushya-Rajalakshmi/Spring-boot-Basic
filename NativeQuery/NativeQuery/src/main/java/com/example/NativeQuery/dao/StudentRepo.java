package com.example.NativeQuery.dao;

import com.example.NativeQuery.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

    @Query(nativeQuery = true,
            value="Select * from Student where gender=:gender AND tech=:tech"
    )
    List<Student> findByGenderAndTech(@Param("gender") String gender,@Param("tech") String tech);
}
