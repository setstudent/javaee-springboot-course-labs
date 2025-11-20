import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.*;

@Path("/service")
public class BackEndService {
   
	@POST
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
	@Produces(MediaType.APPLICATION_JSON)
	public Response NameCityData(@FormParam("name") String name,
			@FormParam("city") String city) {
		if(name==null || city==null)
		   return Response
				.status(Response.Status.BAD_REQUEST).build();
		else {
             Map<String,String> data=new HashMap<>();
             data.put("name", name);
             data.put("city", city);
			 return Response
						.status(Response.Status.OK)
						.entity(data)
						.build();
		}
	}
	
	@POST
	@Path("/json")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response NameCityJSON(Map<String,String> data) {
		if(data==null)
		   return Response
				.status(Response.Status.BAD_REQUEST).build();
		else {
             data.put("name", data.get("name")+" OK");
             data.put("city", data.get("city")+" OK");
			 return Response
						.status(Response.Status.OK)
						.entity(data)
						.build();
		}
	}
	
	@POST
	@Path("/status")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	public Response statusCheck(Map<String,String> data) {
		if(data==null)
		   return Response
				.status(Response.Status.BAD_REQUEST).build();
		else {
             String value=data.get("id");
             switch(value) {
             case "304":
            	    return Response
 						.status(Response.Status.NOT_MODIFIED)
 						.entity(data)
 						.build();
             case "404":
         	    return Response
						.status(Response.Status.NOT_FOUND)
						.build();
             }
			 return Response
						.status(Response.Status.OK)
						.entity(data)
						.build();
		}
	}
}
