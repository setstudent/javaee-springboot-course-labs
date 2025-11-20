package model;

import java.util.*;
import javax.persistence.*;

public class SupplierDAO {
	
	public EntityManager createConnection() {
		   try {
		       EntityManagerFactory factory= Persistence.createEntityManagerFactory("jpaonemany1105");
		       EntityManager mgr=factory.createEntityManager();
		   return mgr;
		   }catch(Exception ex) {
			   System.out.println("connection error "+ex.getMessage());
		   }
		   return null;
	   }
	   public List<Supplier> getAll(){
		   EntityManager mgr=createConnection();
		   TypedQuery<Supplier> query= mgr.createNamedQuery("Supplier.findAll", Supplier.class);
		   return query.getResultList();
	   }
	   
	   public boolean addSupplier(Supplier s1) {
		   EntityManager mgr=createConnection();
		   mgr.getTransaction().begin();
		   try {
			   mgr.persist(s1);
			   mgr.getTransaction().commit();
			   return true;
		   }catch(Exception ex) {
			   System.out.println("add supplier error "+ex.getMessage());
		   }
		   return false;
	   }
	   
	
}
