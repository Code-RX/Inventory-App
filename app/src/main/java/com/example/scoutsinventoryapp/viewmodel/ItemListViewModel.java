package com.example.scoutsinventoryapp.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.scoutsinventoryapp.model.Item;
import com.example.scoutsinventoryapp.repo.ItemRepo;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ItemListViewModel extends AndroidViewModel {
    // TODO: Add LiveData properties for the item list and category list.
    private final LiveData<List<Item>> rawItemList;
    private final LiveData<List<String>> rawCategoryList;

    /**
     * Constructor for the ItemListViewModel that initializes the LiveData properties.
     * @param application The application context.
     */
    public ItemListViewModel(@NonNull Application application) {
        super(application);
        ItemRepo itemRepo = new ItemRepo(application);
        rawItemList = itemRepo.getAllItemsLiveData();
        rawCategoryList = itemRepo.getCategoriesLiveData();
        // TODO: Initialize the LiveData properties.
    }

    public LiveData<List<Item>> getRawItemList() {
        return rawItemList;
    }

    public LiveData<List<String>> getCategories() {
        return rawCategoryList;
    }

    /**
     * Gets the size of the item list.
     * @param items The list of items.
     * @return The size of the item list.
     */
    public int getTotalItems(List<Item> items) {
        return items != null ? items.size() : 0;
    }

    /**
     * Gets the total value of the items in the list.
     * @param items The list of items.
     * @return The total value of the items.
     */
    public double getTotalValue(List<Item> items) {
        if (items == null || items.isEmpty()) return 0.0;

        double sum = 0;
        for (Item item : items) {
            sum += (item.getQuantityOnHand() * item.getCost());
        }
        return sum;
    }

    /**
     * Gets the count of low stock items in the list.
     * @param items The list of items.
     * @return The count of low stock items.
     */
    public int getLowStockCount(List<Item> items) {
        if (items == null) return 0;
        int count = 0;
        for (Item item : items) {
            if (item.isLowStock()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Gets the count of categories in the list.
     * @param items The list of items.
     * @return The count of categories.
     */
    public int getCategoryCount(List<Item> items) {
        if (items == null) return 0;
        Set<String> categorySet = new HashSet<>();
        for (Item item : items) {
            if (item.getCategory() != null && !item.getCategory().trim().isEmpty()) {
                categorySet.add(item.getCategory().trim().toLowerCase());
            }
        }
        return categorySet.size();
    }

    // TODO: Add methods to implement the search functionality and category filters.
}
