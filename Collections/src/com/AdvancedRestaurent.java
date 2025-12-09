package com;

import java.util.*;

// Food item class with a clean Veg flag and a course/type field
class FoodItem {
    int id;
    String name;
    double price;
    boolean isVeg;     // ✅ reliable veg/non-veg filter
    String type;       // Starter | Main | Beverage | Dessert

    FoodItem(int id, String name, double price, boolean isVeg, String type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.isVeg = isVeg;
        this.type = type;
    }

    void display() {
        System.out.println(
            id + ". " + name + " - ₹" + price + " (" + (isVeg ? "Veg" : "Non-Veg") + ", " + type + ")"
        );
    }
}

// Order item (what customer buys)
class OrderItem {
    FoodItem item;
    int quantity;
    long orderTime;

    OrderItem(FoodItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
        this.orderTime = System.currentTimeMillis();
    }

    double getTotal() {
        return item.price * quantity;
    }

    void display() {
        System.out.println(item.name + " x " + quantity + " = ₹" + getTotal());
    }

    // Simple prep-time model
    int getPreparationTime() {
        // Base time by course + per-quantity add-on
        int base;
        if ("Starter".equalsIgnoreCase(item.type)) base = 6;
        else if ("Main".equalsIgnoreCase(item.type)) base = 10;
        else if ("Dessert".equalsIgnoreCase(item.type)) base = 4;
        else /* Beverage */ base = 3;
        return base + (2 * quantity); // seconds
    }
}

// Priority queue: first-come-first-serve
class OrderComparator implements Comparator<OrderItem> {
    public int compare(OrderItem o1, OrderItem o2) {
        return Long.compare(o1.orderTime, o2.orderTime);
    }
}

public class AdvancedRestaurent{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<FoodItem> menu = new ArrayList<>();
        ArrayList<OrderItem> cart = new ArrayList<>();
        PriorityQueue<OrderItem> kitchenQueue = new PriorityQueue<>(new OrderComparator());

        // ===== Expanded Menu =====
        menu.add(new FoodItem(1,  "Paneer Tikka",          220, true,  "Starter"));
        menu.add(new FoodItem(2,  "Hara Bhara Kebab",      180, true,  "Starter"));
        menu.add(new FoodItem(3,  "French Fries",          120, true,  "Starter"));
        menu.add(new FoodItem(4,  "Gobi Manchurian",       190, true,  "Starter"));
        menu.add(new FoodItem(5,  "Chicken Wings",         260, false, "Starter"));
        menu.add(new FoodItem(6,  "Chilli Chicken",        270, false, "Starter"));
        menu.add(new FoodItem(7,  "Fish Fingers",          300, false, "Starter"));

        menu.add(new FoodItem(8,  "Veg Biryani",           200, true,  "Main"));
        menu.add(new FoodItem(9,  "Paneer Butter Masala",  260, true,  "Main"));
        menu.add(new FoodItem(10, "Dal Tadka",             180, true,  "Main"));
        menu.add(new FoodItem(11, "Butter Naan",            45, true,  "Main"));

        menu.add(new FoodItem(12, "Chicken Biryani",       280, false, "Main"));
        menu.add(new FoodItem(13, "Butter Chicken",        320, false, "Main"));
        menu.add(new FoodItem(14, "Mutton Curry",          360, false, "Main"));
        menu.add(new FoodItem(15, "Prawn Masala",          340, false, "Main"));

        menu.add(new FoodItem(16, "Cold Coffee",            90, true,  "Beverage"));
        menu.add(new FoodItem(17, "Masala Chai",            40, true,  "Beverage"));
        menu.add(new FoodItem(18, "Lime Soda",              60, true,  "Beverage"));

        menu.add(new FoodItem(19, "Gulab Jamun (2 pc)",     70, true,  "Dessert"));
        menu.add(new FoodItem(20, "Ice Cream Scoop",        80, true,  "Dessert"));

        while (true) {
            System.out.println("\n----- Restaurant Menu -----");
            System.out.println("1. Show All Items");
            System.out.println("2. Show Veg Items");
            System.out.println("3. Show Non-Veg Items");
            System.out.println("4. Show Starters");
            System.out.println("5. Place Order");
            System.out.println("6. Repeat Last Order");
            System.out.println("7. Generate Bill");
            System.out.println("8. Where is My Order?");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("----- All Items -----");
                for (FoodItem f : menu) f.display();
            }
            else if (choice == 2) {
                System.out.println("----- Veg Items -----");
                for (FoodItem f : menu) if (f.isVeg) f.display();     // ✅ exact veg check
            }
            else if (choice == 3) {
                System.out.println("----- Non-Veg Items -----");
                for (FoodItem f : menu) if (!f.isVeg) f.display();    // ✅ exact non-veg check
            }
            else if (choice == 4) {
                System.out.println("----- Starters -----");
                for (FoodItem f : menu) if ("Starter".equalsIgnoreCase(f.type)) f.display();
            }
            else if (choice == 5) {
                System.out.print("Enter Food ID: ");
                int id = sc.nextInt();
                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                FoodItem chosen = null;
                for (FoodItem f : menu) {
                    if (f.id == id) { chosen = f; break; }
                }
                if (chosen == null) {
                    System.out.println("⚠️ Invalid Food ID!");
                } else if (qty <= 0) {
                    System.out.println("⚠️ Quantity must be positive!");
                } else {
                    OrderItem order = new OrderItem(chosen, qty);
                    cart.add(order);
                    kitchenQueue.add(order);
                    System.out.println("✅ Added " + chosen.name + " x " + qty + " to cart.");
                }
            }
            else if (choice == 6) {
                if (cart.isEmpty()) {
                    System.out.println("⚠️ No previous order to repeat!");
                } else {
                    OrderItem last = cart.get(cart.size() - 1);
                    OrderItem repeat = new OrderItem(last.item, last.quantity);
                    cart.add(repeat);
                    kitchenQueue.add(repeat);
                    System.out.println("🔁 Repeated last order: " + last.item.name + " x " + last.quantity);
                }
            }
            else if (choice == 7) {
                if (cart.isEmpty()) {
                    System.out.println("🧾 Cart is empty!");
                } else {
                    System.out.println("----- Your Bill -----");
                    double total = 0;
                    for (OrderItem o : cart) {
                        o.display();
                        total += o.getTotal();
                    }
                    System.out.println("--------------------");
                    System.out.println("Grand Total = ₹" + total);
                }
            }
            else if (choice == 8) {
                if (kitchenQueue.isEmpty()) {
                    System.out.println("🍽️ No active orders in the kitchen!");
                } else {
                    OrderItem current = kitchenQueue.peek(); // Next order to finish
                    long now = System.currentTimeMillis();
                    long elapsed = (now - current.orderTime) / 1000; // seconds
                    int prepTime = current.getPreparationTime();
                    if (elapsed >= prepTime) {
                        System.out.println("✅ Your order (" + current.item.name + ") is ready!");
                        kitchenQueue.poll(); // remove finished order
                    } else {
                        System.out.println("⏳ Your order (" + current.item.name + ") will be ready in " + (prepTime - elapsed) + " seconds.");
                    }
                }
            }
            else if (choice == 9) {
                System.out.println("👋 Thank you for dining with us!");
                System.exit(0);
            }
            else {
                System.out.println("⚠️ Invalid choice! Try again.");
            }
        }
    }
}
