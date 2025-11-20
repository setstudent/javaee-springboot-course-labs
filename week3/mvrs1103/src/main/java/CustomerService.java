import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

import model.*;
import java.util.*;

@Path("/customer")
public class CustomerService {
	 private CustomerDAO dataService = CustomerDAO.getInstance();
     
	 @GET
     @Produces(MediaType.APPLICATION_JSON)
     public List<Customer> getCustomers() {
	        return dataService.getCustomerList();
    }

	 @GET
	 @Path("/{cid}")
     @Produces(MediaType.APPLICATION_JSON)
     public Customer getCustomersById(@PathParam("cid") String id) {
	        return dataService.getCustomerById(id);
    }
	 @POST
	 @Consumes(MediaType.APPLICATION_JSON)
	 @Produces(MediaType.TEXT_PLAIN)
	 public String createCustomer(Customer newCustomer) {
	        return dataService.addCustomer(newCustomer);
     }
	 
	 @POST
	 @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
	 @Produces(MediaType.TEXT_PLAIN)
	 public String createCustomer(@FormParam("name") String name,
	                     @FormParam("address") String address,
	                     @FormParam("phone-number") String phoneNumber) {
	         return dataService.addCustomer(name, address, phoneNumber);
	 }


}
