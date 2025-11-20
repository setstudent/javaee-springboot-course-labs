
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import model.*;

/**
 * Servlet implementation class CoffeeServlet
 */
@WebServlet("/coffee")
public class CoffeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public CoffeeServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	void viewCoffees(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CoffeeDAO dao = new CoffeeDAO();
		List<Coffee> data = dao.getAll();
		request.setAttribute("coffees", data);
		request.getRequestDispatcher("viewcoffee.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());
		viewCoffees(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		// doGet(request, response);
		request.setCharacterEncoding("UTF-8");
		String submit = request.getParameter("submit");
		if (submit == null || submit.equals("list")) {
			viewCoffees(request, response);
		} else if (submit.equals("add")) {
			addCoffee(request, response);
		} else if (submit.equals("delete")) {
			deleteCoffee(request, response);
		} else if (submit.equals("update")) {
			updateCoffee(request, response);
		} else if (submit.equals("storedProcedure")) {
			execProcedure(request, response);
		}
	}
	void deleteCoffee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CoffeeDAO dao = new CoffeeDAO();
		String name = request.getParameter("cfname");		
		dao.delete(name);
		viewCoffees(request, response);
	}
	void updateCoffee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CoffeeDAO dao = new CoffeeDAO();
		String name = request.getParameter("cfname");
		int id = Integer.parseInt(request.getParameter("sid"));
		int sales = Integer.parseInt(request.getParameter("sales"));
		int total = Integer.parseInt(request.getParameter("total"));
		double price = Double.parseDouble(request.getParameter("price"));
		Coffee c1 = new Coffee(name, id, price, sales, total);
		dao.update(name, c1);
		viewCoffees(request, response);
	}

	void addCoffee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CoffeeDAO dao = new CoffeeDAO();
		String name = request.getParameter("cfname");
		int id = Integer.parseInt(request.getParameter("sid"));
		int sales = Integer.parseInt(request.getParameter("sales"));
		int total = Integer.parseInt(request.getParameter("total"));
		double price = Double.parseDouble(request.getParameter("price"));
		Coffee c1 = new Coffee(name, id, price, sales, total);
		dao.add(c1);
		viewCoffees(request, response);
	}

	void execProcedure(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		CoffeeDAO dao = new CoffeeDAO();
		String spName = request.getParameter("spName");
		List<Coffee> data = dao.execSupplierCoffee(spName);
		request.setAttribute("coffees", data);
		request.getRequestDispatcher("viewcoffee.jsp").forward(request, response);
	}
}
