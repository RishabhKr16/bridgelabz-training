package com.capgemini.training.classesandobjects;

import java.util.Scanner;

public class CartItem {
    private String itemName;
    private double price;
    private int quantity;

    public CartItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void addItem(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }

    public void removeItem(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
        } else {
            System.out.println("Invalid quantity to remove.");
        }
    }

    public double calculateTotalCost() {
        return price * quantity;
    }

    public void displayCart() {
        System.out.println("Item: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + calculateTotalCost());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter item name: ");
        String name = sc.nextLine();
        System.out.print("Enter item price: ");
        double price = sc.nextDouble();
        System.out.print("Enter initial quantity: ");
        int quantity = sc.nextInt();

        CartItem item = new CartItem(name, price, quantity);
        int choice;

        do {
            System.out.println("\n1. Add item quantity\n2. Remove item quantity\n3. Display cart\n0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Quantity to add: ");
                    item.addItem(sc.nextInt());
                    break;
                case 2:
                    System.out.print("Quantity to remove: ");
                    item.removeItem(sc.nextInt());
                    break;
                case 3:
                    item.displayCart();
                    break;
                case 0:
                    item.displayCart();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
