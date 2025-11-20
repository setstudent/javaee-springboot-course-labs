import java.util.*;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath("/api")
public class MyFirstApp extends Application {

	@Override
	public Set<Class<?>> getClasses() {
		// TODO Auto-generated method stub
		List<Class> srv= Arrays.asList(HelloWorldService.class,DemoService.class);
		return new HashSet(srv);
	}
    
}
