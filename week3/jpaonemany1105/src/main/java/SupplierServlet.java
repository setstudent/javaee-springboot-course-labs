

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.*;
/**
 * Servlet implementation class SupplierServlet
 */
@WebServlet("/SupplierServlet")
public class SupplierServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SupplierServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    public void save() {
    	    Supplier s1=new Supplier(1,"Gjun Co.,","Taipei","TW","Kung Yuan","100");
    	    Coffee c1=new Coffee("CA",new BigDecimal(50.0),5,10);
    	    Coffee c2=new Coffee("CB",new BigDecimal(49.0),15,20);
    	    c1.setSupplier(s1);
    	    c2.setSupplier(s1);
    	    List<Coffee> cfs=List.of(c1,c2);
    	    s1.setCoffees(cfs);
    	    
    	    EntityManager mgr=Persistence.createEntityManagerFactory("jpaonemany1105").createEntityManager();
        mgr.getTransaction().begin();
    	    mgr.persist(s1);    	    
    	    mgr.getTransaction().commit();
    	    
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		save();
		response.getWriter().append("Served at: ").append(" Supplier Coffee Saved");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
