package com.example.scoutsinventoryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sms_permission);

        // set up cancel on-click listener
        findViewById(R.id.buttonSMSCancel).setOnClickListener(view -> finish());

        // set up approve and deny on-click listeners
        findViewById(R.id.buttonReceiveStock).setOnClickListener(this::approveSMS);
        findViewById(R.id.buttonRemoveStock).setOnClickListener(this::denySMS);
    }

    private void approveSMS(View view) {
        // TODO: Implement logic to approve SMS

        // Update the label and color.
        TextView status = findViewById(R.id.app_user_SMS_status);
        status.setText("Approved");
        status.setTextColor(getResources().getColor(R.color.status_in_stock));

        Toast.makeText(this, "SMS Approved", Toast.LENGTH_SHORT).show();

    }

    private void denySMS(View view) {
        // TODO: Implement logic to deny SMS

        // Update the label and color.
        TextView status = findViewById(R.id.app_user_SMS_status);
        status.setText("Denied");
        status.setTextColor(getResources().getColor(R.color.status_out_of_stock));

        Toast.makeText(this, "SMS Denied", Toast.LENGTH_SHORT).show();
    }
}
