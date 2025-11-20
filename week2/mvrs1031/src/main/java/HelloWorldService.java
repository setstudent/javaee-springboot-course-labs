import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/hello")
public class HelloWorldService {
    
	@GET
	@Produces(MediaType.TEXT_HTML)
	public String hi() {
		return "Hello World";
	}
	
	@GET
	@Path("/h2")
	@Produces(MediaType.TEXT_HTML)
	public String hi2() {
		return "Hello World 2";
	}
}
