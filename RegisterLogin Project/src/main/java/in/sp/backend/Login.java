package in.sp.backend;


import jakarta.servlet.RequestDispatcher; 
import java.sql.ResultSet;
import java.io.PrintWriter;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.ServletException;
import java.io.IOException;
import java.sql.DriverManager;

import jakarta.servlet.annotation.WebServlet;  
@WebServlet("/loginform") 
public class Login extends HttpServlet {
	@Override 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException , IOException{
		 response.setContentType("text/html"); 
    PrintWriter out = response.getWriter(); 
		String myemail = request.getParameter("email1"); 
		String mypass = request.getParameter("pass1"); 
		
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver"); 
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/yt_demo", "root", "abc@123");
			PreparedStatement ps = con.prepareStatement("Select * from register where email=? and password=?");
			ps.setString(1, myemail);
			ps.setString(2, mypass); 
			
			 ResultSet rs = ps.executeQuery();
			 if(rs.next()) {
				 
				 HttpSession session = request.getSession();
				 session.setAttribute("session_name", rs.getString("name")); 
				 RequestDispatcher rd = request.getRequestDispatcher("/profile.jsp");
				 rd.include(request, response); 
			 }
			 else { 
				 out.print("<h3> style='color':red> Email id and password didn't matched</h3>");
				 RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
				 rd.include(request, response);
			 }
			
		}
		
		catch(Exception e) {
			e.printStackTrace(); 
			
			 out.print("<h3> style='color':red>"+e.getMessage()+"</h3>"); 
			 RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
			 rd.include(request, response);
			
			
			
		}
	}

}
