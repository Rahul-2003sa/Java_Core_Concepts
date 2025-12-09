package com;
import java.io.*;
import java.util.*;

public class Demo2{

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Employee Management System ===");
        File folder = new File(System.getProperty("user.dir")); // project root
        List<String> txtFiles = listTxtFiles(folder);

        String fileName;
        if (!txtFiles.isEmpty()) {
            System.out.println("Available files:");
            for (int i = 0; i < txtFiles.size(); i++) {
                System.out.println((i + 1) + ". " + txtFiles.get(i));
            }
            System.out.println((txtFiles.size() + 1) + ". Create new file");
            System.out.print("Choose a file: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline
            if (choice == txtFiles.size() + 1) {
                System.out.print("Enter new file name (without extension): ");
                fileName = sc.nextLine() + ".txt";
            } else {
                fileName = txtFiles.get(choice - 1);
            }
        } else {
            System.out.print("No txt files found. Enter new file name: ");
            fileName = sc.nextLine() + ".txt";
        }

        File file = new File(folder, fileName);
        try {
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File selected: " + file.getName());
            }
        } catch (IOException e) {
            System.out.println("Error creating/using file.");
            e.printStackTrace();
            return;
        }

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee by ID");
            System.out.println("5. Delete Employee by ID");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int menu = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (menu) {
                case 1:
                    addEmployee(file);
                    break;
                case 2:
                    displayAll(file);
                    break;
                case 3:
                    searchEmployee(file);
                    break;
                case 4:
                    updateEmployee(file);
                    break;
                case 5:
                    deleteEmployee(file);
                    break;
                case 6:
                    exit = true;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    private static List<String> listTxtFiles(File folder) {
        String[] files = folder.list((dir, name) -> name.toLowerCase().endsWith(".txt"));
        if (files != null) return Arrays.asList(files);
        return new ArrayList<>();
    }

    private static void addEmployee(File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            System.out.print("Enter Employee ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            String age = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Mobile: ");
            String mobile = sc.nextLine();

            writer.write(id + "," + name + "," + age + "," + email + "," + mobile);
            writer.newLine();
            System.out.println("Employee added successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file.");
            e.printStackTrace();
        }
    }

    private static void displayAll(File file) {
        System.out.println("\n--- All Employees ---");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.printf("%-10s %-15s %-5s %-25s %-15s\n", "EmpID", "Name", "Age", "Email", "Mobile");
            System.out.println("---------------------------------------------------------------------");
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5) {
                    System.out.printf("%-10s %-15s %-5s %-25s %-15s\n", data[0], data[1], data[2], data[3], data[4]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
            e.printStackTrace();
        }
    }

    private static void searchEmployee(File file) {
        System.out.print("Enter Employee ID to search: ");
        String id = sc.nextLine();
        boolean found = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5 && data[0].equals(id)) {
                    System.out.println("Employee Found: " + line);
                    found = true;
                    break;
                }
            }
            if (!found) System.out.println("Employee with ID " + id + " not found.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
            e.printStackTrace();
        }
    }

    private static void updateEmployee(File file) {
        System.out.print("Enter Employee ID to update: ");
        String id = sc.nextLine();
        List<String> records = new ArrayList<>();
        boolean updated = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5 && data[0].equals(id)) {
                    System.out.println("Enter new details:");
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    String age = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Mobile: ");
                    String mobile = sc.nextLine();
                    line = id + "," + name + "," + age + "," + email + "," + mobile;
                    updated = true;
                }
                records.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (updated) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (String r : records) {
                    writer.write(r);
                    writer.newLine();
                }
                System.out.println("Employee updated successfully.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    private static void deleteEmployee(File file) {
        System.out.print("Enter Employee ID to delete: ");
        String id = sc.nextLine();
        List<String> records = new ArrayList<>();
        boolean deleted = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 5 && data[0].equals(id)) {
                    deleted = true;
                    continue; // skip this record
                }
                records.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (deleted) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (String r : records) {
                    writer.write(r);
                    writer.newLine();
                }
                System.out.println("Employee deleted successfully.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }
}
