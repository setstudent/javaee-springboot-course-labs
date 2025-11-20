package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.*;
import java.util.*;

@RestController
public class RestEmployeeController {
     
	@Autowired
	EmployeeDAO empDao;
	  
	@GetMapping("/rs_employees")
	public List<Employee> getAllEmployees(){
		return empDao.getAll();
	}
	
	@GetMapping("/rs_employee/{firstname}")
	public ResponseEntity<Employee> findByName(@PathVariable("firstname") String name) {
		Optional<Employee> found=empDao.getAll().stream().filter(e->e.getFirstName().equalsIgnoreCase(name)).findAny();
		if(found.isPresent()) {
			return ResponseEntity.ok(found.get());
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping(value = "/rs_employee/addjson")
	  public ResponseEntity<Employee> addJsonEmployee(@RequestBody Employee employee) {
		boolean flag=empDao.addEmployee(employee);
		if(flag) {
		   return ResponseEntity.ok(employee);	
		}else {
			return ResponseEntity.noContent().build();
		}
	    
	  }
	@PostMapping(value = "/rs_employee/addform")
	  public ResponseEntity<Employee> addFormEmployee(@ModelAttribute Employee employee) {
		boolean flag=empDao.addEmployee(employee);
		if(flag) {
		   return ResponseEntity.ok(employee);	
		}else {
			return ResponseEntity.noContent().build();
		}
	    
	  }
	
	 @PutMapping(value="/rs_employee/{email}")
	  public ResponseEntity<Employee> editOneEmployee(@PathVariable("email") String email, @RequestBody Employee employee) {
		 boolean flag=empDao.updateEmployee(email,employee);
			if(flag) {
			   return ResponseEntity.ok(employee);	
			}else {
				return ResponseEntity.noContent().build();
			}
	  }

	 @DeleteMapping(value="/rs_employee/{email}")
	  public ResponseEntity<String> deleteEmployee(@PathVariable("email") String email) {
		 boolean flag=empDao.deleteEmployee(email);
			if(flag) {
			   return ResponseEntity.ok(email);	
			}else {
				return ResponseEntity.noContent().build();
			}
	  }
	
}
