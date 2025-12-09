package com;
import java.util.Scanner;
import org.hibernate.*;
import org.hibernate.cfg.*;
public class FetchHB{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory factory = cfg.buildSessionFactory();
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter id of the record : ");
		int id = sc.nextInt();
		Employee e = session.get(Employee.class,id);
		System.out.println("==================");
		System.out.println(e.getName());
		System.out.println(e.getDesignation());
		System.out.println(e.getAge());
		System.out.println(e.getSalary());
		System.out.println(e.getDesignation());

		session.close();
		System.out.println("==================");
		System.out.println("Data Displayed succesfully");
	}
 
}
 