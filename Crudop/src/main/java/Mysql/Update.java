package Mysql;
 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
 
public class Update{
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loded..!");
			Scanner sc = new Scanner(System.in);
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root","root");
			System.out.println("Connection Created");
			System.out.println("Enter ID to Update");
			int id=sc.nextInt();
			System.out.println("Enter salary::");
			int salary=sc.nextInt();
			PreparedStatement st= con.prepareStatement("update Employees set salary=? where Eid=?");
			st.setInt(1,salary);
			st.setInt(2,id);
			st.execute();
			st.close();
			System.out.println("salary updated Successfully.....!");
			
			
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
		
}
