package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.*;

import java.util.*;

@RestController
public class SupplierController {
	
	@Autowired
	SupplierRepository supRepository;
	
	@GetMapping(value={"/supplierRetrieveAll","/suppliers"})
	public  List<Supplier> supList(){
		// @ResponseBody  return JSON
		List<Supplier> data=supRepository.findAll();
		data.forEach(s-> s.getCoffees().forEach(c-> c.setSupplier(null)));
		return data;
		
	}

	@PostMapping("/saveSupplier")
	@Transactional(propagation = Propagation.REQUIRED)
	public String saveSupplier(@RequestBody Supplier sup) {		
		supRepository.save(sup);
		System.out.println("save:"+sup);
		return "redirect:/supplierRetrieveAll";
	}
	
	@PutMapping("/updateSupplier/{sid}")
	@Transactional(propagation = Propagation.REQUIRED)
	public String updateSupplier(@PathVariable("sid")int sid, @RequestBody Supplier sup) {
		Optional<Supplier> sobj= supRepository.findById(sid);
		if(sobj.isPresent()) {
			Supplier updateObj=sobj.get();
			updateObj.setCity(sup.getCity());
			updateObj.setState(sup.getState());
			updateObj.setStreet(sup.getStreet());
			updateObj.setZip(sup.getZip());
			updateObj.setSupName(sup.getSupName());
		    supRepository.save(updateObj);
		    System.out.println("update:"+sup);
			return "redirect:/suppliers/supplierRetrieveAll";
		}else {
			return sid+ "not found";
		}
		
	}
	
	@GetMapping(value="/find/{name}")
	public  ResponseEntity<Supplier> findByName(@PathVariable("name")String supName){
		Supplier data=supRepository.findBySupName(supName);
		if(data!=null)		
		  return ResponseEntity.ok(data);
		else
		  return ResponseEntity.notFound().build();
	}



}
