import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import java.util.*;
import model.*;

@Path("/suppliers")
public class SupplierService {
    
	 @GET
	 @Produces(MediaType.APPLICATION_JSON)
	 public List<Supplier> getAll(){
		 SupplierDAO dao=new SupplierDAO();
		 return dao.getAll();
	 }
	 
	 @GET
	 @Path("/{id}")
	 @Produces(MediaType.APPLICATION_JSON)
	 public Response findById(@PathParam("id")int id) {
		 SupplierDAO dao=new SupplierDAO();
		 Supplier s1=dao.findById(id);
		 if(s1!=null) {
			 return Response
					 .status(Response.Status.OK)
					 .entity(s1).build();
		 }else {
			 return Response
					 .status(Response.Status.NOT_FOUND)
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
	 
	 @PUT
	 @Path("/{id}")
	 @Consumes(MediaType.APPLICATION_JSON)
	 @Produces(MediaType.APPLICATION_JSON)
	 public Response  updateSupplier(@PathParam("id")int id,Supplier s1) {
		 SupplierDAO dao=new SupplierDAO();
		 boolean flag=dao.updateSupplier(id,s1);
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
	 
	 @DELETE
	 @Path("/delete/{id}")	 
	 @Produces(MediaType.APPLICATION_JSON)
	 public Response deleteById(@PathParam("id")int id) {
		 SupplierDAO dao=new SupplierDAO();
		 Supplier s1=dao.findById(id);
		 boolean flag=dao.deleteSupplier(id);
		 if(flag==true) {
			 return Response
					 .status(Response.Status.OK)
					 .entity(s1).build();
		 }else {
			 return Response
					 .status(Response.Status.NOT_FOUND)
					 .build();
		 }
		 
	 }
}
