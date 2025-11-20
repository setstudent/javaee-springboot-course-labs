import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import model.Customer;

@Path("/types")
public class MyResponse {
     
	@GET
	@Path("/ok")
	public Response getOK() {
		
		String mssage="this is ok message";
		return Response
				.status(Response.Status.OK)  // Status.OK -> 200
				.entity(mssage)
				.build();
	}
	
	@GET
	@Path("/error")
	public Response getError() {
		String message = "There was an internal server error";

	    return Response
	      .status(Response.Status.INTERNAL_SERVER_ERROR) // 500
	      .entity(message)
	      .build();

	}
	@GET
	@Path("/notfound")
	public Response getNotFound() {
		String message = "There was page is not found";

	    return Response
	      .status(Response.Status.NOT_FOUND) // 404
	      .entity(message)
	      .build();

	}
	@GET
	@Path("/text")
	public Response getTextResponseTypeDefined() {

	    String message = "This is a plain text response";

	    return Response
	      .status(Response.Status.OK)
	      .entity(message)
	      .type(MediaType.TEXT_PLAIN)
	      .build();
	}

	@GET
	@Path("/pojo")
	public Response getPojoResponse() {

	    Customer person = new Customer("C001", "Mary","Taipei","1234");

	    return Response
	      .status(Response.Status.CREATED)  // 201
	      .entity(person)
	      .type(MediaType.APPLICATION_JSON)
	      .build();
	}
	
	@GET
	@Path("/products")
	public Response getProducts() {
        Client client = ClientBuilder.newClient();
        String entity = client.target("https://fakestoreapi.com").path("products")
        .request(MediaType.APPLICATION_JSON).get(String.class);
        System.out.println(entity);
        return Response
      	      .status(Response.Status.OK)
      	      .entity(entity)
      	      .type(MediaType.APPLICATION_JSON)
      	      .build();
    }


}
