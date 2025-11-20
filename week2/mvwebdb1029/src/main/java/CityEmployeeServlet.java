

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;

/**
 * Servlet implementation class CityEmployeeServlet
 */
@WebServlet("/employeecount")
public class CityEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CityEmployeeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    Connection createConnection() {
		try {
			String url = "jdbc:mysql://localhost:3306/classicmodels";
			String user = "root";
			String password = "1234";
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection cn = DriverManager.getConnection(url, user, password);
			return cn;

		} catch (Exception ex) {
			System.out.println("mysql connect error " + ex.getMessage());
		}
		return null;
	}
    public int GetEmpCountInOffice(String city) {
    	    Connection cn=createConnection();
    	    String sql="call classicmodels.GetEmpCountInOffice(?,?)";
    	    try {
    	    	   CallableStatement st=cn.prepareCall(sql);
    	    	   st.setString(1,city);
    	    	   st.registerOutParameter(2, Types.INTEGER);
    	    	   boolean flag=st.execute();    	    	  
    	    	   System.out.println("flag:"+flag);
    	    	   int rs=st.getInt(2);
    	    	   return rs;
    	    }catch(Exception ex) {
    	    	   System.out.println("CallableStatement error "+ex.getMessage());
    	    }
    	    return -1;
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		String city=request.getParameter("city");
		if(city==null || city=="")
			city="NYC";
		int count=GetEmpCountInOffice(city);
		response.setContentType("text/html;charset=utf-8");
		response.getWriter().append("<h1>").append(city).append(" Employee Number is ").append(""+count).append("</h1>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
