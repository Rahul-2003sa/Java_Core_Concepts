package Mysql;
 
import java.sql.Connection;
import java.sql.*;

 
public class Display{
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loded..!");
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root","root");
			Statement st=con.createStatement();
			ResultSet rs=st.executeQuery("Select * from Employees");
			while(rs.next()) {
				System.out.println(rs.getInt(1)+"   :: "+rs.getString(2)+ "  "+rs.getInt(4));
			}
			st.close();
			con.close();
			System.out.println("salary updated Successfully.....!");
			
			
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
		
}
