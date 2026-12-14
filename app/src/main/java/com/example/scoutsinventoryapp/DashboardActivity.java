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

public class DashboardActivity extends AppCompatActivity {
    private int userId;
    private String userRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);


        // Get Username and role from intent
        if (getIntent() != null) {
            userRole = getIntent().getStringExtra("USER_ROLE");
            if (userRole == null) userRole = "ASSOCIATE";
            // Default value
            userId = getIntent().getIntExtra("USER_ID", -1);
        }

        // Initialize UI elements
        TextView roleBadge = findViewById(R.id.roleBadge);
        roleBadge.setText(String.format("Role: %s", userRole));

        TextView welcomeText = findViewById(R.id.welcomeMessage);
        String username = getIntent().getStringExtra("USERNAME");
        welcomeText.setText(getString(R.string.welcome_message, username));

        // set up the app settings on-click listener
        findViewById(R.id.settingsIcon).setOnClickListener(this::navigateToSettings);

        // Setup demo role selector on-click listener
        findViewById(R.id.roleBadge).setOnClickListener(this::toggleRole);

        // Setup on-click listeners for FAB and navigation buttons
        findViewById(R.id.fabAddItem).setOnClickListener(this::navigateToAddItem);
        findViewById(R.id.buttonViewInventory).setOnClickListener(this::navigateToInventory);

    }

    private void navigateToSettings(View view) {
        Intent intent = new Intent(DashboardActivity.this, SettingsActivity.class);
        startActivity(intent);
    }

    private void toggleRole(View view) {
        userRole = userRole.equals("ASSOCIATE") ? "MANAGER" : "ASSOCIATE";
        ((TextView) view).setText(String.format("Role: %s", userRole));
        // hide or show the FAB based on the role
        findViewById(R.id.fabAddItem).setVisibility(!userRole.equals("ASSOCIATE") ? View.VISIBLE : View.GONE);
    }

    private void navigateToAddItem(View view) {
        Intent intent = new Intent(DashboardActivity.this, AddItemActivity.class);
        intent.putExtra("USER_ROLE", userRole);
        startActivity(intent);
    }

    private void navigateToInventory(View view) {
        // TODO: Implement logic to navigate to inventory
    }
}
