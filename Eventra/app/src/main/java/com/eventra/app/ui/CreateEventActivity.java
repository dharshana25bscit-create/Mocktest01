package com.eventra.app.ui;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.eventra.app.models.Event;
import com.eventra.app.utils.SessionManager;
import com.eventra.app.utils.ValidationHelper;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;

/**
 * Form screen for creating and saving a new event in Eventra.
 */
public class CreateEventActivity extends AppCompatActivity {

    private TextInputLayout tilName, tilCategory, tilVenue, tilDate, tilTime, tilOrganizer;
    private TextInputEditText etName, etDescription, etCategory, etVenue, etDate, etTime, etOrganizer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_event);

        tilName = findViewById(R.id.tilEventName);
        tilCategory = findViewById(R.id.tilEventCategory);
        tilVenue = findViewById(R.id.tilEventVenue);
        tilDate = findViewById(R.id.tilEventDate);
        tilTime = findViewById(R.id.tilEventTime);
        tilOrganizer = findViewById(R.id.tilOrganizer);

        etName = findViewById(R.id.etEventName);
        etDescription = findViewById(R.id.etEventDescription);
        etCategory = findViewById(R.id.etEventCategory);
        etVenue = findViewById(R.id.etEventVenue);
        etDate = findViewById(R.id.etEventDate);
        etTime = findViewById(R.id.etEventTime);
        etOrganizer = findViewById(R.id.etOrganizer);

        SessionManager session = new SessionManager(this);
        if (!session.getUserName().isEmpty()) {
            etOrganizer.setText(session.getUserName());
        }

        etDate.setOnClickListener(v -> showDatePicker());
        etTime.setOnClickListener(v -> showTimePicker());

        MaterialButton btnSave = findViewById(R.id.btnSaveEvent);
        btnSave.setOnClickListener(v -> saveNewEvent());
    }

    private void showDatePicker() {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            String formatted = String.format(Locale.getDefault(), "%04d-%02d-%02d", year, month + 1, dayOfMonth);
            etDate.setText(formatted);
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void showTimePicker() {
        Calendar cal = Calendar.getInstance();
        new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            String amPm = hourOfDay >= 12 ? "PM" : "AM";
            int hour12 = hourOfDay % 12 == 0 ? 12 : hourOfDay % 12;
            String formatted = String.format(Locale.getDefault(), "%02d:%02d %s", hour12, minute, amPm);
            etTime.setText(formatted);
        }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), false).show();
    }

    private void saveNewEvent() {
        String name = getText(etName);
        String description = getText(etDescription);
        String category = getText(etCategory);
        String venue = getText(etVenue);
        String date = getText(etDate);
        String time = getText(etTime);
        String organizer = getText(etOrganizer);

        boolean valid = true;
        valid &= checkRequired(tilName, name, "Event name is required");
        valid &= checkRequired(tilCategory, category, "Category is required");
        valid &= checkRequired(tilVenue, venue, "Venue is required");
        valid &= checkRequired(tilDate, date, "Date is required");
        valid &= checkRequired(tilTime, time, "Start time is required");
        valid &= checkRequired(tilOrganizer, organizer, "Organizer details are required");

        if (!valid) {
            return;
        }

        String eventId = "evt_" + UUID.randomUUID().toString().substring(0, 8);
        Event event = new Event(
                eventId,
                name,
                description,
                category,
                date,
                time,
                venue,
                organizer,
                "",
                100,
                "Upcoming",
                System.currentTimeMillis()
        );

        new DataRepository(this).saveEvent(event);
        Toast.makeText(this, "Event saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private boolean checkRequired(TextInputLayout layout, String value, String errorMsg) {
        if (!ValidationHelper.isNotEmpty(value)) {
            layout.setError(errorMsg);
            return false;
        }
        layout.setError(null);
        return true;
    }

    private String getText(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }
}
