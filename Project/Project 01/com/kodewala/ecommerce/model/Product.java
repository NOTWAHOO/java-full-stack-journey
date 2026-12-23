package com.kodewala.ecommerce.model;

public class Product {
    private int productId;
    private String name;
    private String category;
    private String brand;
    private double price;
    private int quantity;

    public Product(int productId, String name, String category, String brand, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Category: %s | Brand: %s | Price: ₹%.2f | Stock: %d",
                productId, name, category, brand, price, quantity);
    }
}