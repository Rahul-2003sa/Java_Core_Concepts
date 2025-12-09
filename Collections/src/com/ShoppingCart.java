package com;

import java.util.*;

class Item {
    int id;
    String name;
    double price;
    int quantity;

    Item(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    public String toString() {
        return id + " | " + name + " | " + price + " x " + quantity + " = " + getTotalPrice();
    }
}

public class ShoppingCart {
    private static List<Item> cart = new ArrayList<>();
    public static void addItem(int id, String name, double price, int qty) {
        cart.add(new Item(id, name, price, qty));
        System.out.println( name + " added to cart.");
    }
    public static void removeItem(int id) {
        boolean found = false;
        Iterator<Item> it = cart.iterator();
        while(it.hasNext()) {
            Item item = it.next();
            if(item.id == id) {
                it.remove();
                System.out.println(  item.name + " removed from cart.");
                found = true;
                break;
            }
        }
        if(!found) {
            System.out.println("Item with ID " + id + " not found in cart!");
        }
    }
    public static void displayCart() {
        if(cart.isEmpty()) {
            System.out.println(" Cart is empty.");
        } else {
            System.out.println("---- Shopping Cart ----");
            for(Item i : cart) {
                System.out.println(i);
            }
        }
    }
    public static void calculateTotal() {
        double total = 0;
        for(Item i : cart) {
            total += i.getTotalPrice();
        }
        System.out.println(" Total Amount = " + total);
    }

    public static void main(String[] args) {
        addItem(1, "Laptop", 50000, 1);
        addItem(2, "Mouse", 500, 2);
        addItem(3, "Keyboard", 1200, 1);
        displayCart();
        calculateTotal();
        removeItem(2); 
        displayCart();
        calculateTotal();
    }
}

