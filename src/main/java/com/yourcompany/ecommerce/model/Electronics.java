package com.yourcompany.ecommerce.model;

public class Electronics extends Product {
    private String brand;
    private String model;
    private int warrantyPeriodMonths;

    public Electronics(String productId, String name, double price, String description, String brand, String model, int warrantyPeriodMonths) {
        super(productId, name, price, description);
        this.brand = brand;
        this.model = model;
        this.warrantyPeriodMonths = warrantyPeriodMonths;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Electronics Details ---");
        System.out.println("ID: " + getProductId());
        System.out.println("Name: " + getName());
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Warranty: " + warrantyPeriodMonths + " months");
        System.out.println("Price: $" + String.format("%.2f", getPrice()));
        System.out.println("Description: " + getDescription());
    }

    // Getters for Electronics-specific attributes
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getWarrantyPeriodMonths() {
        return warrantyPeriodMonths;
    }
}