package com;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class DeleteAccount extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String accountID = request.getParameter("accountID");
        String fullname = request.getParameter("fullname");

        try {
            // 1. Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect to Database
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Prodapt", "root", "root");

            // 3. Prepare SQL delete query
            String query = "DELETE FROM Acoount WHERE accountID=? AND fullname=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, Integer.parseInt(accountID));
            ps.setString(2, fullname);

            // 4. Execute
            int rows = ps.executeUpdate();

            out.println("<html><body style='font-family:Arial;text-align:center;'>");
            if (rows > 0) {
                out.println("<h2 style='color:green;'>Account Deleted Successfully!</h2>");
            } else {
                out.println("<h2 style='color:red;'>No matching account found. Please check Account ID and Name.</h2>");
            }
            out.println("<br><a href='Home.html'>Back to Home</a>");
            out.println("</body></html>");

            con.close();

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
    }
}
