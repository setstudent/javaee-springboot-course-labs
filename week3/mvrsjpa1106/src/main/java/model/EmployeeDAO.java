package model;

import java.util.*;
import javax.persistence.*;

public class EmployeeDAO {
	
	 public List<Employee> getAll(){
	     EntityManager mgr= JPAUtil.createConnection();
	     TypedQuery<Employee>  query=mgr.createNamedQuery("Employee.findAll",Employee.class);
	     List<Employee> data=query.getResultList();
	     data.forEach(e->e.setOffice(null));
	     return data; 
	   }
	
	 public boolean addEmployee(Employee e1) {
		   EntityManager mgr= JPAUtil.createConnection();
		   Employee em1=mgr.find(Employee.class, e1.getEmployeeNumber());
		   if(em1!=null) {
			   System.out.println("Employee key error 重複 "+e1.getEmployeeNumber());
			   return false;
		   }else {
			   mgr.getTransaction().begin();
			   try {
				   mgr.persist(e1);
				   mgr.getTransaction().commit();
				   return true;
			   }catch(Exception ex) {
				   System.out.println(" addEmployee exception  "+ex.getMessage());
			   }
			   return false;
		   }
	   }
}
