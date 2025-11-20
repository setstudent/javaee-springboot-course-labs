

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
@WebServlet("/student")
public class StudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	StudentDAO dao=new StudentDAO();   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    void viewAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	    
		List<Student> all=dao.getAll();
		request.setAttribute("students", all);
		request.getRequestDispatcher("viewstudent.jsp").forward(request, response);
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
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
		if(submit==null || submit.equals("list")) {
			   viewAll(request,response);
		}else if(submit.equals("add")) {
			addStudent(request,response);
		}else if(submit.equals("delete")) {
			deleteStudent(request,response);
		}else if(submit.equals("update")) {
			updateStudent(request,response);
		}
	}
	void updateStudent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id=request.getParameter("id");
		String name=request.getParameter("sname");
		String year=request.getParameter("year");
		String gpa=request.getParameter("gpa");
		Student s=new Student(Integer.parseInt(id),name,year,Double.parseDouble(gpa));		
		dao.update(Integer.parseInt(id), s);
		viewAll(request,response);
	}
	void addStudent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id=request.getParameter("id");
		String name=request.getParameter("sname");
		String year=request.getParameter("year");
		String gpa=request.getParameter("gpa");
		Student s=new Student(Integer.parseInt(id),name,year,Double.parseDouble(gpa));		
		dao.add(s);
		viewAll(request,response);
	}
	void deleteStudent(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id=request.getParameter("id");				
		dao.delete(Integer.parseInt(id));
		viewAll(request,response);
	}
}
