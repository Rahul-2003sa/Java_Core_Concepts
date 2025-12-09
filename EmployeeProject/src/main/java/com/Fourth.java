package com;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class Fourth extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String fullname = request.getParameter("name");
        String ageStr = request.getParameter("age");
        String accountType = request.getParameter("accountType");
        String depositStr = request.getParameter("deposit");
        
        String accountIdStr = request.getParameter("accountId");
       

        try {
            int age = Integer.parseInt(ageStr);
            int balance = Integer.parseInt(depositStr);
            int accountId = Integer.parseInt(accountIdStr);

            // JDBC Connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Prodapt", "root", "root");

            String query = "INSERT INTO Acoount(fullname, age, AccountType, balance, accountID) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, fullname);
            ps.setInt(2, age);
            ps.setString(3, accountType);
            ps.setInt(4, balance);
            ps.setInt(5, accountId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                out.println("<h2 style='color:green;text-align:center;'>Account Created Successfully!</h2>");
                RequestDispatcher rd = request.getRequestDispatcher("Home.html");
                rd.include(request, response);
            } else {
                out.println("<h2 style='color:red;text-align:center;'>Failed to Create Account.</h2>");
                RequestDispatcher rd = request.getRequestDispatcher("CreateAccount.html");
                rd.include(request, response);
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}
