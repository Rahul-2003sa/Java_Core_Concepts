package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Second
 */

public class Second extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Second() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	
		String Eid=request.getParameter("uid");
		String Name=request.getParameter("uname");
		String Age=request.getParameter("uage");
		String salary=request.getParameter("usalary");
		String design=request.getParameter("udesign");
		PrintWriter out=response.getWriter();
		out.print("<h1>");
		
		out.print("Your ID is :: "+Eid);
		out.print("<br>");
		out.print("Your name is  :: "+Name);
		
		out.print("<br>");
		out.print("Your Age is  :: "+Age);
		out.print("<br>");
		out.print("Your Email is   :: "+salary);
		out.print("<br>");
		out.print("Your deisgn is :: "+design);
		out.print("</h1>");
		
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("Driver loded..!");
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root","root");
			System.out.println("Connection Created");
			PreparedStatement pstmt= con.prepareStatement("insert into employees values(?,?,?,?,?)");
			pstmt.setString(1,Eid);
			pstmt.setString(2, Name);
			pstmt.setString(3, Age);
			pstmt.setString(4, salary);
			pstmt.setString(5, design);
		
		    pstmt.execute();
		    pstmt.close();
		    con.close();
		    System.out.println("Data Inserted Successfully");
		    out.print("Data Inserted Successfully");
		}
		catch(Exception e) {}
			
	}
	

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
