package com.eventra.app.ui;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.eventra.app.models.Event;
import com.eventra.app.models.EventTask;
import com.eventra.app.utils.ProgressCalculator;
import com.eventra.app.utils.SessionManager;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

/**
 * Displays events created by the current user along with their tasks,
 * deadlines, and completion status.
 */
public class MyPlansActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_plans);

        DataRepository repository = new DataRepository(this);
        SessionManager session = new SessionManager(this);
        String currentUserId = session.getUserId();
        String currentUserName = session.getUserName();

        LinearLayout container = findViewById(R.id.containerMyPlans);
        List<Event> allEvents = repository.getAllEvents();
        List<Event> myEvents = new ArrayList<>();

        for (Event event : allEvents) {
            boolean isMine = currentUserId.isEmpty()
                    || currentUserId.equals(event.getOrganizerId())
                    || currentUserName.equalsIgnoreCase(event.getOrganizerId());
            if (isMine) {
                myEvents.add(event);
            }
        }

        if (myEvents.isEmpty()) {
            TextView tvEmpty = new TextView(this);
            tvEmpty.setText("You have not created any events yet.");
            tvEmpty.setTextSize(15);
            tvEmpty.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
            container.addView(tvEmpty);
            return;
        }

        for (Event event : myEvents) {
            List<EventTask> tasks = repository.getTasksForEvent(event.getEventId());
            int progress = ProgressCalculator.calculateTaskProgress(tasks);

            MaterialCardView card = new MaterialCardView(this);
            card.setRadius(20f);
            card.setCardElevation(3f);
            card.setCardBackgroundColor(ContextCompat.getColor(this, R.color.surface));

            LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            cardParams.bottomMargin = 20;

            LinearLayout inner = new LinearLayout(this);
            inner.setOrientation(LinearLayout.VERTICAL);
            inner.setPadding(36, 32, 36, 32);

            TextView tvTitle = new TextView(this);
            tvTitle.setText(event.getTitle());
            tvTitle.setTextSize(18);
            tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
            tvTitle.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            inner.addView(tvTitle);

            TextView tvMeta = new TextView(this);
            tvMeta.setText(event.getDate() + " • " + event.getStatus() + " • " + progress + "% complete");
            tvMeta.setTextSize(13);
            tvMeta.setTextColor(ContextCompat.getColor(this, R.color.primary));
            tvMeta.setPadding(0, 6, 0, 12);
            inner.addView(tvMeta);

            ProgressBar bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
            bar.setMax(100);
            bar.setProgress(progress);
            inner.addView(bar);

            if (tasks.isEmpty()) {
                TextView tvNoTask = new TextView(this);
                tvNoTask.setText("No tasks added yet.");
                tvNoTask.setTextSize(13);
                tvNoTask.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
                tvNoTask.setPadding(0, 12, 0, 0);
                inner.addView(tvNoTask);
            } else {
                for (EventTask task : tasks) {
                    TextView tvTask = new TextView(this);
                    String statusLabel = task.isCompleted() ? "✓ Completed" : "○ Pending";
                    tvTask.setText(statusLabel + " — " + task.getTitle() + " (Due: " + task.getDueDate() + ")");
                    tvTask.setTextSize(13);
                    tvTask.setTextColor(ContextCompat.getColor(this,
                            task.isCompleted() ? R.color.accent_dark : R.color.text_primary));
                    tvTask.setPadding(0, 10, 0, 0);
                    inner.addView(tvTask);
                }
            }

            card.addView(inner);
            container.addView(card, cardParams);
        }
    }
}
