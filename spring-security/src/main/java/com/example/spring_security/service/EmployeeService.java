package com.example.spring_security.service;

import com.example.spring_security.entity.Employee;
import com.example.spring_security.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    //get all employees
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }
}
