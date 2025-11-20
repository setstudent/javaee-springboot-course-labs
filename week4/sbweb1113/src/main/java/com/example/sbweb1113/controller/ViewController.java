package com.example.sbweb1113.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.sbweb1113.model.Customer;

import java.util.*;
@Controller
public class ViewController {
      
	@GetMapping(value="/nameview")
    public String home(Model model) {
       model.addAttribute("username", "ben");      
       return "index.html";
    }
	
	@GetMapping(value="/customerview")
    public String vcustomer(Model model) {
	   Map<String,String> data=new HashMap<>();
	   data.put("name","Henrry");
	   data.put("address","Kung Yuan Road");
	   data.put("weight","60");
       model.addAttribute("customer", data);      
       return "viewcustomer.html";
    }
	
	@PostMapping(value="/customerCreate")
    public String addCustomer(@ModelAttribute Customer data, Model model) {	   
       model.addAttribute("customer", data);      
       return "viewcustomer.html";
    }
	@PostMapping(value="/jsoncustomer")
    public String addJsonCustomer(@RequestBody Customer data, Model model) {	   
       model.addAttribute("customer", data);      
       return "viewcustomer.html";
    }
	
	@GetMapping(value="/customerUpdate")
    public String customerUpdate(@RequestParam("id")String name,Model model) {
	   Customer data=new Customer();
	   data.setName(name);
	   data.setAddress("NA");
	   data.setWeight("0");
       model.addAttribute("customer", data);      
       return "customerupdate.html";
    }
	
	
	@GetMapping(value="/customerupdate")
    public String v2customer(Model model) {
	   Customer data=new Customer("Henrry","Fu Yuan Road","50");
       model.addAttribute("customer", data);      
       return "customerupdate.html";
    }
	@GetMapping(value="/customerupdate2")
    public ModelAndView v3customer() {
	   ModelAndView mv=new ModelAndView("customerupdate");	
	   Customer data=new Customer("Danis","Fu Yuan Road","55");
       mv.addObject("customer", data);      
       return mv;
    }
	
	
	@GetMapping(value="/customerlist")
    public String listcustomer(Model model) {
	   List<Customer> data=List.of(
			   new Customer("Alan","Fu Yuan Road","50"),
			   new Customer("White","Lily Road","55"),
			   new Customer("Rose","Flower Road","53"));
	   
       model.addAttribute("customers", data);      
       return "customerlist.html";
    }
}
