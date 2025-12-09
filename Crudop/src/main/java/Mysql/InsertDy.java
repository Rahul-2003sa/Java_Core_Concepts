package Mysql;
 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
 
public class InsertDy {
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loded..!");
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root","root");
			System.out.println("Connection Created");
			PreparedStatement stmt= con.prepareStatement("insert into Products values(?,?,?,?,?)");
			Scanner sc = new Scanner(System.in);
			System.out.println("ID "); int id= sc.nextInt();
			System.out.println("NAME :");String name= sc.next();
			System.out.println("Price :"); int mrp = sc.nextInt();
			System.out.println("Quantity :"); int quantity = sc.nextInt();
			System.out.println("Location "); String location= sc.next();
			stmt.setInt(1,id);
			stmt.setString(2, name);
			stmt.setInt(3, mrp);
			stmt.setInt(4, quantity);
			stmt.setString(5, location);
			System.out.println("Enter the ID which is delete:::");
			stmt.execute();
			stmt.close();
			System.out.println("Data Inserted Succfully.....!");
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
		
}