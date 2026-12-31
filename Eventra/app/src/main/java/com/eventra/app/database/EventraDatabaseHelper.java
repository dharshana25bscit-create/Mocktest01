package com.eventra.app.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

import com.eventra.app.database.DatabaseContract.EventTasksTable;
import com.eventra.app.database.DatabaseContract.EventsTable;
import com.eventra.app.database.DatabaseContract.MilestonesTable;
import com.eventra.app.database.DatabaseContract.NotificationsTable;
import com.eventra.app.database.DatabaseContract.UsersTable;
import com.eventra.app.models.Event;
import com.eventra.app.models.EventTask;
import com.eventra.app.models.Milestone;
import com.eventra.app.models.Notification;
import com.eventra.app.models.User;

/**
 * SQLiteOpenHelper managing Eventra's local database tables and basic insert helpers.
 */
public class EventraDatabaseHelper extends SQLiteOpenHelper {

    private static final String SQL_CREATE_USERS =
            "CREATE TABLE " + UsersTable.TABLE_NAME + " (" +
                    UsersTable.COL_USER_ID + " TEXT PRIMARY KEY, " +
                    UsersTable.COL_NAME + " TEXT NOT NULL, " +
                    UsersTable.COL_EMAIL + " TEXT UNIQUE NOT NULL, " +
                    UsersTable.COL_PHONE + " TEXT, " +
                    UsersTable.COL_ROLE + " TEXT, " +
                    UsersTable.COL_PROFILE_IMAGE_URL + " TEXT, " +
                    UsersTable.COL_CREATED_AT + " INTEGER NOT NULL)";

    private static final String SQL_CREATE_EVENTS =
            "CREATE TABLE " + EventsTable.TABLE_NAME + " (" +
                    EventsTable.COL_EVENT_ID + " TEXT PRIMARY KEY, " +
                    EventsTable.COL_TITLE + " TEXT NOT NULL, " +
                    EventsTable.COL_DESCRIPTION + " TEXT, " +
                    EventsTable.COL_CATEGORY + " TEXT, " +
                    EventsTable.COL_DATE + " TEXT, " +
                    EventsTable.COL_TIME + " TEXT, " +
                    EventsTable.COL_LOCATION + " TEXT, " +
                    EventsTable.COL_ORGANIZER_ID + " TEXT, " +
                    EventsTable.COL_BANNER_URL + " TEXT, " +
                    EventsTable.COL_CAPACITY + " INTEGER DEFAULT 0, " +
                    EventsTable.COL_STATUS + " TEXT, " +
                    EventsTable.COL_CREATED_AT + " INTEGER NOT NULL)";

    private static final String SQL_CREATE_EVENT_TASKS =
            "CREATE TABLE " + EventTasksTable.TABLE_NAME + " (" +
                    EventTasksTable.COL_TASK_ID + " TEXT PRIMARY KEY, " +
                    EventTasksTable.COL_EVENT_ID + " TEXT NOT NULL, " +
                    EventTasksTable.COL_TITLE + " TEXT NOT NULL, " +
                    EventTasksTable.COL_DESCRIPTION + " TEXT, " +
                    EventTasksTable.COL_ASSIGNED_TO + " TEXT, " +
                    EventTasksTable.COL_PRIORITY + " TEXT, " +
                    EventTasksTable.COL_STATUS + " TEXT, " +
                    EventTasksTable.COL_DUE_DATE + " TEXT, " +
                    EventTasksTable.COL_COMPLETED + " INTEGER DEFAULT 0, " +
                    "FOREIGN KEY(" + EventTasksTable.COL_EVENT_ID + ") REFERENCES " +
                    EventsTable.TABLE_NAME + "(" + EventsTable.COL_EVENT_ID + ") ON DELETE CASCADE)";

