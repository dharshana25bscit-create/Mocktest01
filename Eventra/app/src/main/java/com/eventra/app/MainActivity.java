package com.eventra.app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.eventra.app.data.DataRepository;
import com.eventra.app.database.SampleDataProvider;
import com.eventra.app.models.Event;
import com.eventra.app.models.EventTask;
import com.eventra.app.ui.components.EventraDialogHelper;
import com.eventra.app.utils.SessionManager;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * Home dashboard displaying welcome message, event statistics,
 * upcoming events, recent activities, and Create Event button.
 */
public class MainActivity extends AppCompatActivity {

    private DataRepository repository;
    private LinearLayout containerUpcomingEvents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new DataRepository(this);
        SessionManager sessionManager = new SessionManager(this);

        TextView tvWelcome = findViewById(R.id.tvWelcomeMessage);
        String name = sessionManager.getUserName();
        tvWelcome.setText(name.isEmpty() ? "Welcome back!" : "Welcome back, " + name + "!");

        TextView tvTotalEvents = findViewById(R.id.tvStatTotalEvents);
        TextView tvUpcoming = findViewById(R.id.tvStatUpcoming);
        TextView tvTasksDone = findViewById(R.id.tvStatTasksDone);
        containerUpcomingEvents = findViewById(R.id.containerUpcomingEvents);

        List<Event> events = repository.getAllEvents();
        if (events.isEmpty()) {
            SampleDataProvider.seedDatabase(this);
            events = repository.getAllEvents();
        }

        int upcomingCount = 0;
        int completedTasksCount = 0;
        for (Event event : events) {
            if ("Upcoming".equalsIgnoreCase(event.getStatus())) {
                upcomingCount++;
            }
            List<EventTask> tasks = repository.getTasksForEvent(event.getEventId());
            for (EventTask task : tasks) {
                if (task.isCompleted()) {
                    completedTasksCount++;
                }
            }
        }

        tvTotalEvents.setText(String.valueOf(events.size()));
        tvUpcoming.setText(String.valueOf(upcomingCount));
        tvTasksDone.setText(String.valueOf(completedTasksCount));

        renderUpcomingEvents(events);

        MaterialButton btnCreateEvent = findViewById(R.id.btnCreateEvent);
        btnCreateEvent.setOnClickListener(v ->
                EventraDialogHelper.showAlert(
                        this,
                        "Create Event",
                        "Event creation form can be launched here to save a new event into Eventra.",
                        "OK",
                        null,
                        null
                )
        );
    }

    private void renderUpcomingEvents(List<Event> events) {
        containerUpcomingEvents.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Event event : events) {
            View card = inflater.inflate(R.layout.item_event_card, containerUpcomingEvents, false);
            TextView tvCategory = card.findViewById(R.id.tvEventCategory);
            TextView tvTitle = card.findViewById(R.id.tvEventTitle);
            TextView tvDate = card.findViewById(R.id.tvEventDate);
            TextView tvLocation = card.findViewById(R.id.tvEventLocation);
            MaterialButton btnAction = card.findViewById(R.id.btnEventAction);

            tvCategory.setText(event.getCategory());
            tvTitle.setText(event.getTitle());
            tvDate.setText(event.getDate() + " • " + event.getTime());
            tvLocation.setText(event.getLocation());

            btnAction.setOnClickListener(v ->
                    Toast.makeText(this, event.getTitle() + " (" + event.getStatus() + ")", Toast.LENGTH_SHORT).show()
            );
            containerUpcomingEvents.addView(card);
        }
    }
}
