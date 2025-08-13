package com.yourcompany.ecommerce.service;

import com.yourcompany.ecommerce.model.CartItem;
import com.yourcompany.ecommerce.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ShoppingCart {
    private List<CartItem> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        
        Optional<CartItem> existingItem = items.stream()
            .filter(item -> item.getProduct().getProductId().equals(product.getProductId()))
            .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + quantity);
            System.out.println(quantity + " of " + product.getName() + " added to cart. New quantity: " + existingItem.get().getQuantity());
        } else {
            items.add(new CartItem(product, quantity));
            System.out.println(quantity + " of " + product.getName() + " added to cart.");
        }
    }

    public void removeItem(String productId) {
        boolean removed = items.removeIf(item -> item.getProduct().getProductId().equals(productId));
        if (removed) {
            System.out.println("Product with ID " + productId + " removed from cart.");
        } else {
            System.out.println("Product with ID " + productId + " not found in cart.");
        }
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("\nYour shopping cart is empty.");
            return;
        }
        System.out.println("\n--- Your Shopping Cart ---");
        System.out.printf("%-15s %-30s %-10s %-10s %-15s%n", "Product ID", "Name", "Price", "Quantity", "Total");
        System.out.println("---------------------------------------------------------------------------------");
        for (CartItem item : items) {
            Product p = item.getProduct();
            System.out.printf("%-15s %-30s $%-9.2f %-10d $%-14.2f%n",
                              p.getProductId(), p.getName(), p.getPrice(), item.getQuantity(), item.getTotalItemPrice());
        }
        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("%-65s $%.2f%n", "Cart Total:", calculateTotal());
        System.out.println("---------------------------------------------------------------------------------\n");
    }

    public double calculateTotal() {
        return items.stream()
                    .mapToDouble(CartItem::getTotalItemPrice)
                    .sum();
    }

    public void clearCart() {
        items.clear();
        System.out.println("Cart cleared. Proceeding to checkout simulation.");
    }

    public boolean isCartEmpty() {
        return items.isEmpty();
    }
}
