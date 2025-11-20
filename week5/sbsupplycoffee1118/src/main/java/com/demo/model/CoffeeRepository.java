package com.demo.model;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
public interface CoffeeRepository extends JpaRepository<Coffee, String>{
	//public List<Coffee> findBySupplier(Supplier sup);	
    //public Coffee findByCofName(String name);
}


