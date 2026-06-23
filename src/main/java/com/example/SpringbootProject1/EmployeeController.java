package com.example.SpringbootProject1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    @PostMapping("/insert")
    public Employee insertdata(@RequestBody Employee student){
        return employeeService.insertdata(student);
    }
    @PutMapping("/update/{id}")
    public Employee updatedata(@PathVariable Long id,@RequestBody Employee student1){
        return employeeService.updatedata(id,student1);
    }
    @DeleteMapping("/delete/{id}")
    public String deletedata(@PathVariable Long id){
        return employeeService.deletedata(id);

    }

}
