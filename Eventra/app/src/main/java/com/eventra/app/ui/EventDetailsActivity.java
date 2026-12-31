package com.eventra.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.eventra.app.models.Event;
import com.eventra.app.models.EventTask;
import com.eventra.app.utils.SessionManager;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * Displays detailed information about an Event including venue, date,
 * organizer, planned activities, and an Edit option for the event owner.
 */
public class EventDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_EVENT_ID = "extra_event_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_details);

        String eventId = getIntent().getStringExtra(EXTRA_EVENT_ID);
        DataRepository repository = new DataRepository(this);
        Event event = eventId != null ? repository.getEventById(eventId) : null;

        if (event == null) {
            List<Event> events = repository.getAllEvents();
            if (!events.isEmpty()) {
                event = events.get(0);
            } else {
                Toast.makeText(this, "Event not found", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
        }

        ((TextView) findViewById(R.id.tvDetailCategory)).setText(event.getCategory());
        ((TextView) findViewById(R.id.tvDetailTitle)).setText(event.getTitle());
        ((TextView) findViewById(R.id.tvDetailStatus)).setText("Status: " + event.getStatus());
        ((TextView) findViewById(R.id.tvDetailDescription)).setText(event.getDescription());
        ((TextView) findViewById(R.id.tvDetailDate)).setText(event.getDate() + " • " + event.getTime());
        ((TextView) findViewById(R.id.tvDetailVenue)).setText(event.getLocation());
        ((TextView) findViewById(R.id.tvDetailOrganizer)).setText("Organizer: " + event.getOrganizerId());

        LinearLayout container = findViewById(R.id.containerPlannedActivities);
        List<EventTask> tasks = repository.getTasksForEvent(event.getEventId());
        if (tasks.isEmpty()) {
            addActivityRow(container, "No planned activities yet.");
        } else {
            for (EventTask task : tasks) {
                String prefix = task.isCompleted() ? "✓ " : "• ";
                addActivityRow(container, prefix + task.getTitle() + " (Due: " + task.getDueDate() + ")");
            }
        }

        SessionManager session = new SessionManager(this);
        boolean isOwner = !session.getUserId().isEmpty()
                && (session.getUserId().equals(event.getOrganizerId())
                || session.getUserName().equalsIgnoreCase(event.getOrganizerId()));

        MaterialButton btnEdit = findViewById(R.id.btnEditEvent);
        if (isOwner) {
            btnEdit.setVisibility(View.VISIBLE);
            btnEdit.setOnClickListener(v ->
                    startActivity(new Intent(EventDetailsActivity.this, CreateEventActivity.class))
            );
        }
    }

    private void addActivityRow(LinearLayout container, String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(14);
        tv.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
        tv.setPadding(0, 6, 0, 6);
        container.addView(tv);
    }
}
