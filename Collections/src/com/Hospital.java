package com;
import java.util.*;

class Patient {
    int id;
    String name;
    int age;
    String disease;
    boolean isCritical;

    Patient(int id, String name, int age, String disease, boolean isCritical) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.isCritical = isCritical;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age +
                ", Disease: " + disease + ", Critical: " + (isCritical ? "Yes" : "No"));
    }
}

public class Hospital{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> records = new ArrayList<>();

        // Preloaded patients
        records.add(new Patient(1, "Ramesh", 45, "Heart Attack", true));
        records.add(new Patient(2, "Sita", 30, "Flu", false));
        records.add(new Patient(3, "Arjun", 60, "Stroke", true));
        records.add(new Patient(4, "Kiran", 25, "Fracture", false));

        while(true) {
            System.out.println("\n----- Hospital Menu -----");
            System.out.println("1. Add Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Update Patient Record");
            System.out.println("5. Delete Patient Record");
            System.out.println("6. Count Total Patients");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if(choice == 1) {  // Add
                System.out.print("Enter ID: ");
                int id = sc.nextInt(); sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Age: ");
                int age = sc.nextInt(); sc.nextLine();
                System.out.print("Enter Disease: ");
                String disease = sc.nextLine();
                System.out.print("Is Critical (true/false): ");
                boolean critical = sc.nextBoolean();

                records.add(new Patient(id, name, age, disease, critical));
                System.out.println("✅ Patient added successfully!");
            }

            else if(choice == 2) {  // Display All
                System.out.println("----- All Patient Records -----");
                for(Patient p : records) {
                    p.display();
                }
            }

            else if(choice == 3) {  // Search by ID
                System.out.print("Enter Patient ID to search: ");
                int searchId = sc.nextInt();
                boolean found = false;
                for(Patient p : records) {
                    if(p.id == searchId) {
                        System.out.println("✅ Patient Found:");
                        p.display();
                        found = true;
                        break;
                    }
                }
                if(!found) System.out.println("⚠️ Patient not found!");
            }

            else if(choice == 4) {  // Update
                System.out.print("Enter Patient ID to update: ");
                int updateId = sc.nextInt();
                sc.nextLine();
                boolean updated = false;
                for(Patient p : records) {
                    if(p.id == updateId) {
                        System.out.print("Enter new Name: ");
                        p.name = sc.nextLine();
                        System.out.print("Enter new Age: ");
                        p.age = sc.nextInt(); sc.nextLine();
                        System.out.print("Enter new Disease: ");
                        p.disease = sc.nextLine();
                        System.out.print("Is Critical (true/false): ");
                        p.isCritical = sc.nextBoolean();
                        System.out.println("✅ Patient record updated!");
                        updated = true;
                        break;
                    }
                }
                if(!updated) System.out.println("⚠️ Patient not found!");
            }

            else if(choice == 5) {  // Delete
                System.out.print("Enter Patient ID to delete: ");
                int delId = sc.nextInt();
                boolean removed = false;
                Iterator<Patient> it = records.iterator();
                while(it.hasNext()) {
                    Patient p = it.next();
                    if(p.id == delId) {
                        it.remove();
                        System.out.println("🗑️ Patient record deleted!");
                        removed = true;
                        break;
                    }
                }
                if(!removed) System.out.println("⚠️ Patient not found!");
            }

            else if(choice == 6) {  // Count
                System.out.println("📊 Total Patients in Hospital: " + records.size());
            }

            else if(choice == 7) {  // Exit
                System.out.println("👋 Exiting... Stay healthy!");
                System.exit(0);
            }

            else {
                System.out.println("⚠️ Invalid choice! Try again.");
            }
        }
    }
}
