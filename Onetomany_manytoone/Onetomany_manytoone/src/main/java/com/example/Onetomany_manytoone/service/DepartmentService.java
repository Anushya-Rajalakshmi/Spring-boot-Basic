package com.example.Onetomany_manytoone.service;

import com.example.Onetomany_manytoone.dao.DepartmentRepo;
import com.example.Onetomany_manytoone.model.Department;
import com.example.Onetomany_manytoone.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    @Autowired
    DepartmentRepo dr;

    public Department createDept(Department d) {
        for(Employee emp: d.getEmps()){
            emp.setDept(d);
        }
        return dr.save(d);
    }

    public List<Department> getAllDept() {
        return dr.findAll();
    }

    public Optional<Department> getById(Long dId) {
        return dr.findById(dId);
    }

    public void delDept(Long id) {
        dr.deleteById(id);
    }

    public Department updateDept(Department d, Long dId) {
        Department found=dr.findById(dId).orElse(null);
        if(found==null) return null;
        found.setDname(d.getDname());
        found.setEmps(d.getEmps());

        return dr.save(found);
    }
}
