

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import model.*;
/**
 * Servlet implementation class SupplierServlet
 */
@WebServlet("/supplier")
public class SupplierServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SupplierServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    void viewSuppliers(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		SupplierDAO dao=new SupplierDAO();
		List<Supplier> data=dao.getAll();
		request.setAttribute("suppliers", data);
		request.getRequestDispatcher("viewsupplier.jsp").forward(request, response);
	}


	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		viewSuppliers(request,response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		request.setCharacterEncoding("UTF-8");
		String submit=request.getParameter("submit");
		if(submit==null || submit.equals("list")) {
			viewSuppliers(request,response);
		}else if(submit.equals("add")) {
			addSupplier(request,response);
		}else if(submit.equals("delete")) {
			deleteSupplier(request,response);
		}else if(submit.equals("update")) {
			updateSupplier(request,response);
		}
	}
	void deleteSupplier(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		SupplierDAO dao=new SupplierDAO();
		String id=request.getParameter("sid");		
		dao.delete(Integer.parseInt(id));
		viewSuppliers(request,response);
	}
	
	void updateSupplier(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		SupplierDAO dao=new SupplierDAO();
		String id=request.getParameter("sid");
		String name=request.getParameter("sname");
		String st=request.getParameter("street");
		String ct=request.getParameter("city");
		String sa=request.getParameter("state");
		String zp=request.getParameter("zip");
		Supplier s1=new Supplier(Integer.parseInt(id),name,st,ct,sa,zp);
		dao.update(Integer.parseInt(id),s1);
		viewSuppliers(request,response);
	}
	
	void addSupplier(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		SupplierDAO dao=new SupplierDAO();
		String id=request.getParameter("sid");
		String name=request.getParameter("sname");
		String st=request.getParameter("street");
		String ct=request.getParameter("city");
		String sa=request.getParameter("state");
		String zp=request.getParameter("zip");
		Supplier s1=new Supplier(Integer.parseInt(id),name,st,ct,sa,zp);
		dao.add(s1);
		viewSuppliers(request,response);
	}

}
