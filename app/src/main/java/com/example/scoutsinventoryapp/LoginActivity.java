package com.example.scoutsinventoryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    private boolean isRegistrationMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.registrationToggle).setOnClickListener(this::toggleRegistrationMode);
        findViewById(R.id.buttonSubmit).setOnClickListener(this::handleSubmit);
    }

    /**
     * Toggles the registration mode between login and registration.
     *
     * @param view The view that triggered the toggle.
     */
    public void toggleRegistrationMode(View view) {
        isRegistrationMode = !isRegistrationMode;
        updateRegistrationFieldsVisibility();
    }

    /**
     * Updates the visibility of the registration fields based on the current mode.
     */
    private void updateRegistrationFieldsVisibility() {
        // Toggle registration visibility
        View layoutRegistrationFields = findViewById(R.id.layoutRegistrationFields);
        layoutRegistrationFields.setVisibility(isRegistrationMode ? View.VISIBLE : View.GONE);

        // Update button text
        Button btnSubmit = findViewById(R.id.buttonSubmit);
        btnSubmit.setText(isRegistrationMode ? R.string.register : R.string.login);

        // Update user prompt
        TextView registrationToggle = findViewById(R.id.registrationToggle);
        registrationToggle.setText(isRegistrationMode ? R.string.login_prompt : R.string.new_user_prompt);
    }

    private void handleSubmit(View view) {
        // Get inputs
        String username = ((TextView) findViewById(R.id.loginUsername)).getText().toString();
        String password = ((TextView) findViewById(R.id.loginPassword)).getText().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Loggin into demo mode.", Toast.LENGTH_SHORT).show();
            navigateToDashboardDemo();
        }
    }

    private void navigateToDashboardDemo() {
        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
        intent.putExtra("USER_ID", "-1");
        intent.putExtra("USERNAME", "demo");
        intent.putExtra("USER_ROLE", "demo");
        startActivity(intent);
        finish();
    }
}