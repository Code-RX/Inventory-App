package com.example.scoutsinventoryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;


public class AddItemActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_item);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_add_item), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // initialize spinner
        populateSpinner();

        // Set up on-click listeners for buttons
        findViewById(R.id.add_item_button).setOnClickListener(this::handleAdd);
        findViewById(R.id.cancel_add_item).setOnClickListener(this::handleCancel);

    }
    private void populateSpinner() {
        // TODO: Populate spinner with categories (Static for demo)
        List<String> categories = new ArrayList<>();
        categories.add("Category 1");
        categories.add("Category 2");
        categories.add("Category 3");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Spinner spinner = findViewById(R.id.categorySpinner);
        spinner.setAdapter(adapter);
    }
    private void handleAdd(View view) {
        // TODO: Validate inputs

        // Get inputs
        String itemName = ((TextView) findViewById(R.id.addItem)).getText().toString();
        String itemNumber = ((TextView) findViewById(R.id.addItemNumber)).getText().toString();
        int quantity = Integer.parseInt(((TextView) findViewById(R.id.addQty)).getText().toString());
        int minStock = Integer.parseInt(((TextView) findViewById(R.id.addMinStock)).getText().toString());
        double cost = Double.parseDouble(((TextView) findViewById(R.id.addItemCost)).getText().toString());

        // TODO: Add item to inventory

        // TODO: Show success message (Using toast for demo)
        Toast.makeText(this, "Item '" + itemName + "' with cost $" + cost + " has been added successfully!", Toast.LENGTH_SHORT).show();

        // Navigate back to dashboard
        finish();
    }

    private void handleCancel(View view) {
        // Navigate back to dashboard
        finish();
    }
}
