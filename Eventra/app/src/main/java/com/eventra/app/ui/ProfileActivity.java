package com.eventra.app.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.eventra.app.models.Event;
import com.eventra.app.utils.SessionManager;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * Profile screen displaying user details, created events,
 * joined events, and a logout option.
 */
public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        DataRepository repository = new DataRepository(this);
        SessionManager session = new SessionManager(this);

        String userId = session.getUserId();
        String name = session.getUserName().isEmpty() ? "Eventra User" : session.getUserName();
        String email = session.getUserEmail().isEmpty() ? "user@eventra.app" : session.getUserEmail();
        String role = session.getUserRole().isEmpty() ? "organizer" : session.getUserRole();

        ((TextView) findViewById(R.id.tvProfileName)).setText(name);
        ((TextView) findViewById(R.id.tvProfileEmail)).setText(email);
        ((TextView) findViewById(R.id.tvProfileRole)).setText("Role: " + role);

        LinearLayout createdContainer = findViewById(R.id.containerCreatedEvents);
        LinearLayout joinedContainer = findViewById(R.id.containerJoinedEvents);

        SharedPreferences participationPrefs = getSharedPreferences("eventra_participation", MODE_PRIVATE);
        List<Event> allEvents = repository.getAllEvents();

        int createdCount = 0;
        int joinedCount = 0;

        for (Event event : allEvents) {
            if (userId.isEmpty() || userId.equals(event.getOrganizerId()) || name.equalsIgnoreCase(event.getOrganizerId())) {
                addEventRow(createdContainer, "• " + event.getTitle() + " (" + event.getDate() + ")");
                createdCount++;
            }
            if (participationPrefs.getBoolean("joined_" + event.getEventId(), false)) {
                addEventRow(joinedContainer, "• " + event.getTitle() + " (" + event.getDate() + ")");
                joinedCount++;
            }
        }

        if (createdCount == 0) {
            addEventRow(createdContainer, "No events created yet.");
        }
        if (joinedCount == 0) {
            addEventRow(joinedContainer, "No events joined yet.");
        }

        MaterialButton btnLogout = findViewById(R.id.btnProfileLogout);
        btnLogout.setOnClickListener(v -> {
            repository.signOut();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    private void addEventRow(LinearLayout container, String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(14);
        tv.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
        tv.setPadding(0, 6, 0, 6);
        container.addView(tv);
    }
}
