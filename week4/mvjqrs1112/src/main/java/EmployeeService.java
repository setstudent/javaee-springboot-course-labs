import javax.ws.rs.*;
import javax.ws.rs.core.*;

import java.util.*;
import model.*;

@Path("/employees")
public class EmployeeService {
	
	@DELETE
	@Path("/{empNo}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response deleteById(@PathParam("empNo")int empNo) {
		EmployeeDAO dao=new EmployeeDAO();
		Employee emp=dao.findById(empNo);
		boolean found=dao.deleteEmployee(empNo);
		if(!found) {
			 return Response
	    		      .status(Response.Status.NOT_FOUND)  // statusCode 404	    		     
	    		      .build();
		}else {
			return Response
	    		      .status(Response.Status.OK)
	    		      .entity(emp)
	    		      .build();
		}
	}
	
	@PUT
	@Path("/{empNo}")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response updateEmployee(@PathParam("empNo")int empNo,Employee emp) {
		EmployeeDAO dao=new EmployeeDAO();
		boolean found=dao.updateEmployee(empNo, emp);
		if(!found) {
			 return Response
	    		      .status(Response.Status.NOT_FOUND)  // statusCode 404	    		     
	    		      .build();
		}else {
			return Response
	    		      .status(Response.Status.OK)
	    		      .entity(emp)
	    		      .build();
		}
	}
	
	@GET
	@Path("/{empNo}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response findById(@PathParam("empNo")int empNo) {
		EmployeeDAO dao=new EmployeeDAO();
		Employee emp=dao.findById(empNo);
		if(emp==null) {
			 return Response
	    		      .status(Response.Status.NOT_FOUND)  // statusCode 404	    		     
	    		      .build();
		}else {
			return Response
	    		      .status(Response.Status.OK)
	    		      .entity(emp)
	    		      .build();
		}
	}
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAll() {
       EmployeeDAO dao=new EmployeeDAO();
       List<Employee> data=dao.getAllEmployees();
       if(data!=null && data.size()>0) {
    	      return Response
    	    		      .status(Response.Status.OK)
    	    		      .entity(data)
    	    		      .build();
       }else {
    	       return Response
	    		      .status(Response.Status.NO_CONTENT)  // statusCode 204	    		     
	    		      .build();
       }
	}
	
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response addEmployee(Employee emp) {
		 EmployeeDAO dao=new EmployeeDAO();
		 boolean flag=dao.addEmployee(emp);
		 if(flag) {
   	      return Response
   	    		      .status(Response.Status.OK)
   	    		      .entity(emp)
   	    		      .build();
      }else {
   	       return Response
	    		      .status(Response.Status.NOT_MODIFIED)  // statusCode 304	    		     
	    		      .build();
      } 
	}
}
