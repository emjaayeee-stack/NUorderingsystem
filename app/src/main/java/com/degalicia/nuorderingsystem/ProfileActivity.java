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

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        View root = findViewById(R.id.profileRoot);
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

        TextView tvFullName = findViewById(R.id.tvProfileFullName);
        TextView tvAddress = findViewById(R.id.tvProfileAddress);
        TextView tvEmail = findViewById(R.id.tvProfileEmail);
        TextView tvContact = findViewById(R.id.tvProfileContact);
        MaterialButton btnConfirm = findViewById(R.id.btnConfirmProfile);

        tvFullName.setText(userData.getFullName());
        tvAddress.setText(userData.getAddress());
        tvEmail.setText(userData.getEmail());
        tvContact.setText(userData.getContactNumber());

        btnConfirm.setOnClickListener(v -> {
            new UserSessionManager(this).saveUser(userData);
            Intent intent = new Intent(ProfileActivity.this, ConfirmationActivity.class);
            intent.putExtra(RegisterActivity.EXTRA_USER_DATA, userData);
            startActivity(intent);
        });
    }
}