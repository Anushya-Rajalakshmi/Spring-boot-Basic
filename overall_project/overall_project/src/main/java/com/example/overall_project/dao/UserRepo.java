package com.example.overall_project.dao;

import com.example.overall_project.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<UserModel,Integer> {

    @Query(nativeQuery = true, value = "SELECT o.total_amount,o.paid_amount,(o.total_amount-o.paid_amount) AS balance" + "FROM OrderModel o" + "WHERE o.userid=:userid")
    List<UserModel> userBalance(@Param("userid") int userid);

    List<UserModel> findByStatus(String status);
}
