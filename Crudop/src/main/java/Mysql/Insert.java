package Mysql;
 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
 
public class Insert {
	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loded..!");
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root","root");
			System.out.println("Connection Created");
			PreparedStatement stmt= con.prepareStatement("insert into Employees values(?,?,?,?,?)");
			Scanner sc = new Scanner(System.in);
			stmt.addBatch("INSERT INTO Employees VALUES (11234, 'Rahul', 22, 55000, 'Dev')");
			stmt.addBatch("INSERT INTO Employees VALUES (15765, 'Thilaak', 23, 75000, 'Tester')");
			stmt.addBatch("INSERT INTO Employees VALUES (15465, 'Bharat', 29, 85000, 'QA')");
			stmt.executeBatch();
			stmt.close();
			System.out.println("Data Inserted Succfully.....!");
			
			
			
		} catch (Exception e) {
			System.out.println(e);
		}
	}
		
}
