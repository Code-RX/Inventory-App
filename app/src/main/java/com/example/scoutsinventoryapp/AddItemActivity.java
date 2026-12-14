package com.example.scoutsinventoryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.scoutsinventoryapp.model.Item;
import com.example.scoutsinventoryapp.repo.ItemRepo;

import java.util.ArrayList;
import java.util.List;


public class AddItemActivity extends AppCompatActivity {
    private ItemRepo itemRepo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_item);

        itemRepo = new ItemRepo(this);

        populateSpinner();

        // Set up on-click listeners for buttons
        findViewById(R.id.add_item_button).setOnClickListener(this::handleAdd);
        findViewById(R.id.cancel_add_item).setOnClickListener(this::handleCancel);

    }
    private void populateSpinner() {
        // TODO: Populate spinner with categories (Static for demo)
        List<String> categories = new ArrayList<>();
        categories.add("Hardware");
        categories.add("Office Supplies");
        categories.add("Other");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Spinner spinner = findViewById(R.id.categorySpinner);
        spinner.setAdapter(adapter);
    }
    private void handleAdd(View view) {
        String itemName = ((TextView) findViewById(R.id.addItem)).getText().toString();
        String itemNumber = ((TextView) findViewById(R.id.addItemNumber)).getText().toString();
        String category = ((Spinner) findViewById(R.id.categorySpinner)).getSelectedItem().toString();
        int quantity = Integer.parseInt(((TextView) findViewById(R.id.addQty)).getText().toString());
        int minStock = Integer.parseInt(((TextView) findViewById(R.id.addMinStock)).getText().toString());
        double cost = Double.parseDouble(((TextView) findViewById(R.id.addItemCost)).getText().toString());

        // Add item to inventory
        if (itemName.isEmpty() || itemNumber.isEmpty() || category.isEmpty()) {
            Toast.makeText(this, "All required fields must be completed.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (quantity == 0 || minStock ==0 || cost == 0) {
            Toast.makeText(this, "Quantity, minimum stock, and cost must be greater than 0.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Item newItem = new Item(itemNumber, itemName, "", category, quantity, minStock, cost);

            itemRepo.insertItem(newItem, new ItemRepo.OperationCallback() {
                @Override
                public void onSuccess() {
                    runOnUiThread(() -> {
                        Toast.makeText(AddItemActivity.this, "Item '" + itemName + "' with cost $" + cost + " has been added successfully!", Toast.LENGTH_SHORT).show();
                        finish();
                    });
                }

                @Override
                public void onError(String message) {
                    runOnUiThread(() -> {
                        Toast.makeText(AddItemActivity.this, message, Toast.LENGTH_SHORT).show();
                    });
                }
            });


        } catch (NumberFormatException e) {
            Toast.makeText(AddItemActivity.this, "Please enter valid numbers for quantity, minimum stock, and cost.", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleCancel(View view) {
        // Navigate back to dashboard
        finish();
    }
}
