package com.example.sbweb1113.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.example.sbweb1113.model.Customer;

@RestController
public class RestViewController {
    
	@GetMapping(value="/rs_customer")
    public Customer rs() {
    	   return new Customer("John","Taipei","60");
    }
	
	@GetMapping(value="/rs_customerupdate")
    public ModelAndView vcustomer() {
	   ModelAndView mv=new ModelAndView("customerupdate");	
	   Customer data=new Customer("Danis","RestContrller Road","0");
       mv.addObject("customer", data);      
       return mv;
    }
}
