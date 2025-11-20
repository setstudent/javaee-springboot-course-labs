

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.*;
import com.google.gson.*;
/**
 * Servlet implementation class JsonServlet
 */
@WebServlet("/json")
public class JsonServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public JsonServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Student s1=new Student(1,"Brian Chen","0911123123","brian@test.com");
		List<Student> data=List.of(new Student(1,"Brian Chen","0911123123","brian@test.com"),new Student(2,"Cindy Liu","0922456456","cindy@test.com"));
		Gson gson=new Gson();
		String jstr=gson.toJson(data);
		response.getWriter().append("Student JSON : ").append(jstr);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		String data=request.getParameter("student");
		Gson gson=new Gson();
		//Student s1=gson.fromJson(data, Student.class);
		Student[] s1=gson.fromJson(data, Student[].class);
		String st1="";
		for(Student x :s1) {
			st1+=x.toString()+"\n";
		}
		response.getWriter().append(st1);
	}

}
