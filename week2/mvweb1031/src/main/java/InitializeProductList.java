

import javax.servlet.ServletContext;
import javax.servlet.ServletContextAttributeEvent;
import javax.servlet.ServletContextAttributeListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import model.*;
import java.util.*;
/**
 * Application Lifecycle Listener implementation class InitializeProductList
 *
 */
@WebListener
public class InitializeProductList implements ServletContextListener, ServletContextAttributeListener {

    /**
     * Default constructor. 
     */
    public InitializeProductList() {
        // TODO Auto-generated constructor stub
    }

	/**
     * @see ServletContextAttributeListener#attributeAdded(ServletContextAttributeEvent)
     */
    public void attributeAdded(ServletContextAttributeEvent scae)  { 
         // TODO Auto-generated method stub
    	 System.out.printf("Add application attr name:%s  attr value:%s\n",scae.getName(),scae.getValue());
    }

	/**
     * @see ServletContextAttributeListener#attributeRemoved(ServletContextAttributeEvent)
     */
    public void attributeRemoved(ServletContextAttributeEvent scae)  { 
         // TODO Auto-generated method stub
    }

	/**
     * @see ServletContextListener#contextDestroyed(ServletContextEvent)
     */
    public void contextDestroyed(ServletContextEvent sce)  { 
         // TODO Auto-generated method stub
    }

	/**
     * @see ServletContextAttributeListener#attributeReplaced(ServletContextAttributeEvent)
     */
    public void attributeReplaced(ServletContextAttributeEvent scae)  { 
         // TODO Auto-generated method stub
    }

	/**
     * @see ServletContextListener#contextInitialized(ServletContextEvent)
     */
    public void contextInitialized(ServletContextEvent sce)  { 
         // TODO Auto-generated method stub
    	   ServletContext context = sce.getServletContext();
    	   ProductDAO dao=new ProductDAO();
    	   List<Product> data =dao.readFile(context);
    	   //List<Product> data =dao.readDBTable();
       context.setAttribute("catalog", data);
    	   context.log("The product list was initialized.");
    }
	
}
