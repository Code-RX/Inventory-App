package com.example.scoutsinventoryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.scoutsinventoryapp.repo.AppDatabase;
import com.example.scoutsinventoryapp.repo.ItemDao;
import com.example.scoutsinventoryapp.utils.UserSession;
import com.example.scoutsinventoryapp.viewmodel.ItemListViewModel;


public class DashboardActivity extends AppCompatActivity {

    private ItemListViewModel viewModel;

    private UserSession userSession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        userSession = new UserSession(this);
        viewModel = new ViewModelProvider(this).get(ItemListViewModel.class);

        setupUI();
        setupListeners();
        loadDashboardKPIs();

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboardKPIs();
    }

    private void setupUI() {
        // Initialize UI elements
        TextView welcomeText = findViewById(R.id.welcomeMessage);
        welcomeText.setText(getString(R.string.welcome_message, userSession.getUsername()));

        TextView roleBadge = findViewById(R.id.roleBadge);
        roleBadge.setText(String.format("Role: %s", userSession.getRole()));

        // hide or show the FAB based on the role
        findViewById(R.id.fabAddItem).setVisibility(userSession.getRole().equals("ASSOCIATE") ? View.GONE : View.VISIBLE);
    }

    private void setupListeners() {
        // Set up click listeners for navigation buttons
        findViewById(R.id.settingsIcon).setOnClickListener(this::navigateToSettings);
        findViewById(R.id.buttonViewInventory).setOnClickListener(this::navigateToInventory);
        findViewById(R.id.fabAddItem).setOnClickListener(this::navigateToAddItem);
    }
    private void loadDashboardKPIs() {
        viewModel.getRawItemList().observe(this, items -> {
            if (items != null) {
                int totalItems = viewModel.getTotalItems(items);
                double totalValue = viewModel.getTotalValue(items);
                int lowStockCount = viewModel.getLowStockCount(items);
                int categoryCount = viewModel.getCategoryCount(items);

                // Update the UI with the KPIs
                TextView totalItemsKPI = findViewById(R.id.totalItemsKPI);
                totalItemsKPI.setText(String.valueOf(totalItems));

                TextView totalValueKPI = findViewById(R.id.totalValueKPI);
                totalValueKPI.setText(String.format("$%.2f", totalValue));

                TextView lowStockKPI = findViewById(R.id.lowStockKPI);
                lowStockKPI.setText(String.valueOf(lowStockCount));

                TextView categoriesKPI = findViewById(R.id.categoriesKPI);
                categoriesKPI.setText(String.valueOf(categoryCount));
            }
        });
    }

    private void navigateToSettings(View view) {
        Intent intent = new Intent(DashboardActivity.this, SettingsActivity.class);
        startActivity(intent);
    }

    private void navigateToAddItem(View view) {
        Intent intent = new Intent(DashboardActivity.this, AddItemActivity.class);
        startActivity(intent);
    }

    private void navigateToInventory(View view) {
        Intent intent = new Intent(DashboardActivity.this, InventoryActivity.class);
        startActivity(intent);
    }
}
