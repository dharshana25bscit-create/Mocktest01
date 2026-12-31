package com.eventra.app.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.eventra.app.MainActivity;
import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.google.android.material.button.MaterialButton;

/**
 * Minimal Login entry screen for Eventra session routing.
 */
public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        DataRepository repository = new DataRepository(this);
        MaterialButton btnContinue = findViewById(R.id.btnLoginContinue);
        btnContinue.setOnClickListener(v -> {
            repository.signInDemoOrFirebase("dharshana@eventra.app", "Dharshana R", "organizer");
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        });
    }
}
