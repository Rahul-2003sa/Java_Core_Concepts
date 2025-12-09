package com;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ChBalance extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String accountID = request.getParameter("accountID");
        String fullname = request.getParameter("fullname");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/Prodapt", "root", "root");
                 PreparedStatement ps = con.prepareStatement(
                        "SELECT balance FROM Acoount WHERE accountID=? AND fullname=?")) {
                
                ps.setInt(1, Integer.parseInt(accountID));
                ps.setString(2, fullname);

                try (ResultSet rs = ps.executeQuery()) {
                    out.println("<html><body style='font-family:Arial;text-align:center;'>");
                    out.println("<div style='margin:50px auto;padding:20px;width:400px;"
                              + "border:1px solid #ccc;border-radius:10px;background:#f9f9f9;'>");
                    
                    if (rs.next()) {
                        int balance = rs.getInt("balance");
                        out.println("<h2 style='color:green;'>Account Found!</h2>");
                        out.println("<h3>Balance for Account ID " + accountID 
                                    + ": " + balance + "</h3>");
                    } else {
                        out.println("<h2 style='color:red;'>Invalid Account ID or Name</h2>");
                    }

                    out.println("<br><a href='Home.html'>Back to Home</a>");
                    out.println("</div></body></html>");
                }
            }
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
    }

    // Handles GET requests too
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
