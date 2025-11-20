import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
/**
 * Servlet implementation class ReadTitleServlet
 */
@WebServlet("/titles")
public class ReadTitleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ReadTitleServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    List<String> extractPattern(String text, String marker, String delimiter) {
        List<String> results = new ArrayList<>();
        
        if (text == null || marker == null || marker.isEmpty()) {
            return results;
        }
        
        int position = 0;
        while (true) {
            int found = text.indexOf(marker, position);
            if (found == -1) break;
            
            int dataStart = found + marker.length();
            if (dataStart >= text.length()) break;
            
            int endPos;
            if (delimiter == null || delimiter.isEmpty()) {
                endPos = text.length();
            } else {
                endPos = text.indexOf(delimiter, dataStart);
                if (endPos == -1) endPos = text.length();
            }
            
            String extracted = text.substring(dataStart, endPos).trim();
            if (!extracted.isEmpty()) {
                results.add(extracted);
            }
            
            position = found + 1;
        }
        
        return results;
    }
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException
	, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		 InputStream in=super.getServletContext().getResourceAsStream("WEB-INF/products.txt");
	     BufferedReader br=new BufferedReader(new InputStreamReader(in,"UTF-8"));
	        List<String> titles=br.lines().toList();
	        String text=titles.get(0);
	        List<String> tts= extractPattern(text,"price\":",",");
	        tts.forEach(System.out::println);
	        String text2="";
	        
	        for(String s:tts) {
	        	    text2+=s+"<br/>";
	        }
	        
	        response.setContentType("text/html;charset=UTF-8");
	        response.getWriter().append(text2);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException
	, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
