package com.eventra.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.eventra.app.data.DataRepository;
import com.eventra.app.database.SampleDataProvider;
import com.eventra.app.models.Event;
import com.eventra.app.models.EventTask;
import com.eventra.app.ui.LoginActivity;
import com.eventra.app.utils.ProgressCalculator;
import com.eventra.app.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * Main host activity with working 4-tab Bottom Navigation:
 * Home, Events, My Plans, and Profile.
 */
public class MainActivity extends AppCompatActivity {

    private DataRepository repository;
    private SessionManager sessionManager;
    private LinearLayout tabContentContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new DataRepository(this);
        sessionManager = new SessionManager(this);
        tabContentContainer = findViewById(R.id.tabContentContainer);

        if (repository.getAllEvents().isEmpty()) {
            SampleDataProvider.seedDatabase(this);
        }

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                showHomeTab();
                return true;
            } else if (id == R.id.nav_events) {
                showEventsTab();
                return true;
            } else if (id == R.id.nav_plans) {
                showMyPlansTab();
                return true;
            } else if (id == R.id.nav_profile) {
                showProfileTab();
                return true;
            }
            return false;
        });

        bottomNav.setSelectedItemId(R.id.nav_home);
    }

    private void showHomeTab() {
        tabContentContainer.removeAllViews();
        String name = sessionManager.getUserName();
        addSectionTitle(name.isEmpty() ? "Welcome to Eventra" : "Welcome back, " + name + "!", 24);
        addSubtitle("Plan Together , Celebrate Together .");

        List<Event> events = repository.getAllEvents();
        int completedTasks = 0;
        for (Event event : events) {
            for (EventTask task : repository.getTasksForEvent(event.getEventId())) {
                if (task.isCompleted()) completedTasks++;
            }
        }

        addInfoLine("Total Events: " + events.size() + "   •   Tasks Completed: " + completedTasks);
        addSectionTitle("Upcoming Events", 18);
        renderEventCards(events);
    }

    private void showEventsTab() {
        tabContentContainer.removeAllViews();
        addSectionTitle("All Events", 24);
        addSubtitle("Browse community events");
        renderEventCards(repository.getAllEvents());
    }

    private void showMyPlansTab() {
        tabContentContainer.removeAllViews();
        addSectionTitle("My Plans", 24);
        addSubtitle("Track tasks and progress");

        for (Event event : repository.getAllEvents()) {
            List<EventTask> tasks = repository.getTasksForEvent(event.getEventId());
            int progress = ProgressCalculator.calculateTaskProgress(tasks);
            addInfoLine(event.getTitle() + " — " + progress + "% (" + tasks.size() + " tasks)");
        }
    }

    private void showProfileTab() {
        tabContentContainer.removeAllViews();
        addSectionTitle("Profile", 24);
        String name = sessionManager.getUserName().isEmpty() ? "Eventra User" : sessionManager.getUserName();
        String email = sessionManager.getUserEmail().isEmpty() ? "demo@eventra.app" : sessionManager.getUserEmail();
        String role = sessionManager.getUserRole().isEmpty() ? "organizer" : sessionManager.getUserRole();

        addInfoLine("Name: " + name);
        addInfoLine("Email: " + email);
        addInfoLine("Role: " + role);

        MaterialButton btnLogout = new MaterialButton(this);
        btnLogout.setText("Logout");
        btnLogout.setBackgroundColor(ContextCompat.getColor(this, R.color.primary));
        btnLogout.setTextColor(ContextCompat.getColor(this, R.color.white));
        btnLogout.setOnClickListener(v -> {
            repository.signOut();
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.topMargin = 32;
        tabContentContainer.addView(btnLogout, params);
    }

    private void renderEventCards(List<Event> events) {
        LayoutInflater inflater = LayoutInflater.from(this);
        for (Event event : events) {
            View card = inflater.inflate(R.layout.item_event_card, tabContentContainer, false);
            ((TextView) card.findViewById(R.id.tvEventCategory)).setText(event.getCategory());
            ((TextView) card.findViewById(R.id.tvEventTitle)).setText(event.getTitle());
            ((TextView) card.findViewById(R.id.tvEventDate)).setText(event.getDate() + " • " + event.getTime());
            ((TextView) card.findViewById(R.id.tvEventLocation)).setText(event.getLocation());
            card.findViewById(R.id.btnEventAction).setOnClickListener(v ->
                    Toast.makeText(this, event.getTitle() + " (" + event.getStatus() + ")", Toast.LENGTH_SHORT).show()
            );
            tabContentContainer.addView(card);
        }
    }

    private void addSectionTitle(String text, float sizeSp) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(sizeSp);
        tv.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
        tv.setPadding(0, 16, 0, 8);
        tv.setTypeface(null, android.graphics.Typeface.BOLD);
        tabContentContainer.addView(tv);
    }

    private void addSubtitle(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(14);
        tv.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
        tv.setPadding(0, 0, 0, 16);
        tabContentContainer.addView(tv);
    }

    private void addInfoLine(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(15);
        tv.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
        tv.setPadding(0, 8, 0, 8);
        tabContentContainer.addView(tv);
    }
}
