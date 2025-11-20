

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;

/**
 * Servlet Filter implementation class FilterFA
 */
@WebFilter(urlPatterns={"/FAServlet"})
public class FilterFA extends HttpFilter implements Filter {
	 private FilterConfig filterConfig = null;  
	 /**
		 * @see Filter#init(FilterConfig)
		 */
	public void init(FilterConfig fConfig) throws ServletException {
			// TODO Auto-generated method stub
			 this.filterConfig = fConfig;
	} 
	 

    /**
     * @see HttpFilter#HttpFilter()
     */
    public FilterFA() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		// TODO Auto-generated method stub
		// place your code here

		 System.out.println("Pre-Process Start");
	     System.out.println("Pre-Process==>"+filterConfig.getFilterName());
	     long start=System.currentTimeMillis();
	            chain.doFilter(request, response);
	     long end=System.currentTimeMillis();
	      System.out.println("執行時間:"+(end-start)+" ms");
	      System.out.println("Post-Process==>"+filterConfig.getFilterName());
	      System.out.println("=====================================");

	}

	

}
