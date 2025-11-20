import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import model.*;
import java.util.*;

@Path("/office")
public class OfficeService {
    
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAll() {
        OfficeDAO dao=new OfficeDAO();
        List<Office> data=dao.getAll();
        if(data.size()>0) {
        	  return Response
        			  .status(Response.Status.OK)
        			  .entity(data)
        			  .build();
        }else {
        	return Response
      			  .status(Response.Status.NO_CONTENT)      			  
      			  .build();
        }
	}
	
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response addOffice(Office o1) {
		OfficeDAO dao=new OfficeDAO();
		boolean flag=dao.addOffice(o1);
		 if(flag) {
       	  return Response
       			  .status(Response.Status.OK)
       			  .entity(o1)
       			  .build();
       }else {
       	return Response
     			  .status(Response.Status.BAD_REQUEST)
     			  .entity("addOffice data error")
     			  .build();
       }
	}
	
	@POST
	@Path("/officeemployee")
	@Consumes(MediaType.APPLICATION_JSON)
	public Response getJSON(Office o1) {
		List<Employee> emps= o1.getEmployees();
		//emps.forEach(e->e.setOffice(null));
		//System.out.println("office data:"+o1.toString());
		//System.out.println("employees :"+emps.toString());
		o1.setEmployees(null);
		JPAUtil.addOneMany(o1, emps);
		return Response
				.status(Response.Status.OK).build();
	}
	
	
}
