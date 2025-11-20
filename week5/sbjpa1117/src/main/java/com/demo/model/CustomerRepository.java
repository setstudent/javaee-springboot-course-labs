package com.demo.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.*;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
	List<Customer> findByAge(int age);
	Customer findByName(String n);
	
	@Query(value = "select * from customers where name = ?1", nativeQuery = true)
    Customer queryByName(String name);

}
