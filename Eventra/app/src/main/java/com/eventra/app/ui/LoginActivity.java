package com.eventra.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.eventra.app.MainActivity;
import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.eventra.app.ui.components.EventraDialogHelper;
import com.eventra.app.utils.ValidationHelper;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Login screen with email, password, forgot password option,
 * and inline input validation.
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail;
    private TextInputLayout tilPassword;
    private TextInputEditText etEmail;
    private TextInputEditText etPassword;
    private DataRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        repository = new DataRepository(this);
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        TextView tvForgotPassword = findViewById(R.id.tvForgotPassword);
        MaterialButton btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> attemptLogin());
        tvForgotPassword.setOnClickListener(v -> showForgotPasswordDialog());
    }

    private void attemptLogin() {
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString() : "";

        boolean isValid = true;

        if (!ValidationHelper.isNotEmpty(email)) {
            tilEmail.setError("Email is required");
            isValid = false;
        } else if (!ValidationHelper.isValidEmail(email)) {
            tilEmail.setError("Enter a valid email address");
            isValid = false;
        } else {
            tilEmail.setError(null);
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

        String displayName = email.contains("@") ? email.substring(0, email.indexOf('@')) : "Eventra User";
        repository.signInDemoOrFirebase(email, displayName, "organizer");

        Toast.makeText(this, "Welcome to Eventra!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(LoginActivity.this, MainActivity.class));
        finish();
    }

    private void showForgotPasswordDialog() {
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String message = ValidationHelper.isValidEmail(email)
                ? "A password reset link will be sent to " + email + " when Firebase Auth is enabled."
                : "Please enter your registered email address first to reset your password.";

        EventraDialogHelper.showAlert(
                this,
                "Forgot Password",
                message,
                "OK",
                null,
                null
        );
    }
}
