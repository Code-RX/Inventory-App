package com.example.scoutsinventoryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.scoutsinventoryapp.model.User;
import com.example.scoutsinventoryapp.repo.UserRepo;
import com.example.scoutsinventoryapp.utils.UserSession;

public class LoginActivity extends AppCompatActivity {

    private UserRepo userRepo;
    private UserSession userSession;
    private boolean isRegistrationMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // Set up the user repository and session
        userRepo = new UserRepo(this);
        userSession = new UserSession(this);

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

    /**
     * Handles the submission of the login or registration form. If the form is in registration mode,
     * it registers a new user; otherwise, it authenticates the user.
     * Implements the UserRepo.AuthCallback interface to handle the authentication result.
     * Implements the UserRepo.RegisterCallback interface to handle the registration result.
     *
     * @param view The view that triggered the submission.
     */
    private void handleSubmit(View view) {
        // Get inputs
        String username = ((TextView) findViewById(R.id.loginUsername)).getText().toString();
        String password = ((TextView) findViewById(R.id.loginPassword)).getText().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Loggin into demo mode.", Toast.LENGTH_SHORT).show();
        }

        if (isRegistrationMode) {
            // Get registration inputs
            String firstName = ((TextView) findViewById(R.id.regFirstName)).getText().toString();
            String lastName = ((TextView) findViewById(R.id.regLastName)).getText().toString();
            String email = ((TextView) findViewById(R.id.regEmail)).getText().toString();
            String role = GetRadioSelection();

            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || role.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields.", Toast.LENGTH_SHORT).show();
            }

            // Create a new user and add to the database
            User newUser = new User(username, password, firstName, lastName, email, role);
            userRepo.register(newUser, password, new UserRepo.RegisterCallback() {
                @Override
                public void onSuccess(User registeredUser) {
                    runOnUiThread(() -> { // Ensure the UI thread is used.
                        Toast.makeText(LoginActivity.this, "Registration successful!", Toast.LENGTH_SHORT).show();
                        userSession.createSession(registeredUser);
                        navigateToDashboard();
                    });
                }

                @Override
                public void onError(String message) {
                    runOnUiThread(() -> {
                        Toast.makeText(LoginActivity.this, message, Toast.LENGTH_SHORT).show();
                    });
                }
            });
        } else {
            // Authenticate the user
            userRepo.authenticate(username, password, new UserRepo.AuthCallback() {
                @Override
                public void onSuccess(User user) {
                    runOnUiThread(() -> { // Ensure the UI thread is used.
                        Toast.makeText(LoginActivity.this, "Welcome, " + user.getFirstName() + "!", Toast.LENGTH_SHORT).show();
                        userSession.createSession(user);
                        navigateToDashboard();
                    });
                }
                @Override
                public void onError(String message) {
                    runOnUiThread(() -> {
                        Toast.makeText(LoginActivity.this, message, Toast.LENGTH_SHORT).show();
                    });
                }
            });
        }
    }

    private String GetRadioSelection() {
        RadioGroup radioGroup = findViewById(R.id.rgRole);
        int selectedId = radioGroup.getCheckedRadioButtonId();

        if (selectedId != -1) {
            RadioButton selectedButton = radioGroup.findViewById(selectedId);
            return selectedButton.getText().toString();
        }
        return "Associate";
    }

    private void navigateToDashboard() {
        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
        startActivity(intent);
        finish();
    }
}