

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.*;
import java.util.*;
/**
 * Servlet implementation class StudentServlet
 */
@WebServlet(urlPatterns={"/book"})
public class BookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    BookDAO dao=new BookDAO();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BookServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    void viewAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      	List<Book> all=dao.getAll();
		request.setAttribute("books",all);
		request.getRequestDispatcher("viewbook.jsp").forward(request, response);
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		viewAll(request,response);		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		request.setCharacterEncoding("UTF-8");
		String submit=request.getParameter("submit");
		if(submit==null ||submit.equals("list")){  
			viewAll(request,response);
		}else if(submit.equals("add")) {
			addBook(request,response);
		}else if(submit.equals("delete")) {
			deleteBook(request,response);
		}else if(submit.equals("update")) {
			updateBook(request,response);
		}
	}
	void addBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String name=request.getParameter("bookname");
		String author=request.getParameter("author");
		String price=request.getParameter("price");
		Book s=new Book(name,author,Integer.parseInt(price));		
		dao.add(s);
		viewAll(request,response);
		
	}
	void updateBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("bookname");
		String author=request.getParameter("author");
		String price=request.getParameter("price");
		Book s=new Book(name,author,Integer.parseInt(price));		
		dao.update(name, s);
		viewAll(request,response);
	}
	
	void deleteBook(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("bookname");			
		dao.delete(name);
		viewAll(request,response);
	}

}
