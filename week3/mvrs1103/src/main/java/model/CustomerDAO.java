package model;

import java.util.ArrayList;
import java.util.List;
public class CustomerDAO {
    private List<Customer> customerList = new ArrayList<>();
    private static CustomerDAO ourInstance = new CustomerDAO();
    public static CustomerDAO getInstance() {
        return ourInstance;
    }
    public String addCustomer(String name,String address,String phoneNumber){
    	  Customer c1=new Customer();
    	  c1.setName(name);
    	  c1.setAddress(address);
    	  c1.setPhoneNumber(phoneNumber);
    	  return this.addCustomer(c1);
    }
    
    public String addCustomer(Customer customer) {    	
    	String newId="1";
    if(customerList.size()==0) {
    	     newId="1";
    }else {
    	  String maxId=customerList.stream().max((c1,c2)-> c1.getId().compareTo(c2.getId())).get().getId();
    	  newId=Integer.parseInt(maxId)+1+"";
    }
        customer.setId(newId);
        customerList.add(customer);
        System.out.println("Post Customer:"+customer);
        return newId;
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }
    public Customer getCustomerById(String id) {
       return customerList.stream().filter(c1->c1.getId().equals(id)).findAny().orElse(null);
    }
}

