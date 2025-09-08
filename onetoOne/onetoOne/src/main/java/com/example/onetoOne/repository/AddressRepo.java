package com.example.onetoOne.repository;

import com.example.onetoOne.model.AddressModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepo extends JpaRepository <AddressModel,Integer>{
}
