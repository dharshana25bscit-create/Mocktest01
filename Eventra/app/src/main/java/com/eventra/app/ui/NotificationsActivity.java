package com.eventra.app.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.eventra.app.R;
import com.eventra.app.database.EventraDatabaseHelper;
import com.eventra.app.database.SampleDataProvider;
import com.eventra.app.models.Notification;
import com.eventra.app.utils.DateTimeFormatterHelper;
import com.eventra.app.utils.NotificationHelper;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.List;
import java.util.UUID;

/**
 * Displays notifications for new events, upcoming deadlines,
 * task assignments, and event updates with clear success/error feedback.
 */
public class NotificationsActivity extends AppCompatActivity {

    private LinearLayout containerNotifications;
    private TextView tvStatus;
    private List<Notification> notifications;
    private EventraDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        dbHelper = new EventraDatabaseHelper(this);
        containerNotifications = findViewById(R.id.containerNotifications);
        tvStatus = findViewById(R.id.tvNotificationStatus);

        notifications = SampleDataProvider.getSampleNotifications(System.currentTimeMillis());
        notifications.add(new Notification(
                "n_event_new",
                "u1",
                "New Community Event",
                "Helping Hands Charity Event is open for volunteers.",
                "new_event",
                "evt_charity",
                false,
                System.currentTimeMillis() - 1800000
        ));

        renderNotifications();

        MaterialButton btnSendAlert = findViewById(R.id.btnNotifyDeadline);
        MaterialButton btnMarkAllRead = findViewById(R.id.btnMarkAllRead);

        btnSendAlert.setOnClickListener(v -> sendSampleDeadlineNotification());
        btnMarkAllRead.setOnClickListener(v -> markAllAsRead());
    }

    private void sendSampleDeadlineNotification() {
        try {
            String title = "Upcoming Deadline Reminder";
            String message = "Arrange medals and trophies before Jan 10, 2027.";
            Notification n = new Notification(
                    "n_" + UUID.randomUUID().toString().substring(0, 8),
                    "u1",
                    title,
                    message,
                    "deadline",
                    "evt_sports",
                    false,
                    System.currentTimeMillis()
            );
            dbHelper.insertNotification(n);
            notifications.add(0, n);
            NotificationHelper.showNotification(this, (int) (System.currentTimeMillis() % 10000), title, message);
            renderNotifications();
            showStatusMessage("Success: Notification sent and saved.", false);
        } catch (Exception e) {
            showStatusMessage("Error: Unable to send notification. " + e.getMessage(), true);
        }
    }

    private void markAllAsRead() {
        if (notifications == null || notifications.isEmpty()) {
            showStatusMessage("Error: No notifications to update.", true);
            return;
        }
        for (Notification n : notifications) {
            n.setRead(true);
        }
        renderNotifications();
        showStatusMessage("Success: All notifications marked as read.", false);
    }

    private void renderNotifications() {
        containerNotifications.removeAllViews();
        for (Notification n : notifications) {
            MaterialCardView card = new MaterialCardView(this);
            card.setRadius(18f);
            card.setCardElevation(n.isRead() ? 0f : 2f);
            card.setCardBackgroundColor(ContextCompat.getColor(this,
                    n.isRead() ? R.color.surface : R.color.primary_soft));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            params.bottomMargin = 16;

            LinearLayout inner = new LinearLayout(this);
            inner.setOrientation(LinearLayout.VERTICAL);
            inner.setPadding(32, 26, 32, 26);

            TextView tvTitle = new TextView(this);
            tvTitle.setText(n.getTitle() + (n.isRead() ? "" : "  • NEW"));
            tvTitle.setTextSize(15);
            tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
            tvTitle.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
            inner.addView(tvTitle);

            TextView tvMsg = new TextView(this);
            tvMsg.setText(n.getMessage());
            tvMsg.setTextSize(14);
            tvMsg.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
            tvMsg.setPadding(0, 6, 0, 6);
            inner.addView(tvMsg);

            TextView tvTime = new TextView(this);
            tvTime.setText(n.getType().toUpperCase() + " • " + DateTimeFormatterHelper.formatRelativeTime(n.getTimestamp()));
            tvTime.setTextSize(11);
            tvTime.setTextColor(ContextCompat.getColor(this, R.color.accent_dark));
            inner.addView(tvTime);

            card.addView(inner);
            containerNotifications.addView(card, params);
        }
    }

    private void showStatusMessage(String message, boolean isError) {
        tvStatus.setVisibility(View.VISIBLE);
        tvStatus.setText(message);
        tvStatus.setTextColor(ContextCompat.getColor(this,
                isError ? R.color.primary_dark : R.color.accent_dark));
    }
}
