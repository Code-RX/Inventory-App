package com.example.scoutsinventoryapp.model;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "items")
public class Item {
    @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo(name = "item_number")
    private String itemNumber;
    @ColumnInfo(name = "name")
    private String name;
    @ColumnInfo(name = "description")
    private String description;
    @ColumnInfo(name = "category")
    private String category;
    @ColumnInfo(name = "quantity_on_hand")
    private int quantityOnHand;
    @ColumnInfo(name = "min_stock_threshold")
    private int minStockThreshold;
    @ColumnInfo(name = "cost")
    private double cost;

    // Constructor
    public Item(String itemNumber, String name, String description,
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

    public boolean isLowStock() {
        return quantityOnHand <= minStockThreshold;
    }

    public boolean isOutOfStock() {
        return quantityOnHand <= 0;
    }
}
