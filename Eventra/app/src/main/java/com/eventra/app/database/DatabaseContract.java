package com.eventra.app.database;

/**
 * Contract defining SQLite database name, version, table names, and column names for Eventra.
 */
public final class DatabaseContract {

    public static final String DATABASE_NAME = "eventra.db";
    public static final int DATABASE_VERSION = 1;

    private DatabaseContract() {
    }

    public static final class UsersTable {
        public static final String TABLE_NAME = "users";
        public static final String COL_USER_ID = "user_id";
        public static final String COL_NAME = "name";
        public static final String COL_EMAIL = "email";
        public static final String COL_PHONE = "phone";
        public static final String COL_ROLE = "role";
        public static final String COL_PROFILE_IMAGE_URL = "profile_image_url";
        public static final String COL_CREATED_AT = "created_at";
    }

    public static final class EventsTable {
        public static final String TABLE_NAME = "events";
        public static final String COL_EVENT_ID = "event_id";
        public static final String COL_TITLE = "title";
        public static final String COL_DESCRIPTION = "description";
        public static final String COL_CATEGORY = "category";
        public static final String COL_DATE = "date";
        public static final String COL_TIME = "time";
        public static final String COL_LOCATION = "location";
        public static final String COL_ORGANIZER_ID = "organizer_id";
        public static final String COL_BANNER_URL = "banner_url";
        public static final String COL_CAPACITY = "capacity";
        public static final String COL_STATUS = "status";
        public static final String COL_CREATED_AT = "created_at";
    }

    public static final class EventTasksTable {
        public static final String TABLE_NAME = "event_tasks";
        public static final String COL_TASK_ID = "task_id";
        public static final String COL_EVENT_ID = "event_id";
        public static final String COL_TITLE = "title";
        public static final String COL_DESCRIPTION = "description";
        public static final String COL_ASSIGNED_TO = "assigned_to";
        public static final String COL_PRIORITY = "priority";
        public static final String COL_STATUS = "status";
        public static final String COL_DUE_DATE = "due_date";
        public static final String COL_COMPLETED = "completed";
    }

    public static final class MilestonesTable {
        public static final String TABLE_NAME = "milestones";
        public static final String COL_MILESTONE_ID = "milestone_id";
        public static final String COL_EVENT_ID = "event_id";
        public static final String COL_TITLE = "title";
        public static final String COL_DESCRIPTION = "description";
        public static final String COL_TARGET_DATE = "target_date";
        public static final String COL_PROGRESS_PERCENT = "progress_percent";
        public static final String COL_ACHIEVED = "achieved";
    }

    public static final class NotificationsTable {
        public static final String TABLE_NAME = "notifications";
        public static final String COL_NOTIFICATION_ID = "notification_id";
        public static final String COL_USER_ID = "user_id";
        public static final String COL_TITLE = "title";
        public static final String COL_MESSAGE = "message";
        public static final String COL_TYPE = "type";
        public static final String COL_RELATED_EVENT_ID = "related_event_id";
        public static final String COL_READ = "is_read";
        public static final String COL_TIMESTAMP = "timestamp";
    }
}
