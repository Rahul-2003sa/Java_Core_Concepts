package com;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Deposit extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String accountID = request.getParameter("accountID");
        String fullname = request.getParameter("fullname");
        String amountStr = request.getParameter("amount");

        try {
            int amount = Integer.parseInt(amountStr);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Prodapt", "root", "root");

            String query = "UPDATE Acoount SET balance = balance + ? WHERE accountID=? AND fullname=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, amount);
            ps.setInt(2, Integer.parseInt(accountID));
            ps.setString(3, fullname);

            int rows = ps.executeUpdate();

            out.println("<html><body style='text-align:center;font-family:Arial;'>");
            if (rows > 0) {
                out.println("<h2 style='color:green;'>Deposit Successful! ₹" + amount + " added.</h2>");
            } else {
                out.println("<h2 style='color:red;'>Invalid Account ID or Name.</h2>");
            }
            out.println("<br><a href='Home.html'>Back to Home</a>");
            out.println("</body></html>");

            con.close();
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }
    }
}
