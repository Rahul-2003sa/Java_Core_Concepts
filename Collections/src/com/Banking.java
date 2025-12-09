package com;

import java.util.*;

class BankAccount {
    int accNo;
    String holderName;
    double balance;
    ArrayList<String> history;  

    BankAccount(int accNo, String holderName, double balance) {
        this.accNo = accNo;
        this.holderName = holderName;
        this.balance = balance;
        this.history = new ArrayList<>();
        history.add("Account created with balance: " + balance);
    }

    void deposit(double amount) {
        balance += amount;
        history.add("Deposited: " + amount + " | New Balance: " + balance);
        System.out.println("Deposit successful! Current balance: " + balance);
    }

    void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            history.add("Withdrawn: " + amount + " | New Balance: " + balance);
            System.out.println("Withdrawal successful! Current balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
            history.add("Failed withdrawal attempt: " + amount + " (Insufficient balance)");
        }
    }

    void showHistory() {
        System.out.println("Transaction history for " + holderName + " (AccNo: " + accNo + ")");
        for(String t : history) {
            System.out.println(t);
        }
    }
}

public class Banking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount(101, "Rahul", 5000); // sample account

        while(true) {
            System.out.println("\n----- Banking Menu -----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Transaction History");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                System.out.print("Enter amount to deposit: ");
                double amt = sc.nextDouble();
                acc.deposit(amt);
            }
            else if(choice == 2) {
                System.out.print("Enter amount to withdraw: ");
                double amt = sc.nextDouble();
                acc.withdraw(amt);
            }
            else if(choice == 3) {
                acc.showHistory();
            }
            else if(choice == 4) {
                System.out.println("Thank you for banking with us!");
                System.exit(0);
            }
            else {
                System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

