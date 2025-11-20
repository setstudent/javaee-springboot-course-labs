package com.example.sbweb1113.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HelloService {
   
	@GetMapping(value="/hello")	
	public  String hello() {
		return "demo.html";
	}
}
