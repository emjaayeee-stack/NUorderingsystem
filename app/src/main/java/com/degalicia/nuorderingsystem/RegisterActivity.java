package com.degalicia.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.regex.Pattern;

public class RegisterActivity extends AppCompatActivity {

    public static final String EXTRA_USER_DATA = "extra_user_data";

    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[A-Za-z0-9._-]{4,20}$");
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z]+(?:[\\s'-][A-Za-z]+)*$");
    private static final Pattern ADDRESS_PATTERN = Pattern.compile("^[A-Za-z0-9\\s.,#-]+$");
    private static final Pattern PH_MOBILE_PATTERN = Pattern.compile("^(09\\d{9}|\\+639\\d{9})$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s]).{8,}$");

    private EditText etRegUsername, etFullName, etAddress, etEmail, etContact, etRegPassword, etConfirmPassword;
    private RelativeLayout rlPasswordContainer, rlConfirmPasswordContainer;
    private TextView tvUsernameFeedback, tvFullNameFeedback, tvAddressFeedback, tvEmailFeedback, tvContactFeedback;
    private TextView tvPasswordFeedback, tvConfirmPasswordFeedback, tvGeneralError;
    private TextView btnTogglePassword, btnToggleConfirmPassword;
    private MaterialButton btnSubmitRegister;

    private boolean isPasswordVisible = false;
    private boolean isConfirmPasswordVisible = false;
    private boolean isSubmitting = false;

    private boolean touchedUsername = false;
    private boolean touchedFullName = false;
    private boolean touchedAddress = false;
    private boolean touchedEmail = false;
    private boolean touchedContact = false;
    private boolean touchedPassword = false;
    private boolean touchedConfirmPassword = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        View root = findViewById(R.id.registerRoot);
        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        bindViews();
        setupPasswordToggles();
        setupRealTimeValidation();

        btnSubmitRegister.setOnClickListener(v -> handleRegisterSubmit());
    }

    private void bindViews() {
        etRegUsername = findViewById(R.id.etRegUsername);
        etFullName = findViewById(R.id.etFullName);
        etAddress = findViewById(R.id.etAddress);
        etEmail = findViewById(R.id.etEmail);
        etContact = findViewById(R.id.etContact);
        etRegPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        rlPasswordContainer = findViewById(R.id.rlPasswordContainer);
        rlConfirmPasswordContainer = findViewById(R.id.rlConfirmPasswordContainer);

        tvUsernameFeedback = findViewById(R.id.tvUsernameFeedback);
        tvFullNameFeedback = findViewById(R.id.tvFullNameFeedback);
        tvAddressFeedback = findViewById(R.id.tvAddressFeedback);
        tvEmailFeedback = findViewById(R.id.tvEmailFeedback);
        tvContactFeedback = findViewById(R.id.tvContactFeedback);
        tvPasswordFeedback = findViewById(R.id.tvPasswordFeedback);
        tvConfirmPasswordFeedback = findViewById(R.id.tvConfirmPasswordFeedback);
        tvGeneralError = findViewById(R.id.tvGeneralError);

        btnTogglePassword = findViewById(R.id.btnTogglePassword);
        btnToggleConfirmPassword = findViewById(R.id.btnToggleConfirmPassword);
        btnSubmitRegister = findViewById(R.id.btnSubmitRegister);
    }

    private void setupPasswordToggles() {
        btnTogglePassword.setOnClickListener(v -> {
            isPasswordVisible = !isPasswordVisible;
            toggleEditTextVisibility(etRegPassword, btnTogglePassword, isPasswordVisible);
        });

        btnToggleConfirmPassword.setOnClickListener(v -> {
            isConfirmPasswordVisible = !isConfirmPasswordVisible;
            toggleEditTextVisibility(etConfirmPassword, btnToggleConfirmPassword, isConfirmPasswordVisible);
        });
    }

    private void toggleEditTextVisibility(EditText editText, TextView toggleButton, boolean show) {
        int selection = editText.getSelectionEnd();
        if (show) {
            editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            toggleButton.setText("Hide");
        } else {
            editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            toggleButton.setText("Show");
        }
        if (selection >= 0) {
            editText.setSelection(selection);
        }
    }

    private void setupRealTimeValidation() {
        etRegUsername.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                touchedUsername = true;
                validateUsername();
            }
        });
        etRegUsername.addTextChangedListener(new SimpleTextWatcher(() -> {
            if (touchedUsername) validateUsername();
        }));

        etFullName.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                touchedFullName = true;
                validateFullName();
            }
        });
        etFullName.addTextChangedListener(new SimpleTextWatcher(() -> {
            if (touchedFullName) validateFullName();
        }));

        etAddress.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                touchedAddress = true;
                validateAddress();
            }
        });
        etAddress.addTextChangedListener(new SimpleTextWatcher(() -> {
            if (touchedAddress) validateAddress();
        }));

        etEmail.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                touchedEmail = true;
                validateEmail();
            }
        });
        etEmail.addTextChangedListener(new SimpleTextWatcher(() -> {
            if (touchedEmail) validateEmail();
        }));

        etContact.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                touchedContact = true;
                validateContact();
            }
        });
        etContact.addTextChangedListener(new SimpleTextWatcher(() -> {
            if (touchedContact) validateContact();
        }));

        etRegPassword.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                touchedPassword = true;
                validatePassword();
                if (touchedConfirmPassword) validateConfirmPassword();
            }
        });
        etRegPassword.addTextChangedListener(new SimpleTextWatcher(() -> {
            if (touchedPassword) validatePassword();
            if (touchedConfirmPassword) validateConfirmPassword();
        }));

        etConfirmPassword.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                touchedConfirmPassword = true;
                validateConfirmPassword();
            }
        });
        etConfirmPassword.addTextChangedListener(new SimpleTextWatcher(() -> {
            if (touchedConfirmPassword) validateConfirmPassword();
        }));
    }

    private boolean validateUsername() {
        String raw = etRegUsername.getText().toString().trim();
        if (raw.isEmpty() || !USERNAME_PATTERN.matcher(raw).matches()) {
            setFieldState(etRegUsername, tvUsernameFeedback, false, "Username must be 4-20 characters (letters, numbers, ., _, -).");
            return false;
        }
        setFieldState(etRegUsername, tvUsernameFeedback, true, "Valid username");
        return true;
    }

    private boolean validateFullName() {
        String raw = etFullName.getText().toString().trim();
        if (raw.isEmpty() || !NAME_PATTERN.matcher(raw).matches()) {
            setFieldState(etFullName, tvFullNameFeedback, false, "Please enter a valid full name.");
            return false;
        }
        setFieldState(etFullName, tvFullNameFeedback, true, "Valid full name");
        return true;
    }

    private boolean validateAddress() {
        String raw = etAddress.getText().toString().trim();
        if (raw.isEmpty() || !ADDRESS_PATTERN.matcher(raw).matches()) {
            setFieldState(etAddress, tvAddressFeedback, false, "Please enter your complete address.");
            return false;
        }
        setFieldState(etAddress, tvAddressFeedback, true, "Valid address");
        return true;
    }

    private boolean validateEmail() {
        String raw = etEmail.getText().toString().trim();
        if (raw.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(raw).matches() || !raw.contains(".")) {
            setFieldState(etEmail, tvEmailFeedback, false, "Please enter a valid email address.");
            return false;
        }
        setFieldState(etEmail, tvEmailFeedback, true, "Valid email address");
        return true;
    }

    private boolean validateContact() {
        String raw = etContact.getText().toString().trim();
        if (raw.isEmpty() || !PH_MOBILE_PATTERN.matcher(raw).matches()) {
            setFieldState(etContact, tvContactFeedback, false, "Please enter a valid 11-digit Philippine mobile number.");
            return false;
        }
        setFieldState(etContact, tvContactFeedback, true, "Valid mobile number");
        return true;
    }

    private boolean validatePassword() {
        String raw = etRegPassword.getText().toString();
        if (raw.isEmpty() || !PASSWORD_PATTERN.matcher(raw).matches()) {
            setFieldState(rlPasswordContainer, tvPasswordFeedback, false,
                    "Password must contain at least 8 characters, including uppercase, lowercase, a number, and a special character.");
            return false;
        }
        setFieldState(rlPasswordContainer, tvPasswordFeedback, true, "Strong password");
        return true;
    }

    private boolean validateConfirmPassword() {
        String pass = etRegPassword.getText().toString();
        String confirm = etConfirmPassword.getText().toString();
        if (confirm.isEmpty() || !confirm.equals(pass)) {
            setFieldState(rlConfirmPasswordContainer, tvConfirmPasswordFeedback, false, "Passwords do not match.");
            return false;
        }
        setFieldState(rlConfirmPasswordContainer, tvConfirmPasswordFeedback, true, "Passwords match");
        return true;
    }

    private void setFieldState(View fieldContainer, TextView feedbackView, boolean isValid, String message) {
        feedbackView.setVisibility(View.VISIBLE);
        feedbackView.setText(message);
        if (isValid) {
            fieldContainer.setBackgroundResource(R.drawable.bg_field_success);
            feedbackView.setTextColor(ContextCompat.getColor(this, R.color.success_green));
        } else {
            fieldContainer.setBackgroundResource(R.drawable.bg_field_error);
            feedbackView.setTextColor(ContextCompat.getColor(this, R.color.error_red));
        }
    }

    private void handleRegisterSubmit() {
        if (isSubmitting) return;

        touchedUsername = true;
        touchedFullName = true;
        touchedAddress = true;
        touchedEmail = true;
        touchedContact = true;
        touchedPassword = true;
        touchedConfirmPassword = true;

        boolean validUser = validateUsername();
        boolean validName = validateFullName();
        boolean validAddress = validateAddress();
        boolean validEmail = validateEmail();
        boolean validContact = validateContact();
        boolean validPass = validatePassword();
        boolean validConfirm = validateConfirmPassword();

        if (!validUser || !validName || !validAddress || !validEmail || !validContact || !validPass || !validConfirm) {
            tvGeneralError.setVisibility(View.VISIBLE);
            return;
        }

        tvGeneralError.setVisibility(View.GONE);
        isSubmitting = true;
        btnSubmitRegister.setEnabled(false);

        try {
            String trimmedUsername = etRegUsername.getText().toString().trim();
            String formattedName = toProperTitleCase(etFullName.getText().toString().trim());
            String trimmedAddress = etAddress.getText().toString().trim().replaceAll("\\s+", " ");
            String trimmedEmail = etEmail.getText().toString().trim();
            String trimmedContact = etContact.getText().toString().trim();
            String rawPassword = etRegPassword.getText().toString();

            UserRegistrationData userData = new UserRegistrationData(
                    trimmedUsername,
                    formattedName,
                    trimmedAddress,
                    trimmedEmail,
                    trimmedContact,
                    rawPassword
            );

            Intent intent = new Intent(RegisterActivity.this, ProfileActivity.class);
            intent.putExtra(EXTRA_USER_DATA, userData);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Something went wrong. Please try again.", Toast.LENGTH_LONG).show();
        } finally {
            isSubmitting = false;
            btnSubmitRegister.setEnabled(true);
        }
    }

    private String toProperTitleCase(String input) {
        String normalized = input.trim().replaceAll("\\s+", " ");
        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = true;

        for (char c : normalized.toCharArray()) {
            if (Character.isSpaceChar(c) || c == '-' || c == '\'') {
                result.append(c);
                capitalizeNext = true;
            } else if (capitalizeNext) {
                result.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        return result.toString();
    }

    private static class SimpleTextWatcher implements TextWatcher {
        private final Runnable onChange;

        SimpleTextWatcher(Runnable onChange) {
            this.onChange = onChange;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            onChange.run();
        }

        @Override
        public void afterTextChanged(Editable s) {}
    }
}