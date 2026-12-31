package com.eventra.app.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.eventra.app.models.Event;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Events list screen showing upcoming and completed events
 * with live search and category filter chips.
 */
public class EventsListActivity extends AppCompatActivity {

    private List<Event> allEvents = new ArrayList<>();
    private LinearLayout containerEventsList;
    private View emptyStateView;
    private String searchQuery = "";
    private String selectedCategory = "All";
    private String selectedStatus = "Upcoming";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events_list);

        DataRepository repository = new DataRepository(this);
        allEvents = repository.getAllEvents();

        containerEventsList = findViewById(R.id.containerEventsList);
        emptyStateView = findViewById(R.id.emptyStateEvents);
        TextInputEditText etSearch = findViewById(R.id.etSearchEvents);
        ChipGroup chipGroupCategories = findViewById(R.id.chipGroupCategories);
        ChipGroup chipGroupStatus = findViewById(R.id.chipGroupStatus);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchQuery = s != null ? s.toString().trim().toLowerCase(Locale.getDefault()) : "";
                applyFilters();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        chipGroupCategories.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (!checkedIds.isEmpty()) {
                Chip chip = group.findViewById(checkedIds.get(0));
                selectedCategory = chip != null ? chip.getText().toString() : "All";
            } else {
                selectedCategory = "All";
            }
            applyFilters();
        });

        chipGroupStatus.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (!checkedIds.isEmpty()) {
                Chip chip = group.findViewById(checkedIds.get(0));
                selectedStatus = chip != null ? chip.getText().toString() : "Upcoming";
            } else {
                selectedStatus = "All";
            }
            applyFilters();
        });

        applyFilters();
    }

    private void applyFilters() {
        List<Event> filtered = new ArrayList<>();
        for (Event event : allEvents) {
            boolean matchesCategory = "All".equalsIgnoreCase(selectedCategory)
                    || selectedCategory.equalsIgnoreCase(event.getCategory());
            boolean matchesStatus = "All".equalsIgnoreCase(selectedStatus)
                    || ("Completed".equalsIgnoreCase(selectedStatus)
                        ? "Completed".equalsIgnoreCase(event.getStatus())
                        : !"Completed".equalsIgnoreCase(event.getStatus()));
            boolean matchesSearch = searchQuery.isEmpty()
                    || (event.getTitle() != null && event.getTitle().toLowerCase(Locale.getDefault()).contains(searchQuery))
                    || (event.getLocation() != null && event.getLocation().toLowerCase(Locale.getDefault()).contains(searchQuery));

            if (matchesCategory && matchesStatus && matchesSearch) {
                filtered.add(event);
            }
        }

        renderEvents(filtered);
    }

    private void renderEvents(List<Event> events) {
        containerEventsList.removeAllViews();
        if (events.isEmpty()) {
            emptyStateView.setVisibility(View.VISIBLE);
            return;
        }
        emptyStateView.setVisibility(View.GONE);
        LayoutInflater inflater = LayoutInflater.from(this);
        for (Event event : events) {
            View card = inflater.inflate(R.layout.item_event_card, containerEventsList, false);
            ((TextView) card.findViewById(R.id.tvEventCategory)).setText(event.getCategory());
            ((TextView) card.findViewById(R.id.tvEventTitle)).setText(event.getTitle());
            ((TextView) card.findViewById(R.id.tvEventDate)).setText(event.getDate() + " • " + event.getTime());
            ((TextView) card.findViewById(R.id.tvEventLocation)).setText(event.getLocation());
            card.findViewById(R.id.btnEventAction).setOnClickListener(v ->
                    Toast.makeText(this, event.getTitle() + " (" + event.getStatus() + ")", Toast.LENGTH_SHORT).show()
            );
            containerEventsList.addView(card);
        }
    }
}