    private static final String SQL_CREATE_MILESTONES =
            "CREATE TABLE " + MilestonesTable.TABLE_NAME + " (" +
                    MilestonesTable.COL_MILESTONE_ID + " TEXT PRIMARY KEY, " +
                    MilestonesTable.COL_EVENT_ID + " TEXT NOT NULL, " +
                    MilestonesTable.COL_TITLE + " TEXT NOT NULL, " +
                    MilestonesTable.COL_DESCRIPTION + " TEXT, " +
                    MilestonesTable.COL_TARGET_DATE + " TEXT, " +
                    MilestonesTable.COL_PROGRESS_PERCENT + " INTEGER DEFAULT 0, " +
                    MilestonesTable.COL_ACHIEVED + " INTEGER DEFAULT 0, " +
                    "FOREIGN KEY(" + MilestonesTable.COL_EVENT_ID + ") REFERENCES " +
                    EventsTable.TABLE_NAME + "(" + EventsTable.COL_EVENT_ID + ") ON DELETE CASCADE)";

    private static final String SQL_CREATE_NOTIFICATIONS =
            "CREATE TABLE " + NotificationsTable.TABLE_NAME + " (" +
                    NotificationsTable.COL_NOTIFICATION_ID + " TEXT PRIMARY KEY, " +
                    NotificationsTable.COL_USER_ID + " TEXT NOT NULL, " +
                    NotificationsTable.COL_TITLE + " TEXT NOT NULL, " +
                    NotificationsTable.COL_MESSAGE + " TEXT, " +
                    NotificationsTable.COL_TYPE + " TEXT, " +
                    NotificationsTable.COL_RELATED_EVENT_ID + " TEXT, " +
                    NotificationsTable.COL_READ + " INTEGER DEFAULT 0, " +
                    NotificationsTable.COL_TIMESTAMP + " INTEGER NOT NULL, " +
                    "FOREIGN KEY(" + NotificationsTable.COL_USER_ID + ") REFERENCES " +
                    UsersTable.TABLE_NAME + "(" + UsersTable.COL_USER_ID + ") ON DELETE CASCADE)";

    public EventraDatabaseHelper(Context context) {
        super(context, DatabaseContract.DATABASE_NAME, null, DatabaseContract.DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_USERS);
        db.execSQL(SQL_CREATE_EVENTS);
        db.execSQL(SQL_CREATE_EVENT_TASKS);
        db.execSQL(SQL_CREATE_MILESTONES);
        db.execSQL(SQL_CREATE_NOTIFICATIONS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + NotificationsTable.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + MilestonesTable.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + EventTasksTable.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + EventsTable.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + UsersTable.TABLE_NAME);
        onCreate(db);
    }

