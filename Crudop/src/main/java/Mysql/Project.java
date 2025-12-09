package Mysql;
import java.util.*;
import java.sql.*;

public class Project {
    public static void main(String args[]) {
    	Scanner sc=new Scanner(System.in);
    	while(true) {
    		System.out.println("Choose the operation to be performed");
    		System.out.println("1.Insert 2.Display 3.Update 4.Delete 5.exit");
    		int choice=sc.nextInt();
    		if(choice==1) {
    			try {
    				Class.forName("com.mysql.cj.jdbc.Driver");
    				System.out.println("Driver loded..!");
    				Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root","root");
    				System.out.println("Connection Created");
    				PreparedStatement stmt= con.prepareStatement("insert into Employees values(?,?,?,?,?)");
    				System.out.println("ID "); int id= sc.nextInt();
    				System.out.println("NAME :");String name= sc.next();
    				System.out.println("Age :"); int age = sc.nextInt();
    				System.out.println("Salary :"); int Salary = sc.nextInt();
    				System.out.println("Design "); String Design= sc.next();
    				stmt.setInt(1,id);
    				stmt.setString(2, name);
    				stmt.setInt(3, age);
    				stmt.setInt(4, Salary);
    				stmt.setString(5, Design);
    				stmt.execute();
    				stmt.close();
    				System.out.println("Data Inserted Succfully.....!");
    				
    			} catch (Exception e) {
    				System.out.println(e);
    			}
    			
    		}
    		if(choice==2) {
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
    		if(choice==3) {
    			try {
    				Class.forName("com.mysql.cj.jdbc.Driver");
    				System.out.println("Driver loded..!");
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
    		if(choice==4) {
    			try {
    				Class.forName("com.mysql.cj.jdbc.Driver");
    				System.out.println("Driver loded..!");
    				Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/Prodapt", "root","root");
    				System.out.println("Connection Created");
    				System.out.println("Enter ID to delete");
    				int del=sc.nextInt();
    				PreparedStatement st= con.prepareStatement("delete from Employees where Eid=?");
    				st.setInt(1,del);
    				st.execute();
    				st.close();
    				System.out.println("Data Deleted Succfully.....!");
    				
    				
    			} catch (Exception e) {
    				System.out.println(e);
    			}
    			
    		}
    		if(choice==5) {
    			System.out.println("Thank you......");
    			System.exit(0);
    		}
    	}
    }
}
