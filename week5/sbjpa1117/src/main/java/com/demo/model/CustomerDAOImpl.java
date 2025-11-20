package com.demo.model;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CustomerDAOImpl implements CustomerDAO {
	
    @Autowired
	CustomerRepository repos;
	
	@Override
	public Customer saveCustomer(Customer customer) {
		// TODO Auto-generated method stub
		try {
		  Customer newCustomer=repos.save(customer);
		  return newCustomer;
		}catch(Exception ex) {
			System.out.println("saveCustomer error "+ex.getMessage());
		}
		return null;
	}

	@Override
	public Customer delCustomerById(Long id) {
		// TODO Auto-generated method stub
		Optional<Customer> found=repos.findById(id);
		if(found.isPresent()) {
			Customer c1=found.get();
		    repos.deleteById(id);
		    return c1;
		}else {
			return null;
		}
	}

	@Override
	public void delAll() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Customer findOneById(Long id) {
		// TODO Auto-generated method stub
		Optional<Customer> found=repos.findById(id);
		if(found.isEmpty())
		    return null;
		else
			return found.get();
	}

	@Override
	public Customer findByName(String name) {
		// TODO Auto-generated method stub
		Customer c=repos.findByName(name);
		return c;
	}

	@Override
	public Customer queryByName(String name) {
		// TODO Auto-generated method stub
		Customer c=repos.queryByName(name);
		return c;
	}

	@Override
	public Customer updateCustomer(Long id, Customer c) {
		// TODO Auto-generated method stub
		Optional<Customer> found=repos.findById(id);
		if(found.isPresent()) {
			Customer x=found.get();
			x.setName(c.getName());
			x.setAge(c.getAge());
			x.setModifyBy(c.getModifyBy());
			x.setCreateBy(c.getCreateBy());
		    repos.save(x);
		    return x;
		}else {
			return null;
		}
	}

}
