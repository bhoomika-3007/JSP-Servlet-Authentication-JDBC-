package in.sp.backend;
import jakarta.servlet.RequestDispatcher;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException; 
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.sql.DriverManager;
import java.io.PrintWriter;
 
import jakarta.servlet.annotation.WebServlet;    
@WebServlet("/regform") 
public class Register extends HttpServlet {
	@Override 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException , IOException{
		 PrintWriter out = response.getWriter(); 
	String myname = request.getParameter("name1");
	String myemail = request.getParameter("email1");
	String mypass = request.getParameter("pass1"); 
	String mygender = request.getParameter("gender1");
	String mycity = request.getParameter("city1"); 
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver"); 
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/yt_demo","root", "abc@123");  
		
		PreparedStatement ps = con.prepareStatement("insert into register values(?,?,?,?,?) "); 
		ps.setString(1, myname);
		ps.setString(2, myemail);
		ps.setString(3, mypass);
		ps.setString(4, mygender);
		ps.setString(5, mycity); 
		
		int count = ps.executeUpdate(); 
		if(count>0) {
			response.setContentType("text/html");
			out.print("<h3 style='color:green'>User Register Successfully</h3>"); 
			RequestDispatcher rd = request.getRequestDispatcher("/register.jsp"); 
			rd.include(request, response);
		}
		
		else { 
			response.setContentType("text/html");
			out.print("<h3 style='color:red'>User not  Register due to some error</h3>"); 
			RequestDispatcher rd = request.getRequestDispatcher("/register.jsp"); 
			rd.include(request, response); 
			
		}
	}
	
	catch(Exception e) {
		
		e.printStackTrace();
		response.setContentType("text/html");
		out.print("<h3 style='color:red'> Exception Occured : "+e.getMessage()+"</h3>");  
		RequestDispatcher rd = request.getRequestDispatcher("/register.jsp"); 
		rd.include(request, response);  
		
		
	}
	
		 
	}

}
