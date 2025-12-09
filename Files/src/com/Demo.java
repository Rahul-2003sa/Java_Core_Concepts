package com;

import java.io.*;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Path inside src folder
        String srcFolder = System.getProperty("user.dir") + File.separator + "src";
        String fileName = srcFolder + File.separator + "emp.txt";
        File file = new File(fileName);

        try {
            // Ensure src folder exists (usually does)
            new File(srcFolder).mkdirs();

            // Create file if it doesn't exist
            if (file.createNewFile()) {
                System.out.println("File created in src folder: " + fileName);
            } else {
                System.out.println("File already exists in src. Current contents:");
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        System.out.println(line);
                    }
                } catch (IOException e) {
                    System.out.println("Error reading existing file.");
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            System.out.println("Error creating file in src folder.");
            e.printStackTrace();
            sc.close();
            return;
        }

        // Append new employee data
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            boolean moreData = true;
            while (moreData) {
                System.out.print("Enter Employee ID: ");
                String empID = sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                String age = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Mobile: ");
                String mobile = sc.nextLine();

                writer.write(empID + "," + name + "," + age + "," + email + "," + mobile);
                writer.newLine();

                System.out.print("Add another employee? (yes/no): ");
                String choice = sc.nextLine();
                if (!choice.equalsIgnoreCase("yes")) {
                    moreData = false;
                }
            }

            System.out.println("Employee data has been added successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to the file.");
            e.printStackTrace();
        }

        sc.close();
    }
}
