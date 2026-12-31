package com.eventra.app.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.eventra.app.R;
import com.eventra.app.data.DataRepository;
import com.eventra.app.database.EventraDatabaseHelper;
import com.eventra.app.models.EventTask;
import com.eventra.app.models.Milestone;
import com.eventra.app.utils.ValidationHelper;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/**
 * Allows event organizers to create dated tasks and milestones
 * with title, description, assignee, due date, and priority.
 */
public class TaskManagementActivity extends AppCompatActivity {

    public static final String EXTRA_EVENT_ID = "extra_event_id";

    private String eventId;
    private DataRepository repository;
    private EventraDatabaseHelper dbHelper;
    private TextInputLayout tilTitle, tilAssignee, tilDueDate;
    private TextInputEditText etTitle, etDesc, etAssignee, etDueDate;
    private ChipGroup chipGroupPriority;
    private LinearLayout containerTaskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_management);

        eventId = getIntent().getStringExtra(EXTRA_EVENT_ID);
        if (eventId == null || eventId.isEmpty()) {
            eventId = "evt_sports";
        }

        repository = new DataRepository(this);
        dbHelper = new EventraDatabaseHelper(this);

        tilTitle = findViewById(R.id.tilTaskTitle);
        tilAssignee = findViewById(R.id.tilTaskAssignee);
        tilDueDate = findViewById(R.id.tilTaskDueDate);

        etTitle = findViewById(R.id.etTaskTitle);
        etDesc = findViewById(R.id.etTaskDesc);
        etAssignee = findViewById(R.id.etTaskAssignee);
        etDueDate = findViewById(R.id.etTaskDueDate);
        chipGroupPriority = findViewById(R.id.chipGroupPriority);
        containerTaskList = findViewById(R.id.containerTaskList);

        etDueDate.setOnClickListener(v -> showDatePicker());

        MaterialButton btnAddTask = findViewById(R.id.btnAddTask);
        MaterialButton btnAddMilestone = findViewById(R.id.btnAddMilestone);

        btnAddTask.setOnClickListener(v -> saveTask());
        btnAddMilestone.setOnClickListener(v -> saveMilestone());

        refreshTaskList();
    }

    private void showDatePicker() {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            String formatted = String.format(Locale.getDefault(), "%04d-%02d-%02d", year, month + 1, dayOfMonth);
            etDueDate.setText(formatted);
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void saveTask() {
        String title = getText(etTitle);
        String desc = getText(etDesc);
        String assignee = getText(etAssignee);
        String dueDate = getText(etDueDate);

        if (!validateInputs(title, assignee, dueDate)) {
            return;
        }

        String priority = getSelectedPriority();
        String taskId = "t_" + UUID.randomUUID().toString().substring(0, 8);
        EventTask task = new EventTask(taskId, eventId, title, desc, assignee, priority, "Pending", dueDate, false);
        repository.saveTask(task);

        Toast.makeText(this, "Task added!", Toast.LENGTH_SHORT).show();
        clearInputs();
        refreshTaskList();
    }

    private void saveMilestone() {
        String title = getText(etTitle);
        String desc = getText(etDesc);
        String dueDate = getText(etDueDate);

        if (!ValidationHelper.isNotEmpty(title) || !ValidationHelper.isNotEmpty(dueDate)) {
            Toast.makeText(this, "Enter title and due date for milestone", Toast.LENGTH_SHORT).show();
            return;
        }

        String milestoneId = "m_" + UUID.randomUUID().toString().substring(0, 8);
        Milestone milestone = new Milestone(milestoneId, eventId, title, desc, dueDate, 0, false);
        dbHelper.insertMilestone(milestone);

        Toast.makeText(this, "Milestone saved!", Toast.LENGTH_SHORT).show();
        clearInputs();
    }

    private boolean validateInputs(String title, String assignee, String dueDate) {
        boolean valid = true;
        if (!ValidationHelper.isNotEmpty(title)) {
            tilTitle.setError("Task title is required");
            valid = false;
        } else {
            tilTitle.setError(null);
        }
        if (!ValidationHelper.isNotEmpty(assignee)) {
            tilAssignee.setError("Assigned person is required");
            valid = false;
        } else {
            tilAssignee.setError(null);
        }
        if (!ValidationHelper.isNotEmpty(dueDate)) {
            tilDueDate.setError("Due date is required");
            valid = false;
        } else {
            tilDueDate.setError(null);
        }
        return valid;
    }

    private String getSelectedPriority() {
        int checkedId = chipGroupPriority.getCheckedChipId();
        if (checkedId != -1) {
            Chip chip = chipGroupPriority.findViewById(checkedId);
            if (chip != null) {
                return chip.getText().toString();
            }
        }
        return "Medium";
    }

    private void clearInputs() {
        etTitle.setText("");
        etDesc.setText("");
        etAssignee.setText("");
        etDueDate.setText("");
    }

    private void refreshTaskList() {
        containerTaskList.removeAllViews();
        List<EventTask> tasks = repository.getTasksForEvent(eventId);
        if (tasks.isEmpty()) {
            addRow("No tasks created for this event yet.");
            return;
        }
        for (EventTask task : tasks) {
            String status = task.isCompleted() ? "✓ " : "• ";
            addRow(status + task.getTitle() + " [" + task.getPriority() + "] • "
                    + task.getAssignedTo() + " • Due " + task.getDueDate());
        }
    }

    private void addRow(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(14);
        tv.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
        tv.setPadding(0, 8, 0, 8);
        containerTaskList.addView(tv);
    }

    private String getText(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }
}
