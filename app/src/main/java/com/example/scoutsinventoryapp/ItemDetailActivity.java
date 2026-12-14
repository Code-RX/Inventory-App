package com.example.scoutsinventoryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.scoutsinventoryapp.model.Item;
import com.example.scoutsinventoryapp.repo.AppDatabase;
import com.example.scoutsinventoryapp.utils.UserSession;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ItemDetailActivity  extends AppCompatActivity {

    private AppDatabase db;
    private UserSession userSession;
    private Item currentItem;
    private int itemId = -1;
    private String userRole = "Associate";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_detail);

        // Initialize the database
        db = AppDatabase.getInstance(this);

        userSession = new UserSession(this);

        // Get the item ID from the intent
        if (getIntent() != null) {
            itemId = getIntent().getIntExtra("item_id", -1);
            userRole = userSession.getRole();
        }

        if ("Associate".equalsIgnoreCase(userRole)) {
            findViewById(R.id.buttonDeleteItem).setVisibility(View.GONE);
        } else {
            findViewById(R.id.buttonDeleteItem).setVisibility(View.VISIBLE);
        }

        loadItemDetails();
        setupListeners();

    }

    private void setupListeners() {
        findViewById(R.id.buttonReceiveStock).setOnClickListener(v -> updateItemQuantity(1));
        findViewById(R.id.buttonRemoveStock).setOnClickListener(v -> updateItemQuantity(-1));
        findViewById(R.id.buttonUpdateDirectQty).setOnClickListener(v -> setDirectQuantity());
        findViewById(R.id.buttonDeleteItem).setOnClickListener(v -> deleteItem());
        findViewById(R.id.previousItemIcon).setOnClickListener(v -> finish());
    }

    private void loadItemDetails() {
        if (itemId == -1) return;
        Executors.newSingleThreadExecutor().execute(() -> {
            currentItem = db.itemDao().getItemById(itemId);
            if (currentItem != null) {
                runOnUiThread(() -> {
                   // Update UI with item details
                   TextView itemName = findViewById(R.id.detailItemName);
                   TextView itemNumber = findViewById(R.id.detailItemNumber);
                   TextView itemCategory = findViewById(R.id.detailItemCategory);
                   TextView itemQuantity = findViewById(R.id.detailQuantity);
                   TextView itemMinStock = findViewById(R.id.detailMinStock);
                   TextView itemCost = findViewById(R.id.detailItemCost);

                   itemName.setText(currentItem.getName());
                   itemNumber.setText(currentItem.getItemNumber());
                   itemCategory.setText(currentItem.getCategory());
                   itemQuantity.setText(String.valueOf(currentItem.getQuantityOnHand()));
                   itemMinStock.setText(String.valueOf(currentItem.getMinStockThreshold()));
                   itemCost.setText(String.format(Locale.US, "$%.2f", currentItem.getCost()));
                });
            }
        });
    }

    private void updateItemQuantity(int quantity) {
        if (currentItem == null) return;
        int newQuantity = currentItem.getQuantityOnHand() + quantity;
        updateQuantity(newQuantity);
    }

    private void setDirectQuantity() {
        if (currentItem == null) return;
        String valStr = ((TextView) findViewById(R.id.directQty)).getText().toString();
        if (valStr.isEmpty()) {
            Toast.makeText(this, "Please enter a quantity.", Toast.LENGTH_SHORT).show();
        }
        try {
            int newQuantity = Integer.parseInt(valStr);
            updateQuantity(newQuantity);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid quantity.", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateQuantity(int newQuantity) {
        currentItem.setQuantityOnHand(newQuantity);
        Executors.newSingleThreadExecutor().execute(() -> {
            db.itemDao().updateItem(currentItem);
            runOnUiThread(() -> {
                TextView itemQuantity = findViewById(R.id.detailQuantity);
                itemQuantity.setText(String.valueOf(newQuantity));
                Toast.makeText(this, "Quantity updated.", Toast.LENGTH_SHORT).show();

                if (newQuantity <= currentItem.getMinStockThreshold()) {
                    //TODO: Send SMS notification
                    Toast.makeText(this, "Low stock threshold reached.", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void deleteItem() {
        if (currentItem == null) return;
        Executors.newSingleThreadExecutor().execute(() -> {
            db.itemDao().deleteItem(currentItem);
            runOnUiThread(() -> {
                Toast.makeText(this, "Item deleted.", Toast.LENGTH_SHORT).show();
                finish();
            });
        });
    }
}
