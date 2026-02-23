package com.example.test2;

public class Product {
    private int id, price, stock;
    private String name, description, category;

    public Product(int id, String name, String description, int price, int stock, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getPrice() { return price; }
    public int getStock() { return stock; }
    public String getCategory() { return category; }
}
