package com.eventra.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.eventra.app.MainActivity;
import com.eventra.app.R;
import com.eventra.app.database.EventraDatabaseHelper;
import com.eventra.app.models.User;
import com.eventra.app.utils.SessionManager;
import com.eventra.app.utils.ValidationHelper;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.UUID;

/**
 * Registration screen for creating and saving a new Eventra user.
 */
public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilName;
    private TextInputLayout tilEmail;
    private TextInputLayout tilPhone;
    private TextInputLayout tilPassword;
    private TextInputEditText etName;
    private TextInputEditText etEmail;
    private TextInputEditText etPhone;
    private TextInputEditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        tilName = findViewById(R.id.tilName);
        tilEmail = findViewById(R.id.tilRegEmail);
        tilPhone = findViewById(R.id.tilPhone);
        tilPassword = findViewById(R.id.tilRegPassword);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etRegEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etRegPassword);

        MaterialButton btnRegister = findViewById(R.id.btnRegister);
        TextView tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnRegister.setOnClickListener(v -> attemptRegister());
        tvBackToLogin.setOnClickListener(v -> finish());
    }

    private void attemptRegister() {
        String name = getText(etName);
        String email = getText(etEmail);
        String phone = getText(etPhone);
        String password = etPassword.getText() != null ? etPassword.getText().toString() : "";

        boolean isValid = true;

        if (!ValidationHelper.isNotEmpty(name)) {
            tilName.setError("Name is required");
            isValid = false;
        } else {
            tilName.setError(null);
        }

        if (!ValidationHelper.isNotEmpty(email)) {
            tilEmail.setError("Email is required");
            isValid = false;
        } else if (!ValidationHelper.isValidEmail(email)) {
            tilEmail.setError("Enter a valid email address");
            isValid = false;
        } else {
            tilEmail.setError(null);
        }

        if (!ValidationHelper.isNotEmpty(phone)) {
            tilPhone.setError("Phone number is required");
            isValid = false;
        } else if (!ValidationHelper.isValidPhone(phone)) {
            tilPhone.setError("Enter a valid phone number");
            isValid = false;
        } else {
            tilPhone.setError(null);
        }

        if (!ValidationHelper.isNotEmpty(password)) {
            tilPassword.setError("Password is required");
            isValid = false;
        } else if (!ValidationHelper.isValidPassword(password)) {
            tilPassword.setError("Password must be at least 6 characters");
            isValid = false;
        } else {
            tilPassword.setError(null);
        }

        if (!isValid) {
            return;
        }

        String userId = "u_" + UUID.randomUUID().toString().substring(0, 8);
        User user = new User(userId, name, email, phone, "organizer", "", System.currentTimeMillis());

        EventraDatabaseHelper db = new EventraDatabaseHelper(this);
        db.insertUser(user);

        SessionManager sessionManager = new SessionManager(this);
        sessionManager.createSession(user.getUserId(), user.getName(), user.getEmail(), user.getRole());

        Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    private String getText(TextInputEditText editText) {
        return editText.getText() != null ? editText.getText().toString().trim() : "";
    }
}
