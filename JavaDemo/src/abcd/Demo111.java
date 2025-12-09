package abcd;

import java.util.InputMismatchException;
import java.util.Scanner;

// ================= Custom Exceptions =================
class EmployeeNotCreatedException extends Exception {
    EmployeeNotCreatedException(String msg) {
        super(msg);
    }
}

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

class InvalidChoiceException extends Exception {
    InvalidChoiceException(String msg) {
        super(msg);
    }
}

class SalaryAlreadyRaisedException extends Exception {
    SalaryAlreadyRaisedException(String msg) {
        super(msg);
    }
}

// ================= Abstract Class =================
abstract class Emp {
    Scanner sc = new Scanner(System.in);
    int uid, age;
    String name;
    double salary;
    String desig;
    boolean salaryRaised = false;

    Emp() throws InvalidAgeException, InputMismatchException {
        System.out.print("Enter ID: ");
        uid = sc.nextInt();
        System.out.print("Enter Name: ");
        name = sc.next();
        System.out.print("Enter AGE: ");
        age = sc.nextInt();

        if (age < 18 || age > 60) {
            throw new InvalidAgeException("Age must be between 18 and 60.");
        }
    }

    public void display() {
        System.out.println("ID: " + uid);
        System.out.println("NAME: " + name);
        System.out.println("AGE: " + age);
        System.out.println("SALARY: " + salary);
        System.out.println("DESIGNATION: " + desig);
    }

    abstract void raiseSalary() throws SalaryAlreadyRaisedException;
}

// ================= Employee Types =================
class Clerk extends Emp {
    Clerk() throws InvalidAgeException, InputMismatchException {
        super();
        salary = 25000;
        desig = "Clerk";
    }

    void raiseSalary() throws SalaryAlreadyRaisedException {
        if (salaryRaised) throw new SalaryAlreadyRaisedException("Salary already raised for Clerk!");
        salary += 5000;
        salaryRaised = true;
    }
}

class Tester extends Emp {
    Tester() throws InvalidAgeException, InputMismatchException {
        super();
        salary = 40000;
        desig = "Tester";
    }

    void raiseSalary() throws SalaryAlreadyRaisedException {
        if (salaryRaised) throw new SalaryAlreadyRaisedException("Salary already raised for Tester!");
        salary += 5000;
        salaryRaised = true;
    }
}

class Developer extends Emp {
    Developer() throws InvalidAgeException, InputMismatchException {
        super();
        salary = 70000;
        desig = "Developer";
    }

    void raiseSalary() throws SalaryAlreadyRaisedException {
        if (salaryRaised) throw new SalaryAlreadyRaisedException("Salary already raised for Developer!");
        salary += 5000;
        salaryRaised = true;
    }
}

class Manager extends Emp {
    Manager() throws InvalidAgeException, InputMismatchException {
        super();
        salary = 90000;
        desig = "Manager";
    }

    void raiseSalary() throws SalaryAlreadyRaisedException {
        if (salaryRaised) throw new SalaryAlreadyRaisedException("Salary already raised for Manager!");
        salary += 5000;
        salaryRaised = true;
    }
}

// ================= Main Class =================
public class Demo111 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch1, ch2 = 0;
        Clerk c = null;
        Developer d = null;
        Tester t = null;
        Manager m = null;

        try {
            do {
                System.out.println("\n1) Create ");
                System.out.println("2) Display ");
                System.out.println("3) Raise Salary ");
                System.out.println("4) Exit ");
                System.out.print("Enter choice: ");
                ch1 = sc.nextInt();

                if (ch1 < 1 || ch1 > 4) throw new InvalidChoiceException("Invalid Main Menu Choice!");

                if (ch1 == 1) {
                    do {
                        System.out.println("\t1) Clerk");
                        System.out.println("\t2) Developer");
                        System.out.println("\t3) Tester");
                        System.out.println("\t4) Manager");
                        System.out.println("\t5) Exit");
                        System.out.print("Enter choice: ");
                        ch2 = sc.nextInt();

                        if (ch2 < 1 || ch2 > 5) throw new InvalidChoiceException("Invalid Employee Creation Choice!");

                        try {
                            if (ch2 == 1) c = new Clerk();
                            if (ch2 == 2) d = new Developer();
                            if (ch2 == 3) t = new Tester();
                            if (ch2 == 4) m = new Manager();
                        } catch (InvalidAgeException | InputMismatchException e) {
                            System.out.println("Error: " + e.getMessage());
                            sc.nextLine(); // clear buffer
                        }

                    } while (ch2 != 5);
                }

                if (ch1 == 2) {
                    do {
                        System.out.println("\t1) Clerk");
                        System.out.println("\t2) Developer");
                        System.out.println("\t3) Tester");
                        System.out.println("\t4) Manager");
                        System.out.println("\t5) Exit");
                        System.out.print("Enter choice: ");
                        ch2 = sc.nextInt();

                        if (ch2 == 1) {
                            if (c == null) throw new EmployeeNotCreatedException("Clerk not created yet!");
                            c.display();
                        }
                        if (ch2 == 2) {
                            if (d == null) throw new EmployeeNotCreatedException("Developer not created yet!");
                            d.display();
                        }
                        if (ch2 == 3) {
                            if (t == null) throw new EmployeeNotCreatedException("Tester not created yet!");
                            t.display();
                        }
                        if (ch2 == 4) {
                            if (m == null) throw new EmployeeNotCreatedException("Manager not created yet!");
                            m.display();
                        }
                    } while (ch2 != 5);
                }

                if (ch1 == 3) {
                    do {
                        System.out.println("\t1) Clerk");
                        System.out.println("\t2) Developer");
                        System.out.println("\t3) Tester");
                        System.out.println("\t4) Manager");
                        System.out.println("\t5) Exit");
                        System.out.print("Enter choice: ");
                        ch2 = sc.nextInt();

                        if (ch2 == 1) {
                            if (c == null) throw new EmployeeNotCreatedException("Clerk not created yet!");
                            c.raiseSalary();
                            System.out.println("Salary Raised!");
                        }
                        if (ch2 == 2) {
                            if (d == null) throw new EmployeeNotCreatedException("Developer not created yet!");
                            d.raiseSalary();
                            System.out.println("Salary Raised!");
                        }
                        if (ch2 == 3) {
                            if (t == null) throw new EmployeeNotCreatedException("Tester not created yet!");
                            t.raiseSalary();
                            System.out.println("Salary Raised!");
                        }
                        if (ch2 == 4) {
                            if (m == null) throw new EmployeeNotCreatedException("Manager not created yet!");
                            m.raiseSalary();
                            System.out.println("Salary Raised!");
                        }
                    } while (ch2 != 5);
                }

                if (ch1 == 4) {
                    System.out.println("Thank you!");
                    System.exit(0);
                }
            } while (ch1 != 4);

        } catch (InvalidChoiceException | EmployeeNotCreatedException | SalaryAlreadyRaisedException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number!");
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
