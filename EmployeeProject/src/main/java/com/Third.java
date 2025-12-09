package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Third extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public Third() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  String user=request.getParameter("username");
	  String pass=request.getParameter("password");
	  PrintWriter out=response.getWriter();
		out.print("<h1>");
		 try {
	            // 1. Load Driver
	            Class.forName("com.mysql.jdbc.Driver");

	            // 2. Connect to DB
	            Connection con = DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/Prodapt", "root", "root");

	            // 3. Prepare SQL
	            PreparedStatement ps = con.prepareStatement(
	                "SELECT * FROM userDetails WHERE username=? AND password=?");
	            ps.setString(1, user);
	            ps.setString(2, pass);

	            // 4. Execute
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                // ✅ User found → go to home
	                RequestDispatcher rd = request.getRequestDispatcher("Home.html");
	                rd.forward(request, response);
	            } else {
	                // ❌ Invalid → show error + reload login
	                out.println("<p style='color:red'>Invalid username/password</p>");
	                RequestDispatcher rd = request.getRequestDispatcher("NewLogin.html");
	                rd.include(request, response);
	            }

	            con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	            out.println("Error: " + e.getMessage());
	        }
	 
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
