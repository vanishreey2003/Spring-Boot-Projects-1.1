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
    public Employee insertdata(Employee student) {
        return employeeRepo.save(student);
    }

    public Employee updatedata(Long id, Employee student1) {
        Employee r=employeeRepo.findById(id).orElse(null);
        r.setName(student1.getName());
        r.setDepartment(student1.getDepartment());
        return employeeRepo.save(r);
    }

    public String deletedata(Long id) {
        employeeRepo.deleteById(id);
        return "data deleted successfully";



    }
}
