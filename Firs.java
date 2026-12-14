package morning;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Firs
 */
@WebServlet("/Firs")
public class Firs extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Firs() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	     public void doGet(HttpServletRequest request,
	                       HttpServletResponse response)
	                       throws IOException {

	         response.setContentType("text/html");

	         Cookie c = new Cookie("username", "Jana");
	         c.setMaxAge(60 * 60); // Cookie lasts for 1 hour

	         response.addCookie(c);

	         PrintWriter out = response.getWriter();
	         out.println("<h2>Cookie Created Successfully!</h2>");
	     }
	 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
