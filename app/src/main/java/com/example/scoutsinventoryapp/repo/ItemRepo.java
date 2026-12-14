package com.example.scoutsinventoryapp.repo;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.scoutsinventoryapp.repo.AppDatabase;
import com.example.scoutsinventoryapp.repo.ItemDao;
import com.example.scoutsinventoryapp.model.Item;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Repository class for managing inventory items.
 * This class provides asynchronous methods to interact with the database.
 * OperationCallback is used to notify the caller when an operation is complete.
 * QuantityCallback is used to notify the caller when the quantity of an item is updated.
 * Each method follows the same pattern.
 */
public class ItemRepo {

    private final ItemDao itemDao;
    private final ExecutorService executor;

    public interface OperationCallback {
        void onSuccess();
        void onError(String message);
    }

    public interface QuantityCallback {
        void onSuccess(Item updatedItem);
        void onError(String message);
    }

    /**
     *  Constructor for the ItemRepo class.
     * @param context The application context.
     */
    public ItemRepo(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        itemDao = db.itemDao();
        executor = Executors.newSingleThreadExecutor();
    }

    /**
     * Retrieves a LiveData list of all items from the database.
     * @return LiveData list of all items.
     */
    public LiveData<List<Item>> getAllItemsLiveData() {
        return itemDao.getAllItemsLiveData();
    }

    /**
     * Retrieves a LiveData list of categories from the database.
     * @return LiveData list of categories.
     */
    public LiveData<List<String>> getCategoriesLiveData() {
        return itemDao.getCategoriesLiveData();
    }

    /**
     * Retrieves a LiveData item by its ID from the database.
     * @param id The ID of the item to retrieve.
     * @return LiveData item with the specified ID.
     */
    public LiveData<Item> getItemByIdLiveData(int id) {
        return itemDao.getItemByIdLiveData(id);
    }

    /**
     * Inserts a new item into the database.
     * @param item The item to insert.
     * @param callback The callback to notify when the operation is complete.
     */
    public void insertItem(Item item, OperationCallback callback) {
        // Set up the executor to run the database operation on a background thread
        executor.execute(() -> {
            try {
                // Try to insert the item in the database
                long id = itemDao.insertItem(item);
                // Room returns the number of rows updated
                // If it's greater than 0, then the operation was successful
                if (id > 0) {
                    item.setId((int) id);
                    if (callback != null) callback.onSuccess();
                } else {
                    if (callback != null) callback.onError("Failed to insert item.");
                }
            } catch (Exception e) { // if there's an error, pass it to the callback
                if (callback != null) callback.onError(e.getMessage());
            }
        });
    }

    /**
     * Updates an existing item in the database.
     * @param item The item to update.
     * @param callback The callback to notify when the operation is complete.
     */
    public void updateItem(Item item, OperationCallback callback) {
        executor.execute(() -> {
            try {
                // Try to update the item in the database
                int rows = itemDao.updateItem(item);
                if (rows > 0) {
                    if (callback != null) callback.onSuccess();
                } else {
                    if (callback != null) callback.onError("Failed to update item.");
                }
            } catch (Exception e) {
                if (callback != null) callback.onError(e.getMessage());
            }
        });
    }

    /**
     * Deletes an item from the database.
     * @param item The item to delete.
     * @param callback The callback to notify when the operation is complete.
     */
    public void deleteItem(Item item, OperationCallback callback) {
        executor.execute(() -> {
            try {
                // Try to delete the item from the database
                int rows = itemDao.deleteItem(item);
                if (rows > 0) {
                    if (callback != null) callback.onSuccess();
                } else {
                    if (callback != null) callback.onError("Failed to delete item.");
                }
            } catch (Exception e) {
                if (callback != null) callback.onError(e.getMessage());
            }
        });
    }

    /**
     * Adjusts the quantity of an item by a given delta.
     * @param itemId The ID of the item to adjust.
     * @param delta The change in quantity.
     * @param callback The callback to notify when the operation is complete.
     */
    public void adjustQuantity(int itemId, int delta, QuantityCallback callback) {
        executor.execute(() -> {
            try {
                // Get the item from the database
                Item item = itemDao.getItemById(itemId);
                if (item == null) {
                    // If the item is not found, notify the callback
                    if (callback != null) callback.onError("Item not found.");
                    return;
                }
                // Calculate the new quantity and update the item
                int newQty = Math.max(0, item.getQuantityOnHand() + delta);
                // Update the item oh hand quantity in the item object
                item.setQuantityOnHand(newQty);
                // Update the item in the database
                itemDao.updateItem(item);
                if (callback != null) callback.onSuccess(item);
            } catch (Exception e) {
                if (callback != null) callback.onError(e.getMessage());
            }
        });
    }

    /**
     * Sets the quantity of an item to a specific value.
     * @param itemId The ID of the item to set the quantity for.
     * @param newQty The new quantity value.
     * @param callback The callback to notify when the operation is complete.
     */
    public void setQuantity(int itemId, int newQty, QuantityCallback callback) {
        executor.execute(() -> {
            try {
                Item item = itemDao.getItemById(itemId);
                if (item == null) {
                    if (callback != null) callback.onError("Item not found.");
                    return;
                }
                // Overwrite the quantity with the new value
                item.setQuantityOnHand(Math.max(0, newQty));
                // Update the item in the database
                itemDao.updateItem(item);
                if (callback != null) callback.onSuccess(item);
            } catch (Exception e) {
                if (callback != null) callback.onError(e.getMessage());
            }
        });
    }
}
