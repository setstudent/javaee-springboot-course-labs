package model;

import javax.persistence.*;
import java.util.*;

public class SupplierDAO {
   public EntityManager createConnection() {
	   try {
	       EntityManagerFactory factory= Persistence.createEntityManagerFactory("mvjpa1104");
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
   public Supplier findById(int id) {
	   String sql="select e from Supplier e where e.supId = :arg1";
	   EntityManager mgr=createConnection();
	   TypedQuery<Supplier> query= mgr.createQuery(sql, Supplier.class);
	   query.setParameter("arg1", id);
	   List<Supplier> data= query.getResultList();
	   if(data.size()>0)
		   return data.get(0);
	   else
		   return null;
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
   
   public boolean updateSupplier(int id,Supplier s1) {
	   EntityManager mgr=createConnection();
	   Supplier found=mgr.find(Supplier.class, id);
	   if(found==null)
		   return false;
	   else {
		   mgr.getTransaction().begin();
		   try {
			   mgr.merge(s1);
			   mgr.getTransaction().commit();			   
		   }catch(Exception ex) {
			   System.out.println("update supplier error "+ex.getMessage());
			   return false;
		   }
		   return true;
	   }
   }
   
   public boolean deleteSupplier(int id) {
	   EntityManager mgr=createConnection();
	   Supplier found=mgr.find(Supplier.class, id);
	   if(found==null)
		   return false;
	   else {
		   mgr.getTransaction().begin();
		   try {
			   mgr.remove(found);
			   mgr.getTransaction().commit();			   
		   }catch(Exception ex) {
			   System.out.println("delete supplier error "+ex.getMessage());
			   return false;
		   }
		   return true;
	   }
   }
   
}
