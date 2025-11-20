package com.demo.model;

public interface CustomerDAO {
	
  	    Customer saveCustomer(Customer customer);	    
  	    Customer delCustomerById(Long id);	    
	    void delAll();	    
	    Customer findOneById(Long id);	    
	    Customer findByName(String name);
	    Customer queryByName(String name);
        Customer updateCustomer(Long id,Customer c);
}
