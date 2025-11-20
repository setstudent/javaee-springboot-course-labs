package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.demo.model.Employee;
import com.demo.model.EmployeeDAO;

@Controller
public class EmployeeUIController {
	@Autowired
	EmployeeDAO service;
	
	@GetMapping("/employees/page")
    public ModelAndView getAllEmployees(
                        @RequestParam(defaultValue = "0") Integer pageNo,
                        @RequestParam(defaultValue = "5") Integer pageSize,
                        @RequestParam(defaultValue = "employeeNumber") String sortBy,
                        Model model)
    {
    	    System.out.println("pageNo:"+pageNo);
    	    System.out.println("pageSize:"+pageSize);
        List<Employee> list = service.getAllEmployees(pageNo, pageSize, sortBy);
        model.addAttribute("employees", list);
        return new ModelAndView("list-employees");
    }
	@GetMapping("/edit/{no}")
	public ModelAndView findByNo(@PathVariable("no")Integer no,Model model)
	{
		Employee emp=service.findByEmployeeNumber(no);
		if(emp!=null) {
			model.addAttribute("employee", emp);
			return new ModelAndView("add-edit-employee");
		}else {
			return new ModelAndView("add-edit-employee");
		}
	}
}
