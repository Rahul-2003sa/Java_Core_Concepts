package com;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Withdraw extends HttpServlet {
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

            // Check balance first
            String checkQuery = "SELECT balance FROM Acoount WHERE accountID=? AND fullname=?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setInt(1, Integer.parseInt(accountID));
            checkPs.setString(2, fullname);
            ResultSet rs = checkPs.executeQuery();

            out.println("<html><body style='text-align:center;font-family:Arial;'>");
            if (rs.next()) {
                int balance = rs.getInt("balance");
                if (balance >= amount) {
                    String updateQuery = "UPDATE Acoount SET balance = balance - ? WHERE accountID=? AND fullname=?";
                    PreparedStatement ps = con.prepareStatement(updateQuery);
                    ps.setInt(1, amount);
                    ps.setInt(2, Integer.parseInt(accountID));
                    ps.setString(3, fullname);

                    ps.executeUpdate();
                    out.println("<h2 style='color:green;'>Withdrawal Successful! ₹" + amount + " deducted.</h2>");
                } else {
                    out.println("<h2 style='color:red;'>Insufficient Balance! Available: ₹" + balance + "</h2>");
                }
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
