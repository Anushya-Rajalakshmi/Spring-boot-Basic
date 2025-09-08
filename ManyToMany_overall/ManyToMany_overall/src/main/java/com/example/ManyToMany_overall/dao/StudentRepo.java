package com.example.ManyToMany_overall.dao;

import com.example.ManyToMany_overall.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

    @Query(nativeQuery = true, value = "SELECT * FROM Student s WHERE s.fee>500 ")
    Optional<Object> findByFee_above(@Param("std_id") int stdId);

    List<Student> findByStatus(String pending);
}
