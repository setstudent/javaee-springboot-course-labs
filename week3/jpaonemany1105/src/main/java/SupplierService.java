import java.util.List;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import model.Supplier;
import model.SupplierDAO;

@Path("/supplier")
public class SupplierService {

	 @GET
	 @Produces(MediaType.APPLICATION_JSON)
	 public Response getAll(){
		 SupplierDAO dao=new SupplierDAO();
		 List<Supplier>  data=dao.getAll();
		 data.forEach(s->s.getCoffees().forEach(c->c.setSupplier(null)));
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
	 public Response  addSupplier(Supplier s1) {
		 SupplierDAO dao=new SupplierDAO();
		 boolean flag=dao.addSupplier(s1);
		 if(flag) {
			 return Response
					 .status(Response.Status.OK)
					 .entity(s1).build();
		 }else {
			 return Response
					 .status(Response.Status.BAD_REQUEST)
					 .build();
		 }
	 }
}