    public long insertUser(User user) {
        ContentValues values = new ContentValues();
        values.put(UsersTable.COL_USER_ID, user.getUserId());
        values.put(UsersTable.COL_NAME, user.getName());
        values.put(UsersTable.COL_EMAIL, user.getEmail());
        values.put(UsersTable.COL_PHONE, user.getPhone());
        values.put(UsersTable.COL_ROLE, user.getRole());
        values.put(UsersTable.COL_PROFILE_IMAGE_URL, user.getProfileImageUrl());
        values.put(UsersTable.COL_CREATED_AT, user.getCreatedAt());
        return getWritableDatabase().insertWithOnConflict(UsersTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public long insertEvent(Event event) {
        ContentValues values = new ContentValues();
        values.put(EventsTable.COL_EVENT_ID, event.getEventId());
        values.put(EventsTable.COL_TITLE, event.getTitle());
        values.put(EventsTable.COL_DESCRIPTION, event.getDescription());
        values.put(EventsTable.COL_CATEGORY, event.getCategory());
        values.put(EventsTable.COL_DATE, event.getDate());
        values.put(EventsTable.COL_TIME, event.getTime());
        values.put(EventsTable.COL_LOCATION, event.getLocation());
        values.put(EventsTable.COL_ORGANIZER_ID, event.getOrganizerId());
        values.put(EventsTable.COL_BANNER_URL, event.getBannerUrl());
        values.put(EventsTable.COL_CAPACITY, event.getCapacity());
        values.put(EventsTable.COL_STATUS, event.getStatus());
        values.put(EventsTable.COL_CREATED_AT, event.getCreatedAt());
        return getWritableDatabase().insertWithOnConflict(EventsTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public long insertTask(EventTask task) {
        ContentValues values = new ContentValues();
        values.put(EventTasksTable.COL_TASK_ID, task.getTaskId());
        values.put(EventTasksTable.COL_EVENT_ID, task.getEventId());
        values.put(EventTasksTable.COL_TITLE, task.getTitle());
        values.put(EventTasksTable.COL_DESCRIPTION, task.getDescription());
        values.put(EventTasksTable.COL_ASSIGNED_TO, task.getAssignedTo());
        values.put(EventTasksTable.COL_PRIORITY, task.getPriority());
        values.put(EventTasksTable.COL_STATUS, task.getStatus());
        values.put(EventTasksTable.COL_DUE_DATE, task.getDueDate());
        values.put(EventTasksTable.COL_COMPLETED, task.isCompleted() ? 1 : 0);
        return getWritableDatabase().insertWithOnConflict(EventTasksTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public long insertMilestone(Milestone milestone) {
        ContentValues values = new ContentValues();
        values.put(MilestonesTable.COL_MILESTONE_ID, milestone.getMilestoneId());
        values.put(MilestonesTable.COL_EVENT_ID, milestone.getEventId());
        values.put(MilestonesTable.COL_TITLE, milestone.getTitle());
        values.put(MilestonesTable.COL_DESCRIPTION, milestone.getDescription());
        values.put(MilestonesTable.COL_TARGET_DATE, milestone.getTargetDate());
        values.put(MilestonesTable.COL_PROGRESS_PERCENT, milestone.getProgressPercent());
        values.put(MilestonesTable.COL_ACHIEVED, milestone.isAchieved() ? 1 : 0);
        return getWritableDatabase().insertWithOnConflict(MilestonesTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public long insertNotification(Notification notification) {
        ContentValues values = new ContentValues();
        values.put(NotificationsTable.COL_NOTIFICATION_ID, notification.getNotificationId());
        values.put(NotificationsTable.COL_USER_ID, notification.getUserId());
        values.put(NotificationsTable.COL_TITLE, notification.getTitle());
        values.put(NotificationsTable.COL_MESSAGE, notification.getMessage());
        values.put(NotificationsTable.COL_TYPE, notification.getType());
        values.put(NotificationsTable.COL_RELATED_EVENT_ID, notification.getRelatedEventId());
        values.put(NotificationsTable.COL_READ, notification.isRead() ? 1 : 0);
        values.put(NotificationsTable.COL_TIMESTAMP, notification.getTimestamp());
        return getWritableDatabase().insertWithOnConflict(NotificationsTable.TABLE_NAME, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    // ==================== EVENT CRUD ====================

    public Event getEventById(String eventId) {
        Cursor cursor = getReadableDatabase().query(
                EventsTable.TABLE_NAME,
                null,
                EventsTable.COL_EVENT_ID + " = ?",
                new String[]{eventId},
                null,
                null,
                null
        );
        Event event = null;
        if (cursor.moveToFirst()) {
            event = readEventFromCursor(cursor);
        }
        cursor.close();
        return event;
    }

    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        Cursor cursor = getReadableDatabase().query(
                EventsTable.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                EventsTable.COL_DATE + " ASC"
        );
        while (cursor.moveToNext()) {
            events.add(readEventFromCursor(cursor));
        }
        cursor.close();
        return events;
    }

    public int updateEvent(Event event) {
        ContentValues values = new ContentValues();
        values.put(EventsTable.COL_TITLE, event.getTitle());
        values.put(EventsTable.COL_DESCRIPTION, event.getDescription());
        values.put(EventsTable.COL_CATEGORY, event.getCategory());
        values.put(EventsTable.COL_DATE, event.getDate());
        values.put(EventsTable.COL_TIME, event.getTime());
        values.put(EventsTable.COL_LOCATION, event.getLocation());
        values.put(EventsTable.COL_ORGANIZER_ID, event.getOrganizerId());
        values.put(EventsTable.COL_BANNER_URL, event.getBannerUrl());
        values.put(EventsTable.COL_CAPACITY, event.getCapacity());
        values.put(EventsTable.COL_STATUS, event.getStatus());
        return getWritableDatabase().update(
                EventsTable.TABLE_NAME,
                values,
                EventsTable.COL_EVENT_ID + " = ?",
                new String[]{event.getEventId()}
        );
    }

    public int deleteEvent(String eventId) {
        return getWritableDatabase().delete(
                EventsTable.TABLE_NAME,
                EventsTable.COL_EVENT_ID + " = ?",
                new String[]{eventId}
        );
    }

    // ==================== EVENT TASK CRUD ====================

    public EventTask getTaskById(String taskId) {
        Cursor cursor = getReadableDatabase().query(
                EventTasksTable.TABLE_NAME,
                null,
                EventTasksTable.COL_TASK_ID + " = ?",
                new String[]{taskId},
                null,
                null,
                null
        );
        EventTask task = null;
        if (cursor.moveToFirst()) {
            task = readTaskFromCursor(cursor);
        }
        cursor.close();
        return task;
    }

    public List<EventTask> getTasksForEvent(String eventId) {
        List<EventTask> tasks = new ArrayList<>();
        Cursor cursor = getReadableDatabase().query(
                EventTasksTable.TABLE_NAME,
                null,
                EventTasksTable.COL_EVENT_ID + " = ?",
                new String[]{eventId},
                null,
                null,
                EventTasksTable.COL_DUE_DATE + " ASC"
        );
        while (cursor.moveToNext()) {
            tasks.add(readTaskFromCursor(cursor));
        }
        cursor.close();
        return tasks;
    }

    public int updateTask(EventTask task) {
        ContentValues values = new ContentValues();
        values.put(EventTasksTable.COL_EVENT_ID, task.getEventId());
        values.put(EventTasksTable.COL_TITLE, task.getTitle());
        values.put(EventTasksTable.COL_DESCRIPTION, task.getDescription());
        values.put(EventTasksTable.COL_ASSIGNED_TO, task.getAssignedTo());
        values.put(EventTasksTable.COL_PRIORITY, task.getPriority());
        values.put(EventTasksTable.COL_STATUS, task.getStatus());
        values.put(EventTasksTable.COL_DUE_DATE, task.getDueDate());
        values.put(EventTasksTable.COL_COMPLETED, task.isCompleted() ? 1 : 0);
        return getWritableDatabase().update(
                EventTasksTable.TABLE_NAME,
                values,
                EventTasksTable.COL_TASK_ID + " = ?",
                new String[]{task.getTaskId()}
        );
    }

    public int deleteTask(String taskId) {
        return getWritableDatabase().delete(
                EventTasksTable.TABLE_NAME,
                EventTasksTable.COL_TASK_ID + " = ?",
                new String[]{taskId}
        );
    }

    private Event readEventFromCursor(Cursor cursor) {
        return new Event(
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_EVENT_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_TITLE)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_DESCRIPTION)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_CATEGORY)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_DATE)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_TIME)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_LOCATION)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_ORGANIZER_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_BANNER_URL)),
                cursor.getInt(cursor.getColumnIndexOrThrow(EventsTable.COL_CAPACITY)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventsTable.COL_STATUS)),
                cursor.getLong(cursor.getColumnIndexOrThrow(EventsTable.COL_CREATED_AT))
        );
    }

    private EventTask readTaskFromCursor(Cursor cursor) {
        return new EventTask(
                cursor.getString(cursor.getColumnIndexOrThrow(EventTasksTable.COL_TASK_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventTasksTable.COL_EVENT_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventTasksTable.COL_TITLE)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventTasksTable.COL_DESCRIPTION)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventTasksTable.COL_ASSIGNED_TO)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventTasksTable.COL_PRIORITY)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventTasksTable.COL_STATUS)),
                cursor.getString(cursor.getColumnIndexOrThrow(EventTasksTable.COL_DUE_DATE)),
                cursor.getInt(cursor.getColumnIndexOrThrow(EventTasksTable.COL_COMPLETED)) == 1
        );
    }
}
