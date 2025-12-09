package com;

import java.util.*;

class Book {
    String title;
    String author;
    boolean isAvailable;

    Book(String title, String author, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    void display() {
        System.out.println("Title: " + title + ", Author: " + author + ", Available: " + (isAvailable ? "Yes" : "No"));
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> library = new ArrayList<>();

        // Preload some books
        library.add(new Book("Java Basics", "James Gosling", true));
        library.add(new Book("Python 101", "Guido van Rossum", false));
        library.add(new Book("C++ Primer", "Bjarne Stroustrup", true));

        while(true) {
            System.out.println("\n----- Library Menu -----");
            System.out.println("1. Check Book Availability");
            System.out.println("2. Display All Books");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  // consume newline

            if(choice == 1) {
                System.out.print("Enter book title to search: ");
                String searchTitle = sc.nextLine();
                boolean found = false;
                for(Book b : library) {
                    if(b.title.equalsIgnoreCase(searchTitle)) {
                        System.out.println("Book found!");
                        b.display();
                        found = true;
                        break;
                    }
                }
                if(!found) {
                    System.out.println("Book not found in the library.");
                }
            }
            if(choice == 2) {
                System.out.println("All books in library:");
                for(Book b : library) {
                    b.display();
                }
            }
            if(choice == 3) {
                System.out.println("Thank you for using the Library System!");
                System.exit(0);
            }
            else {
                System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
