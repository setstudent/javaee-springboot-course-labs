package model;

import javax.persistence.*;
import java.util.*;

public class JPAUtil {
	public static EntityManager createConnection() {
		try {
			EntityManagerFactory factory = Persistence.createEntityManagerFactory("mvrsjpa1106");
			return factory.createEntityManager();
		} catch (Exception ex) {
			System.out.println("createConnection error " + ex.getMessage());
		}
		System.out.println("createConnection error ");
		return null;
	}

	public static void addOneMany(Office oc1, List<Employee> data) {
		EmployeeDAO edao = new EmployeeDAO();
		OfficeDAO odao = new OfficeDAO();
		EntityManager mgr = createConnection();
		mgr.getTransaction().begin();
		try {
			odao.addOffice(oc1);
			data.forEach(e -> edao.addEmployee(e));
			mgr.getTransaction().commit();
		} catch (Exception ex) {
			mgr.getTransaction().rollback();
			System.out.println("addOneMany error " + ex.getMessage());
		}
	}
}
