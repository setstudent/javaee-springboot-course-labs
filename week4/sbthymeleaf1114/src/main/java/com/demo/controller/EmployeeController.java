package com.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.demo.model.Employee;

import java.util.*;

@Controller
public class EmployeeController {
	
    @GetMapping(value="/employees")
    public String showEmployees(Model model) {
    	List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Ramesh", "Fadatare", "ramesh@gmail.com"));
        employees.add(new Employee("John", "Cena", "john@gmail.com"));
        employees.add(new Employee("Tom", "Cruise", "tom@gmail.com"));
        employees.add(new Employee("Tony", "Stark", "tony@gmail.com"));
        
        model.addAttribute("employees", employees);
    
    	
    	    return "iteration.html";
    }
}
