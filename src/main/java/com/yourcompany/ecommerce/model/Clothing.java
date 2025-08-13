package com.yourcompany.ecommerce.model;

public class Clothing extends Product {
    private String size;
    private String color;
    private String material;

    public Clothing(String productId, String name, double price, String description, String size, String color, String material) {
        super(productId, name, price, description);
        this.size = size;
        this.color = color;
        this.material = material;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Clothing Details ---");
        System.out.println("ID: " + getProductId());
        System.out.println("Name: " + getName());
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
        System.out.println("Price: $" + String.format("%.2f", getPrice()));
        System.out.println("Description: " + getDescription());
    }

    // Getters for Clothing-specific attributes
    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }
}
