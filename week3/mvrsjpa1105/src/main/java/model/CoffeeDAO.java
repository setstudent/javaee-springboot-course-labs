package model;

import java.util.*;
import javax.persistence.*;

public class CoffeeDAO {
    
	EntityManager  createConnecion(){
		try {
		   EntityManagerFactory factory=Persistence.createEntityManagerFactory("mvrsjpa1105");
		   return factory.createEntityManager();
		}catch(Exception ex) {
			System.out.println("createConnecion error "+ex.getMessage());
		}
		return null;
	}
	public boolean deleteCoffee(String cofname) {
		EntityManager mgr= createConnecion();
		Coffee cx=mgr.find(Coffee.class, cofname);
		if(cx==null) {
			System.out.println("deleteCoffe can't find Coffee "+cofname);
			return false;
		}else {
			mgr.getTransaction().begin();
			try {
				mgr.remove(cx);
				mgr.getTransaction().commit();
				return true;
			}catch(Exception ex) {
				System.out.println("deleteCoffee 錯誤:"+ex.getMessage());				
			}
			return false;
		}
	}
	public boolean updateCoffee(String cofname,Coffee c1) {
		EntityManager mgr= createConnecion();
		Coffee cx=mgr.find(Coffee.class, cofname);
		if(cx==null) {
			System.out.println("updateCoffe can't find Coffee "+cofname);
			return false;
		}else {
			mgr.getTransaction().begin();
			try {
				mgr.merge(c1);
				mgr.getTransaction().commit();
				return true;
			}catch(Exception ex) {
				System.out.println("updateCoffee 錯誤:"+ex.getMessage());				
			}
			return false;
			
		}
	}
	
	public Coffee findByName(String n) {
		EntityManager mgr= createConnecion();
		Coffee cx=mgr.find(Coffee.class, n);
		return cx;
	}
	public boolean addCoffee(Coffee c1) {
		EntityManager mgr= createConnecion();
		Coffee cx=mgr.find(Coffee.class, c1.getCofName());
		if(cx!=null) {
			System.out.println(c1.getCofName()+" 已經存在不可以新增");
			return false;
		}else {
			mgr.getTransaction().begin();
			try {
				mgr.persist(c1);
				mgr.getTransaction().commit();
				return true;
			}catch(Exception ex) {
				System.out.println(c1.getCofName()+" 新增錯誤:"+ex.getMessage());				
			}
			return false;
		}
	}
	public List<Coffee> getAll(){
		EntityManager mgr= createConnecion();
		if(mgr==null) {
			System.out.println("createConnecion error see createConnecion()");
			return new ArrayList<Coffee>();
		}
		
	   TypedQuery<Coffee> query=	mgr.createNamedQuery("Coffee.findAll", Coffee.class);
	   return query.getResultList();
		
	}
}
