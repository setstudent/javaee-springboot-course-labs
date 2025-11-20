package model;

import java.util.*;
import javax.persistence.*;

public class OfficeDAO {
	
   public List<Office> getAll(){
     EntityManager mgr= JPAUtil.createConnection();
     TypedQuery<Office>  query=mgr.createNamedQuery("Office.findAll",Office.class);
     List<Office> data=query.getResultList();
     data.forEach(o-> o.getEmployees().forEach(e->e.setOffice(null)));
     return data; 
   }
   
   public boolean addOffice(Office o1) {
	   EntityManager mgr= JPAUtil.createConnection();
	   Office oc1=mgr.find(Office.class, o1.getOfficeCode());
	   if(oc1!=null) {
		   System.out.println("Office key error 重複 "+o1.getOfficeCode());
		   return false;
	   }else {
		   mgr.getTransaction().begin();
		   try {
			   mgr.persist(o1);
			   mgr.getTransaction().commit();
			   return true;
		   }catch(Exception ex) {
			   System.out.println(" addOffice exception  "+ex.getMessage());
		   }
		   return false;
	   }
   }
}
