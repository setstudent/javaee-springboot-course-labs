package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.*;

@RestController
public class CustomerAPI {
	
    @Autowired
    CustomerDAOImpl dao;
	
   @PostMapping("/api/addCustomer")
   public ResponseEntity<Customer> addCustomer(@RequestBody Customer c){
	   Customer c2=dao.saveCustomer(c);
	   if(c2!=null)
	      return ResponseEntity.ok(c2);
	   else
		  return ResponseEntity.noContent().build();  
   }
   @PutMapping("/api/updateCustomer/{id}")
   public ResponseEntity<Customer> updateCustomer(@PathVariable("id")Long id ,@RequestBody Customer c){
	   Customer c2=dao.updateCustomer(id, c);
	   if(c2!=null)
	      return ResponseEntity.ok(c2);
	   else
		  return ResponseEntity.noContent().build();  
   }
   
   @DeleteMapping("/api/deleteCustomer/{id}")
   public ResponseEntity<Customer> deleteCustomer(@PathVariable("id")Long id){
	   Customer c2=dao.delCustomerById(id);
	   if(c2!=null)
	      return ResponseEntity.ok(c2);
	   else
		  return ResponseEntity.noContent().build();  
   }
   
}
