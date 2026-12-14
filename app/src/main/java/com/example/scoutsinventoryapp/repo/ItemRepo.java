package com.example.scoutsinventoryapp.repo;

import android.content.Context;
import android.widget.Toast;

import com.example.scoutsinventoryapp.model.Item;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ItemRepo {
    private static ItemRepo mItemRepo;
    private final List<Item> mItemList;
    //private final HashMap<String, List<Item>> mItemMap;

    public static ItemRepo getInstance(Context context) {
        if (mItemRepo == null) {
            mItemRepo = new ItemRepo(context);
        }
        return mItemRepo;
    }

    private ItemRepo(Context context) {
        mItemList = new ArrayList<>();
        //mItemMap = new HashMap<>();

        // Initialize the item list
        initializeItemList();
    }

    private void initializeItemList() {
        // Add items to the list
        Item item = new Item("123ABC", "Item 1", "Description 1", "Category 1", 10, 5, 10.0);
        item.setId(1);
        mItemList.add(item);

        item = new Item("456DEF", "Item 2", "Description 2", "Category 2", 5, 3, 15.0);
        item.setId(2);
        mItemList.add(item);
    }

    public List<Item> getAllItems() {
        return mItemList;
    }

    //public List<Item> getItemsByCategory(String category) {
    //    if (mItemMap.containsKey(category)) {
    //        return mItemMap.get(category);
    //    }
    //    return new ArrayList<>();
    //}

    public Item getItemById(int id) {
        for (Item item : mItemList) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

}
