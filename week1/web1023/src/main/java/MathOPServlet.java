

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class MathOPServlet
 */
@WebServlet("/MathOPServlet")
public class MathOPServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MathOPServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		String n1=request.getParameter("no1");
		String n2=request.getParameter("no2");
		int v1=Integer.parseInt(n1);
		int v2=Integer.parseInt(n2);
		String op=request.getParameter("submit");
		response.setContentType("text/html;charset=utf-8");
		switch(op) {
			case "add":
				response.getWriter().append("<h1>").append("+ op result : "+(v1+v2)).append("</h1>");break;
			case "substract":
				response.getWriter().append("<h1>").append("- op result : "+(v1-v2)).append("</h1>");break;
			case "multiply":
				response.getWriter().append("<h1>").append("* op result : "+(v1*v2)).append("</h1>");break;
			case "divide":
				response.getWriter().append("<h1>").append("/ op result : "+(1.0*v1/v2)).append("</h1>");break;
		    default:
			    response.getWriter().append("unknown op  : "+op);
			
		}
		
	}

}
