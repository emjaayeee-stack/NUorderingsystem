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

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        View root = findViewById(R.id.homeRoot);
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
            userData = new UserSessionManager(this).getSavedUser();
        }

        if (userData == null) {
            Toast.makeText(this, "Something went wrong. Please try again.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView tvHomeWelcome = findViewById(R.id.tvHomeWelcome);
        TextView tvHomeDetails = findViewById(R.id.tvHomeDetails);
        MaterialButton btnBackToLogin = findViewById(R.id.btnBackToLogin);

        tvHomeWelcome.setText("Welcome, " + userData.getFullName() + "!");

        String details = "Username: " + userData.getUsername()
                + "\nFull Name: " + userData.getFullName()
                + "\nAddress: " + userData.getAddress()
                + "\nEmail: " + userData.getEmail()
                + "\nContact No.: " + userData.getContactNumber();
        tvHomeDetails.setText(details);

        btnBackToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}