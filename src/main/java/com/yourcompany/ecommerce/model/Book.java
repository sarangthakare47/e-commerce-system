package com.yourcompany.ecommerce.model;

public class Book extends Product {
    private String author;
    private String isbn;
    private String genre;

    public Book(String productId, String name, double price, String description, String author, String isbn, String genre) {
        super(productId, name, price, description);
        this.author = author;
        this.isbn = isbn;
        this.genre = genre;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Book Details ---");
        System.out.println("ID: " + getProductId());
        System.out.println("Title: " + getName());
        System.out.println("Author: " + author);
        System.out.println("Genre: " + genre);
        System.out.println("ISBN: " + isbn);
        System.out.println("Price: $" + String.format("%.2f", getPrice()));
        System.out.println("Description: " + getDescription());
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getGenre() {
        return genre;
    }
}