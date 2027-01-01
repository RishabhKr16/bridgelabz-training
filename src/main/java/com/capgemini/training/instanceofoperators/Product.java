package com.capgemini.training.instanceofoperators;

class Product {
    private static double discount = 10;

    private String productName;
    private double price;
    private int quantity;
    private final String productID;

    public Product(String productName, double price, int quantity, String productID) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.productID = productID;
    }

    public void displayDetails() {
        double total = price * quantity;
        double finalCost = total - (total * discount / 100);

        System.out.println("Product: " + productName);
        System.out.println("Product ID: " + productID);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total after discount: " + finalCost);
    }

    public static void updateDiscount(double value) {
        if (value >= 0 && value <= 100) {
            discount = value;
        }
    }
}

class ProductDemo {
    public static void main(String[] args) {
        Object obj = new Product("Headphones", 2000, 2, "P101");

        Product.updateDiscount(15);
        if (obj instanceof Product) {
            Product product = (Product) obj;
            product.displayDetails();
        }
    }
}
