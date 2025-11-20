import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import model.*;
import java.util.*;

@Path("/item")
public class ItemService {
	@GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Item> getItems() {
		 ItemDAO dao=ItemDAO.getInstance();
        return dao.getItemList();
    }

    @PUT
    @Path("/{sku}/{name}/{price}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response addItem(@PathParam("sku")String sku,@PathParam("name")String name,@PathParam("price")double price) {
        ItemDAO dao=ItemDAO.getInstance();
        boolean flag=dao.createItem(sku, name, price);
        if(flag) {
        	  Item i=new Item(sku,name,price);
        	  return Response
        	  .status(Response.Status.CREATED)
        	  .entity(i)
        	  .type(MediaType.APPLICATION_JSON)
        	  .build();
        }else {
        	 return Response
       	  .status(Response.Status.NO_CONTENT)
       	  .build();
        }
        
    }
    
    @PUT
    @Path("/{sku}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateItem(@PathParam("sku")String sku,Item item) {
        ItemDAO dao=ItemDAO.getInstance();
        boolean flag=dao.updateItem(sku, item);
        if(flag) {        	  
        	  return Response
        	  .status(Response.Status.CREATED)
        	  .entity(item)
        	  .type(MediaType.APPLICATION_JSON)
        	  .build();
        }else {
        	 return Response
       	  .status(Response.Status.NOT_MODIFIED)  //304
       	  .build();
        }
        
    }
    
    @DELETE
    @Path("/{sku}")   
    @Produces(MediaType.TEXT_PLAIN)
    public Response deleteItem(@PathParam("sku")String sku) {
        ItemDAO dao=ItemDAO.getInstance();
        boolean flag=dao.deleteItem(sku);
        if(flag) {        	  
        	  return Response
        	  .status(Response.Status.OK)
        	  .entity(sku)
        	  .type(MediaType.TEXT_PLAIN)
        	  .build();
        }else {
        	 return Response
       	  .status(Response.Status.NO_CONTENT)  
       	  .build();
        }
        
    }
    
}
