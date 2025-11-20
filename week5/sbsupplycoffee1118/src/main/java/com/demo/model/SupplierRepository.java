package com.demo.model;

import org.springframework.data.jpa.repository.JpaRepository;
public interface SupplierRepository extends JpaRepository<Supplier, Integer>{
	//public Supplier findBySupId(Integer id);
	Supplier findBySupName(String n);
}

