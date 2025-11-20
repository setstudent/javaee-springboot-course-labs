package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.*;

@RestController
@EnableJpaAuditing
public class CustomerController {
	
	@Autowired
	CustomerRepository customerRepo;
	
    @GetMapping("/customer/create")
    public ResponseEntity<Customer> gererate(){
    	    Customer c1=new Customer();
    	    c1.setName("Jane");
    	    c1.setAge(25);
    	    c1.setCreateBy("Alan");
    	    //c1.setCreateDt(new java.util.Date());
    	    customerRepo.save(c1);
    	    return ResponseEntity.ok(c1);
    }
    
    @GetMapping("/customer/{age}")
    public ResponseEntity<List<Customer>> findByAge(@PathVariable("age")int age){    	  
    	    List<Customer> data=customerRepo.findByAge(age);
    	    return ResponseEntity.ok(data);
    }
}



deleteCustomer

mvwebjpa1117

