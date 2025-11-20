

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FAServlet
 */
@WebServlet("/FAServlet")
public class FAServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FAServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    public void copyImage2() {
	    String org="c:/temp/img100.jpg";
	    String dest="c:/temp/img100_1.jpg";
	    byte[] data=new byte[4096];
	    int size=0;
	    try {
	        InputStream in=new FileInputStream(org);
	        OutputStream out=new FileOutputStream(dest);	        
	        while((size=in.read(data))>0) {
	        	   out.write(data,0,size);
	        }
	        in.close();
	        out.close();
	    }catch(Exception ex) {
	    	   System.out.println("io error "+ex.getMessage());
	    }
     }
    public void copyImage() {
    	    String org="c:/temp/img100.jpg";
    	    String dest="c:/temp/img100_2.jpg";
    	    try {
    	        InputStream in=new FileInputStream(org);
    	        OutputStream out=new FileOutputStream(dest);
    	        int value;
    	        while((value=in.read())!=-1) {
    	        	   out.write(value);
    	        }
    	        in.close();
    	        out.close();
    	    }catch(Exception ex) {
    	    	   System.out.println("io error "+ex.getMessage());
    	    }
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try {
			Thread.sleep(1);
		}catch(Exception ex) {
			
		}
		copyImage2();
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
