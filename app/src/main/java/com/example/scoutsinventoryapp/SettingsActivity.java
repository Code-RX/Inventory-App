package com.example.scoutsinventoryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.scoutsinventoryapp.utils.UserSession;

public class SettingsActivity extends AppCompatActivity {

    private UserSession userSession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sms_permission);

        userSession = new UserSession(this);

        // set up cancel on-click listener
        findViewById(R.id.previousSettingsIcon).setOnClickListener(view -> finish());

        // set up approve and deny on-click listeners
        findViewById(R.id.buttonReceiveStock).setOnClickListener(this::approveSMS);
        findViewById(R.id.buttonRemoveStock).setOnClickListener(this::denySMS);

        setupSMSStatus();
        setupLogout();
    }

    private void setupSMSStatus() {
        TextView status = findViewById(R.id.app_user_SMS_status);
        if (userSession.isNotificationsEnabled()) {
            status.setText("Approved");
            status.setTextColor(getResources().getColor(R.color.status_in_stock));
        } else {
            status.setText("Denied");
            status.setTextColor(getResources().getColor(R.color.status_out_of_stock));
        }
    }

    private void setupLogout() {
        Button button = findViewById(R.id.buttonSMSLogout);
        button.setOnClickListener(v -> {
            userSession.logout();

            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    private void approveSMS(View view) {
        // Update the label and color.
        TextView status = findViewById(R.id.app_user_SMS_status);
        status.setText("Approved");
        status.setTextColor(getResources().getColor(R.color.status_in_stock));

        // Update the notification setting.
        userSession.setNotificationsEnabled(true);

        Toast.makeText(this, "SMS Approved", Toast.LENGTH_SHORT).show();
    }

    private void denySMS(View view) {
        // Update the label and color.
        TextView status = findViewById(R.id.app_user_SMS_status);
        status.setText("Denied");
        status.setTextColor(getResources().getColor(R.color.status_out_of_stock));
        status.setTextColor(getResources().getColor(R.color.status_out_of_stock));

        // Update the notification setting.
        userSession.setNotificationsEnabled(false);


        Toast.makeText(this, "SMS Denied", Toast.LENGTH_SHORT).show();
    }
}
