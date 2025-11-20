package com.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.demo.model.User;
import java.util.*;

@Controller
public class UserController {
	
	 @GetMapping(value="/users")
	 public String allUsers(Model model) {
		    User ramesh = new User("ramesh","ramesh@gmail.com", "ADMIN", "M");
	        User admin = new User("admin","admin@gmail.com", "ADMIN", "M");
	        User meena = new User("meena","meena@gmail.com", "USER", "F");
	        List<User> users = new ArrayList<>();
	        users.add(ramesh);
	        users.add(admin);
	        users.add(meena);
	        model.addAttribute("users", users);

		 return "if-unless.html";
	 }
	 @GetMapping("/switchcase")
	    public String user(Model model){
	        //User user = new User("mary","mary@gmail.com", "MANAGER", "M");
	        //model.addAttribute("user", user);
		 User ramesh = new User("ramesh","ramesh@gmail.com", "MANAGER", "M");
	        User admin = new User("admin","admin@gmail.com", "ADMIN", "M");
	        User meena = new User("meena","meena@gmail.com", "GUEST", "F");
	        List<User> users = new ArrayList<>();
	        users.add(ramesh);
	        users.add(admin);
	        users.add(meena);
	        model.addAttribute("users", users);
		 
		 
	        return "switch-case.html";
	    }

}
