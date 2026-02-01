package com.example.spring_security.Controller;

import com.example.spring_security.entity.Employee;
import com.example.spring_security.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("employees")
    public String getEmployees(){
        return "List of Employees";
    }

    @GetMapping("/employees/all")
    public List<Employee> getAllEmployees(){
       return service.getAllEmployees();
    }

    @GetMapping("/home")
    public String getHomePage(){
        return "Hello Welcome to home page";
    }
}
