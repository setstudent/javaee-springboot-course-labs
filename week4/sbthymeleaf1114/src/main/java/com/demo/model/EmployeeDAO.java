package com.demo.model;

import java.util.*;

import org.springframework.stereotype.Component;

@Component
public class EmployeeDAO {
    static List<Employee> data=new ArrayList<>();
    static {
    	    data.add(new Employee("Mary","Wu","mary@gjun.com"));
    	    data.add(new Employee("Danny","Lee","danny@gjun.com"));
    	    data.add(new Employee("Shirley","Wang","shirley@gjun.com"));
    }
    public List<Employee> getAll(){
    	  return data;
    }
    public boolean addEmployee(Employee e1) {
    	   return data.add(e1);
    }
    
    public boolean updateEmployee(String email,Employee emp) {
    	     Optional<Employee> found= data.stream().filter(e->e.getEmail().equalsIgnoreCase(email)).findAny();
    	     if(found.isEmpty())
    	    	   return false;
    	     else {
    	    	   found.get().setFirstName(emp.getFirstName());
    	    	   found.get().setLastName(emp.getLastName());
    	    	   return true;
    	     }
    }
    
    public boolean deleteEmployee(String email) {
	     Optional<Employee> found= data.stream().filter(e->e.getEmail().equalsIgnoreCase(email)).findAny();
	     if(found.isEmpty())
	    	   return false;
	     else {	    	   
	    	   return data.remove(found.get());
	     }
}
}
