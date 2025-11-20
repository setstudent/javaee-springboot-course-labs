package model;

import java.util.*;

import javax.persistence.*;

public class EmployeeDAO {

	public EntityManager create() {
		try {
			EntityManagerFactory factory = Persistence.createEntityManagerFactory("mvjqrs1112");
			return factory.createEntityManager();

		} catch (Exception ex) {
			System.out.println("create() error " + ex.getMessage());
		}
		return null;
	}

	public List<Employee> getAllEmployees() {
		List<Employee> data = null;
		EntityManager mgr = create();
		TypedQuery<Employee> query = mgr.createNamedQuery("Employee.findAll", Employee.class);
		data = query.getResultList();
		return data;
	}

	public boolean addEmployee(Employee emp) {
		EntityManager mgr = create();
		mgr.getTransaction().begin();
		try {
			mgr.persist(emp);
			mgr.getTransaction().commit();
			return true;
		} catch (Exception ex) {
			System.out.println("addEmployee error " + ex.getMessage());
		}
		return false;
	}

	public Employee findById(int no) {
		EntityManager mgr = create();
		Employee emp = mgr.find(Employee.class, no);
		return emp;
	}

	public boolean updateEmployee(int empNo, Employee emp) {
		EntityManager mgr = create();
		Employee found = this.findById(empNo);
		if (found == null)
			return false;
		mgr.getTransaction().begin();
		try {
			emp.setEmployeeNumber(empNo);
			mgr.merge(emp);
			mgr.getTransaction().commit();
			return true;
		} catch (Exception ex) {
			System.out.println("Updatemployee error " + ex.getMessage());
		}
		return false;
	}
	public boolean deleteEmployee(int empNo) {
		EntityManager mgr = create();
		Employee found = mgr.find(Employee.class, empNo);;
		if (found == null)
			return false;
		mgr.getTransaction().begin();
		try {
			mgr.remove(found);
			mgr.getTransaction().commit();
			return true;
		} catch (Exception ex) {
			System.out.println("deletemployee error " + ex.getMessage());
		}
		return false;
	}
}
