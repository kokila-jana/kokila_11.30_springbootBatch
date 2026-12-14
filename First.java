package morning;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class First
 */
@WebServlet("/First")
public class First extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public First() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		response.setContentType("text/html");
//		PrintWriter out=response.getWriter();
//		out.print("Hello"+"<br>");
//		out.print("<h1>Java</h1>"+"<br>");
		
//		response.setContentType("text/html");
//		PrintWriter out=response.getWriter();
//		String s=request.getParameter("name");
//		out.print("Welcome "+s);
		
//		response.setContentType("text/html");
//		PrintWriter out=response.getWriter();
//		String a[]=request.getParameterValues("sub");
//		for(String i:a)
//		{
//			out.print(i+"<br>");
//		}
		
//		response.setContentType("text/html");
//		PrintWriter out=response.getWriter();
//		String s=request.getHeader("User-Agent");
//		out.print(s);
		
//		response.setContentType("text/html");
//		PrintWriter out=response.getWriter();
//		HttpSession s=request.getSession();
//		s.setAttribute("user", "kokila");
//		String ss=(String) s.getAttribute("user");
//		out.print(ss);
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String s=request.getParameter("n1");
		String s1=request.getParameter("n2");
		try
		{
		int a=Integer.parseInt(s);
		int b=Integer.parseInt(s1);
		int c=a/b;
		out.print(c);
		}
		catch(Exception e)
		{
			out.print(e);
		}
		
		
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
