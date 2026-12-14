package com.example.scoutsinventoryapp.model;

import androidx.annotation.NonNull;

public class Item {
    private int id;
    private String itemNumber;
    private String name;
    private String description;
    private String category;
    private int quantityOnHand;
    private int minStockThreshold;
    private double cost;

    // Constructor
    public Item(@NonNull String itemNumber, @NonNull String name, String description,
                String category, int quantityOnHand, int minStockThreshold, double cost) {
        this.itemNumber = itemNumber;
        this.name = name;
        this.description = description;
        this.category = category;
        this.quantityOnHand = quantityOnHand;
        this.minStockThreshold = minStockThreshold;
        this.cost = cost;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItemNumber() {
        return itemNumber;
    }

    public void setItemNumber(String itemNumber) {
        this.itemNumber = itemNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantityOnHand() {
        return quantityOnHand;
    }

    public void setQuantityOnHand(int quantityOnHand) {
        this.quantityOnHand = quantityOnHand;
    }

    public int getMinStockThreshold() {
        return minStockThreshold;
    }

    public void setMinStockThreshold(int minStockThreshold) {
        this.minStockThreshold = minStockThreshold;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }
}
