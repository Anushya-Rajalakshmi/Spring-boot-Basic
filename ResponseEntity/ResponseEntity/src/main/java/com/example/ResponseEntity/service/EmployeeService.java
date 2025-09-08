package com.example.ResponseEntity.service;

import com.example.ResponseEntity.dao.EmployeeRepo;
import com.example.ResponseEntity.model.EmployeeModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;

    public List<EmployeeModel> getAllEmp() {
        return employeeRepo.findAll();
    }

    public Optional<EmployeeModel> getById(int empId) {
        return employeeRepo.findById(empId);
    }

    public EmployeeModel createEmp(EmployeeModel emp) {
        return employeeRepo.save(emp);
    }

    public Optional<EmployeeModel> updateEmp(EmployeeModel emp, int empId) {
        EmployeeModel found=employeeRepo.findById(empId).orElse(null);
        if(found==null) return null;
        found.setEmpName(emp.getEmpName());
        found.setRole(emp.getRole());
        found.setMobile(emp.getMobile());

        return Optional.of(employeeRepo.save(found));
    }

    public boolean deleteEmp(int empId) {
        if(employeeRepo.existsById(empId)){
            employeeRepo.deleteById(empId);
            return true;
        }
        return false;
    }
}
