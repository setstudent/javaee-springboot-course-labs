package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.*;

import java.util.*;

@RestController
public class UserController {
	
	@Autowired
	UserRepository userRepo;
	
    @GetMapping(value="/users")
    public ResponseEntity<List<User>> getAll(){
    	      List<User> data=  userRepo.findAll();
    	      if(data!=null && data.size()>0)
    	    	     return ResponseEntity.ok(data);
    	      else
    	    	     return ResponseEntity.noContent().build();
    }
    
    @GetMapping(value="/users/{id}")
    public ResponseEntity<User> findById(@PathVariable("id")int id){
    	      Optional<User> data=  userRepo.findById(id);
    	      if(data.isPresent())
    	    	     return ResponseEntity.ok(data.get());
    	      else
    	    	     return ResponseEntity.notFound().build();
    }
    
    @PutMapping(value="/users/{id}")
    @Transactional(propagation = Propagation.REQUIRED)
    public ResponseEntity<User> updateById(@PathVariable("id")int id,@RequestBody User u1){
    	      Optional<User> data=  userRepo.findById(id);
    	      if(data.isPresent()) {
    	    	     User ux=data.get();
    	    	     ux.setUserEmail(u1.getUserEmail());
    	    	     ux.setUserName(u1.getUserName());
    	    	     User newUx=userRepo.save(ux);
    	    	     return ResponseEntity.ok(newUx);
    	      }
    	      else
    	    	     return ResponseEntity.notFound().build();
    }
    
    @DeleteMapping(value="/users/{id}")
    @Transactional(propagation = Propagation.REQUIRED)
    public ResponseEntity<User> deleteById(@PathVariable("id")int id){
    	      Optional<User> data=  userRepo.findById(id);
    	      if(data.isPresent()) {
    	    	     User rm=data.get();
    	    	     userRepo.delete(rm);
    	    	     return ResponseEntity.ok(rm);
    	      }
    	      else
    	    	     return ResponseEntity.notFound().build();
    }
    
    @PostMapping(value="/users")
    @Transactional(propagation = Propagation.REQUIRED)
    public ResponseEntity<User> addUser(@RequestBody User u1){
    	    System.out.println("adduser "+u1.toString());
    	    u1=userRepo.save(u1);
    	    return ResponseEntity.ok(u1);
    }
}
