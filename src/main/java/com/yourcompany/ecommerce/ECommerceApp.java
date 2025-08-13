package com.yourcompany.ecommerce;

import com.yourcompany.ecommerce.model.Book;
import com.yourcompany.ecommerce.model.Clothing;
import com.yourcompany.ecommerce.model.Electronics;
import com.yourcompany.ecommerce.model.Product;
import com.yourcompany.ecommerce.service.ShoppingCart;

import java.util.ArrayList;
import java.util.List;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ECommerceApp {
    private static List<Product> productCatalog = new ArrayList<>();
    private static ShoppingCart shoppingCart = new ShoppingCart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeProducts();

        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); 

                switch (choice) {
                    case 1:
                        browseProducts();
                        break;
                    case 2:
                        addToCart();
                        break;
                    case 3:
                        shoppingCart.viewCart();
                        break;
                    case 4:
                        removeFromCart();
                        break;
                    case 5:
                        checkout();
                        break;
                    case 6:
                        System.out.println("Thank you for shopping with us! Goodbye.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                choice = 0;
            }
            System.out.println();
        } while (choice != 6);

        scanner.close();
    }

    private static void initializeProducts() {
        productCatalog.add(new Book("B001", "The Wings of Fire", 250, "Autobiography of Dr.APJ Abdul Kalam", "", "978-0618053267", "Autobiography"));
        productCatalog.add(new Electronics("E001", "HP Pavalion 15", 75000, "High-performance laptop for professionals.", "TechBrand", "ProX-2023", 24));
        productCatalog.add(new Clothing("C001", "Loose Jeans", 2500, "Comfortable cotton t-shirt.", "M", "Blue", "Cotton"));
        productCatalog.add(new Book("B002", "The Tatas", 250, "The Autobiography of the the Tata Family.", "Girish Kuber", "978-0451524935", "Autoniography"));
        productCatalog.add(new Electronics("E002", "Wireless Headphones", 79.99, "Noise-cancelling over-ear headphones.", "SoundMaster", "Elite Audio", 12));
    }

    private static void displayMenu() {
        System.out.println("--- E-commerce System Menu ---");
        System.out.println("1. Browse Products");
        System.out.println("2. Add to Cart");
        System.out.println("3. View Cart");
        System.out.println("4. Remove from Cart");
        System.out.println("5. Checkout");
        System.out.println("6. Exit");
    }

    private static void browseProducts() {
        if (productCatalog.isEmpty()) {
            System.out.println("No products available in the catalog.");
            return;
        }
        System.out.println("\n--- Available Products ---");
        for (Product product : productCatalog) {
            product.displayDetails();
            System.out.println("--------------------------");
        }
    }

    private static void addToCart() {
        System.out.print("Enter Product ID to add to cart: ");
        String productId = scanner.nextLine();

        Product selectedProduct = null;
        for (Product p : productCatalog) {
            if (p.getProductId().equalsIgnoreCase(productId)) {
                selectedProduct = p;
                break;
            }
        }

        if (selectedProduct == null) {
            System.out.println("Product with ID '" + productId + "' not found.");
            return;
        }

        System.out.print("Enter quantity: ");
        try {
            int quantity = scanner.nextInt();
            scanner.nextLine();
            shoppingCart.addItem(selectedProduct, quantity);
        } catch (InputMismatchException e) {
            System.out.println("Invalid quantity. Please enter a number.");
            scanner.nextLine();
        }
    }

    private static void removeFromCart() {
        if (shoppingCart.isCartEmpty()) {
            System.out.println("Your cart is empty. Nothing to remove.");
            return;
        }
        shoppingCart.viewCart();
        System.out.print("Enter Product ID to remove from cart: ");
        String productId = scanner.nextLine();
        shoppingCart.removeItem(productId);
    }

    private static void checkout() {
        if (shoppingCart.isCartEmpty()) {
            System.out.println("Your cart is empty. Cannot checkout.");
            return;
        }
        System.out.println("\n--- Proceeding to Checkout ---");
        shoppingCart.viewCart();
        System.out.println("Total amount to pay: $" + String.format("%.2f", shoppingCart.calculateTotal()));
        System.out.println("Simulating payment processing...");
        System.out.println("Order placed successfully! Your items will be shipped shortly.");
        shoppingCart.clearCart(); 
    }
}
