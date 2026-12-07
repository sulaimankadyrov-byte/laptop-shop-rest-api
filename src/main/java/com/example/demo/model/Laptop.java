package com.example.demo.model;

// Entity (POJO) class. One object is one laptop of the shop.
// Spring converts it to JSON and back automatically.
public class Laptop {

    private int id;            // unique number of the laptop
    private String name;       // model name, for example "ROG Strix"
    private String category;   // Gaming laptop, Office laptop or Ultrabook
    private double price;      // price of one laptop
    private int quantity;      // how many laptops are in stock

    // Empty constructor is needed to read an object from JSON
    public Laptop() {
    }

    public Laptop(int id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
