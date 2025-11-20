import javax.ws.rs.*;
import javax.ws.rs.Path;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import model.*;
import java.util.*;
@Path("/coffee")
public class CoffeeService {
     
	@GET
    @Produces(MediaType.APPLICATION_JSON)
	public Response getAll() {
		CoffeeDAO dao=new CoffeeDAO();
		List<Coffee> data=dao.getAll();
		if(data.size()==0) {
			return Response
					.status(Response.Status.NO_CONTENT).build();
		}else {
			return Response
					.status(Response.Status.OK)
					.entity(data)
					.build();
		}
	}
	 @POST
	 @Consumes(MediaType.APPLICATION_JSON)
	 @Produces(MediaType.APPLICATION_JSON)
	 public Response addCoffee(Coffee c1) {
		 CoffeeDAO dao=new CoffeeDAO();
		 boolean flag=dao.addCoffee(c1);
		 
		 if(flag) {
			 return Response
						.status(Response.Status.OK)
						.entity(c1)
						.build();
				
			}else {
				return Response
						.status(Response.Status.BAD_REQUEST).build();
			}
	 }
	 
	 @DELETE
	 @Path("/{name}")	
	 @Produces(MediaType.APPLICATION_JSON)
	 public Response deleteCoffee(@PathParam("name") String n) {
		 CoffeeDAO dao=new CoffeeDAO();
		 Coffee c1=dao.findByName(n);
		 boolean flag=dao.deleteCoffee(n);		 
		 if(flag) {
			 return Response
						.status(Response.Status.OK)
						.entity(c1)
						.build();
				
			}else {
				return Response
						.status(Response.Status.NOT_MODIFIED)
						.build();
			}
	 }
	 
	 @PUT
	 @Path("/{name}")
	 @Consumes(MediaType.APPLICATION_JSON)
	 @Produces(MediaType.APPLICATION_JSON)
	 public Response updateCoffee(@PathParam("name") String n,Coffee c1) {
		 CoffeeDAO dao=new CoffeeDAO();
		 boolean flag=dao.updateCoffee(n,c1);
		 
		 if(flag) {
			 return Response
						.status(Response.Status.OK)
						.entity(c1)
						.build();
				
			}else {
				return Response
						.status(Response.Status.NOT_MODIFIED)
						.build();
			}
	 }
	 
	 @GET
	 @Path("/{name}")
	 @Produces(MediaType.APPLICATION_JSON)
	 public Response find(@PathParam("name") String n) {
		 CoffeeDAO dao=new CoffeeDAO();
		 Coffee c1=dao.findByName(n);
		 
		 if(c1!=null) {
			 return Response
						.status(Response.Status.OK)
						.entity(c1)
						.build();
				
			}else {
				return Response
						.status(Response.Status.NOT_FOUND)
						.build();
			}
	 }
	 
}
