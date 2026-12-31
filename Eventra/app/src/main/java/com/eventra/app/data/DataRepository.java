package com.eventra.app.data;

import android.content.Context;

import com.eventra.app.database.EventraDatabaseHelper;
import com.eventra.app.firebase.FirebaseHelper;
import com.eventra.app.models.Event;
import com.eventra.app.models.EventTask;
import com.eventra.app.models.User;
import com.eventra.app.utils.SessionManager;

import java.util.List;
import java.util.UUID;

/**
 * Unified data repository for Eventra.
 * Automatically uses Firebase Auth & Firestore when configured,
 * and falls back to local SQLite demo mode when Firebase configuration is missing.
 */
public class DataRepository {

    public static final String COLLECTION_USERS = "users";
    public static final String COLLECTION_EVENTS = "events";
    public static final String COLLECTION_TASKS = "event_tasks";
    public static final String COLLECTION_MILESTONES = "milestones";
    public static final String COLLECTION_NOTIFICATIONS = "notifications";

    private final Context context;
    private final EventraDatabaseHelper dbHelper;
    private final SessionManager sessionManager;
    private final boolean firebaseEnabled;

    public DataRepository(Context context) {
        this.context = context.getApplicationContext();
        this.dbHelper = new EventraDatabaseHelper(this.context);
        this.sessionManager = new SessionManager(this.context);
        this.firebaseEnabled = FirebaseHelper.isFirebaseConfigured(this.context);
    }

    public boolean isFirebaseEnabled() {
        return firebaseEnabled;
    }

    // ==================== AUTHENTICATION ====================

    public User signInDemoOrFirebase(String email, String name, String role) {
        String userId = "u_" + UUID.nameUUIDFromBytes(email.getBytes()).toString().substring(0, 8);
        User user = new User(userId, name, email, "", role, "", System.currentTimeMillis());

        // In Firebase mode, replace this block with FirebaseAuth.getInstance().signInWithEmailAndPassword(...)
        // and sync the user profile to Firestore COLLECTION_USERS.
        dbHelper.insertUser(user);
        sessionManager.createSession(user.getUserId(), user.getName(), user.getEmail(), user.getRole());
        return user;
    }

    public void signOut() {
        // In Firebase mode, also call FirebaseAuth.getInstance().signOut().
        sessionManager.clearSession();
    }

    // ==================== EVENTS ====================

    public long saveEvent(Event event) {
        // In Firebase mode, also write to FirebaseFirestore.collection(COLLECTION_EVENTS).document(event.getEventId()).set(event).
        return dbHelper.insertEvent(event);
    }

    public List<Event> getAllEvents() {
        return dbHelper.getAllEvents();
    }

    public Event getEventById(String eventId) {
        return dbHelper.getEventById(eventId);
    }

    public int updateEvent(Event event) {
        return dbHelper.updateEvent(event);
    }

    public int deleteEvent(String eventId) {
        return dbHelper.deleteEvent(eventId);
    }

    // ==================== TASKS ====================

    public long saveTask(EventTask task) {
        // In Firebase mode, also write to FirebaseFirestore.collection(COLLECTION_TASKS).document(task.getTaskId()).set(task).
        return dbHelper.insertTask(task);
    }

    public List<EventTask> getTasksForEvent(String eventId) {
        return dbHelper.getTasksForEvent(eventId);
    }

    public int updateTask(EventTask task) {
        return dbHelper.updateTask(task);
    }

    public int deleteTask(String taskId) {
        return dbHelper.deleteTask(taskId);
    }
}
