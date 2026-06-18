package com.example.SpringbootProject1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootProject1Application
/*implements CommandLineRunner */{

	public static void main(String[] args) {
		SpringApplication.run(SpringbootProject1Application.class, args);
	}
//
//    @Autowired
//    EmployeeRepo employeeRepo;
//    @Override
//    public void run(String... args) throws Exception {
//        Employee employee=new Employee();
////        employee.setId(1L);
//        employee.setName("anvi");
//        employee.setDepartment("Marketing");
//        employeeRepo.save(employee);
//
//    }
}
