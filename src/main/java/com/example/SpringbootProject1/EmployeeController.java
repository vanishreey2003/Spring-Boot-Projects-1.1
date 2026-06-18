package com.example.SpringbootProject1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/fetch")
    public List<Employee> getemployeedetails(){
        return employeeService.getemployeedetails();
    }
    @GetMapping("/fetch/{id}")
    public Employee getemployeedetailsbyid(@PathVariable Long id){
        return employeeService.getemployeedetailsbyid(id);
    }
}
