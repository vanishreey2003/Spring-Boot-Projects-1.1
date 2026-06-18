package com.example.SpringbootProject1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;

    public List<Employee> getemployeedetails(){
        return employeeRepo.findAll();
    }

    public Employee getemployeedetailsbyid(Long id) {
        return employeeRepo.findById(id).orElse(null);
    }
}
