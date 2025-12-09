package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Scanner sc = new Scanner(System.in);

        // Customer input
        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        Customer customer = new Customer();
        customer.setName(customerName);

        // Orders input
        System.out.print("How many orders? ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Order " + (i + 1));
            System.out.print("Product name: ");
            String product = sc.nextLine();
            System.out.print("Amount: ");
            double amount = Double.parseDouble(sc.nextLine());

            Order order = new Order();
            order.setProduct(product);
            order.setAmount(amount);

            customer.getOrders().add(order);
        }

        // Save to DB
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        session.save(customer);  // orders saved automatically because of cascade

        tx.commit();
        session.close();
        factory.close();
        sc.close();

        System.out.println("✅ Customer and orders saved successfully!");
    }
}
