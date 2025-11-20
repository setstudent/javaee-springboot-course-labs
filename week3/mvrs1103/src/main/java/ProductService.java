import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;


import java.util.*;
import model.*;

@Path("/product")
public class ProductService {
    ProductDAO dao=new ProductDAO();
    
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public Response getAll(){
        	return Response
        			.status(Response.Status.OK)
        			.entity(dao.getAllProducts())
        			.build();
	}
	@GET
	@Path("/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response getById(@PathParam("id")int id){
        Optional<Product> obj= dao.getProductById(id);
        if(obj.isPresent()) {  // obj.isEmpty()
         	return Response
        			.status(Response.Status.OK)
        			.entity(obj.get())
        			.build();
        }else {
         	return Response
        			.status(Response.Status.NOT_FOUND)        			
        			.build();
        }
	}
	
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response addProduct(Product p) {
		Product rs=dao.addProduct(p);
		if(rs!=null) {
			return Response
        			.status(Response.Status.OK)
        			.entity(rs)
        			.build();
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
	public Response updateProduct(@PathParam("id")int id,Product p) {
		 if (dao.updateProduct(id, p)) {
	            return Response.ok(p).build();
	        }
	        return Response.status(Response.Status.BAD_REQUEST).build();

	}
	
	@DELETE
	@Path("/{id}")
	@Produces(MediaType.APPLICATION_JSON)
	public Response deleteProduct(@PathParam("id")int id) {
		Optional<Product> found=dao.getProductById(id);		
		if(found.isPresent()) {
			Product pt=found.get();
			dao.deleteProduct(id);
			return Response
        			.status(Response.Status.OK)
        			.entity(pt)
        			.build();
		}else {
			return Response
        			.status(Response.Status.NOT_FOUND)        			
        			.build();
		}
	}
	
}
