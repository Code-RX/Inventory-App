package com.example.scoutsinventoryapp.repo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.scoutsinventoryapp.model.Item;

import java.util.List;

@Dao
public interface ItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertItem(Item item);

    @Update
    int updateItem(Item item);

    @Delete
    int deleteItem(Item item);

    @Query("SELECT * FROM items ORDER BY name ASC")
    LiveData<List<Item>> getAllItemsLiveData();

    @Query("SELECT * FROM items WHERE id = :id LIMIT 1")
    Item getItemById(int id);

    @Query("SELECT * FROM items WHERE id = :id LIMIT 1")
    LiveData<Item> getItemByIdLiveData(int id);

    @Query("SELECT DISTINCT category FROM items WHERE category IS NOT NULL AND category != '' ORDER BY category ASC")
    LiveData<List<String>> getCategoriesLiveData();

    @Query("SELECT DISTINCT category FROM items WHERE category IS NOT NULL AND category != '' ORDER BY category ASC")
    List<String> getCategoriesSync();
}
