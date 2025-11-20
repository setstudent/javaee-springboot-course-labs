package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.*;



import java.util.*;

@RestController
public class MobileController  {
    
	@Autowired
	MobileRepository mobileRepo;
	
	@RequestMapping(value="/mobile", method = RequestMethod.GET )
	public ResponseEntity<List<Mobile>> getAll(){
		List<Mobile>  data=mobileRepo.findAll();
		data.forEach(m-> m.getApps().forEach(a->a.setMobile(null)));
		if(data!=null && data.size()>0)
		     return ResponseEntity.ok(data);
		else
			return ResponseEntity.noContent().build();
	}
	

}
