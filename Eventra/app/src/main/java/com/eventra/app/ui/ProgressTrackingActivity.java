package com.eventra.app.ui;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.eventra.app.models.EventTask;
import com.eventra.app.utils.ProgressCalculator;

import java.util.List;

/**
 * Displays completed and pending tasks with interactive checkboxes
 * that recalculate overall event progress in real time.
 */
public class ProgressTrackingActivity extends AppCompatActivity {

    public static final String EXTRA_EVENT_ID = "extra_event_id";

    private String eventId;
    private DataRepository repository;
    private TextView tvProgressPercent;
    private TextView tvProgressSubtitle;
    private ProgressBar progressBarEvent;
    private LinearLayout containerPending;
    private LinearLayout containerCompleted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress_tracking);

        eventId = getIntent().getStringExtra(EXTRA_EVENT_ID);
        if (eventId == null || eventId.isEmpty()) {
            eventId = "evt_sports";
        }

        repository = new DataRepository(this);
        tvProgressPercent = findViewById(R.id.tvProgressPercent);
        tvProgressSubtitle = findViewById(R.id.tvProgressSubtitle);
        progressBarEvent = findViewById(R.id.progressBarEvent);
        containerPending = findViewById(R.id.containerPendingTasks);
        containerCompleted = findViewById(R.id.containerCompletedTasks);

        refreshProgress();
    }

    private void refreshProgress() {
        List<EventTask> tasks = repository.getTasksForEvent(eventId);
        containerPending.removeAllViews();
        containerCompleted.removeAllViews();

        int completedCount = 0;
        int pendingCount = 0;

        for (EventTask task : tasks) {
            CheckBox checkBox = new CheckBox(this);
            checkBox.setText(task.getTitle() + " (Due: " + task.getDueDate() + ")");
            checkBox.setChecked(task.isCompleted());
            checkBox.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            checkBox.setTextSize(14f);
            checkBox.setPadding(8, 12, 8, 12);

            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                task.setCompleted(isChecked);
                task.setStatus(isChecked ? "Done" : "Pending");
                repository.updateTask(task);
                refreshProgress();
            });

            if (task.isCompleted()) {
                completedCount++;
                containerCompleted.addView(checkBox);
            } else {
                pendingCount++;
                containerPending.addView(checkBox);
            }
        }

        int progress = ProgressCalculator.calculateTaskProgress(tasks);
        tvProgressPercent.setText(progress + "%");
        tvProgressSubtitle.setText(completedCount + " completed • " + pendingCount + " pending");
        progressBarEvent.setProgress(progress);
    }
}
