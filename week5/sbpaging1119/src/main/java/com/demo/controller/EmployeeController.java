package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.*;

import java.util.*;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeDAO service;
	
	@GetMapping("/api/employees/page")
    public ResponseEntity<List<Employee>> getAllEmployees(
                        @RequestParam(defaultValue = "0") Integer pageNo,
                        @RequestParam(defaultValue = "5") Integer pageSize,
                        @RequestParam(defaultValue = "employeeNumber") String sortBy)
    {
    	    System.out.println("pageNo:"+pageNo);
    	    System.out.println("pageSize:"+pageSize);
        List<Employee> list = service.getAllEmployees(pageNo, pageSize, sortBy);
 
        return ResponseEntity.ok(list);
    }
   
	 @PostMapping("/api/employees")
	 public ResponseEntity<Employee> createOrUpdateEmployee(@RequestBody Employee employee)
	 {
	        Employee updated = service.createOrUpdateEmployee(employee);
	        return new ResponseEntity<Employee>(updated, new HttpHeaders(), HttpStatus.OK);
	 }    

}
