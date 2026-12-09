package com.degalicia.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirmation);

        View root = findViewById(R.id.confirmationRoot);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        UserRegistrationData userData = (UserRegistrationData) getIntent()
                .getSerializableExtra(RegisterActivity.EXTRA_USER_DATA);

        if (userData == null) {
            Toast.makeText(this, "Something went wrong. Please try again.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView tvConfirmFullName = findViewById(R.id.tvConfirmFullName);
        TextView tvShareSummaryDetails = findViewById(R.id.tvShareSummaryDetails);
        MaterialButton btnGoHome = findViewById(R.id.btnGoHome);

        tvConfirmFullName.setText(userData.getFullName());
        String summary = "Address: " + userData.getAddress()
                + "\nEmail: " + userData.getEmail()
                + "\nContact No.: " + userData.getContactNumber();
        tvShareSummaryDetails.setText(summary);

        btnGoHome.setOnClickListener(v -> {
            Intent intent = new Intent(ConfirmationActivity.this, HomeActivity.class);
            intent.putExtra(RegisterActivity.EXTRA_USER_DATA, userData);
            startActivity(intent);
        });
    }
}