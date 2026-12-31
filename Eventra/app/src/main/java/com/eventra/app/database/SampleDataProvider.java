package com.eventra.app.database;

import android.content.Context;

import com.eventra.app.models.Event;
import com.eventra.app.models.EventTask;
import com.eventra.app.models.Milestone;
import com.eventra.app.models.Notification;
import com.eventra.app.models.User;

import java.util.ArrayList;
import java.util.List;

/**
 * Provides sample community events, tasks, milestones, users, and notifications
 * for demo and local testing in Eventra.
 */
public final class SampleDataProvider {

    private SampleDataProvider() {
    }

    public static void seedDatabase(Context context) {
        EventraDatabaseHelper db = new EventraDatabaseHelper(context);
        long now = System.currentTimeMillis();

        for (User user : getSampleUsers(now)) {
            db.insertUser(user);
        }
        for (Event event : getSampleEvents(now)) {
            db.insertEvent(event);
        }
        for (EventTask task : getSampleTasks()) {
            db.insertTask(task);
        }
        for (Milestone milestone : getSampleMilestones()) {
            db.insertMilestone(milestone);
        }
        for (Notification notification : getSampleNotifications(now)) {
            db.insertNotification(notification);
        }
    }

    public static List<User> getSampleUsers(long now) {
        List<User> users = new ArrayList<>();
        users.add(new User("u1", "Dharshana R", "dharshana@eventra.app", "9876543210", "organizer", "", now));
        users.add(new User("u2", "Arjun Kumar", "arjun@eventra.app", "9876543211", "volunteer", "", now));
        users.add(new User("u3", "Meera Nair", "meera@eventra.app", "9876543212", "coordinator", "", now));
        return users;
    }

    public static List<Event> getSampleEvents(long now) {
        List<Event> events = new ArrayList<>();
        events.add(new Event(
                "evt_sports",
                "Community Sports Day",
                "Annual track, relay, football, and badminton tournament for all age groups.",
                "Sports",
                "2027-01-16",
                "08:00 AM",
                "City Athletics Ground",
                "u1",
                "",
                250,
                "Upcoming",
                now
        ));
        events.add(new Event(
                "evt_cultural",
                "Cultural Festival 2027",
                "Evening of music, folk dance, drama, food stalls, and art exhibitions.",
                "Cultural",
                "2027-01-24",
                "05:00 PM",
                "Main Community Auditorium",
                "u1",
                "",
                500,
                "Upcoming",
                now
        ));
        events.add(new Event(
                "evt_cleaning",
                "Green City Cleaning Drive",
                "Neighborhood cleanup, waste segregation workshop, and tree planting morning.",
                "Environment",
                "2027-02-07",
                "07:00 AM",
                "Central Park Gate 2",
                "u3",
                "",
                120,
                "Upcoming",
                now
        ));
        events.add(new Event(
                "evt_charity",
                "Helping Hands Charity Event",
                "Book, clothing, and food donation drive supporting local community shelters.",
                "Charity",
                "2027-02-20",
                "10:00 AM",
                "Town Hall Courtyard",
                "u1",
                "",
                300,
                "Planning",
                now
        ));
        return events;
    }

    public static List<EventTask> getSampleTasks() {
        List<EventTask> tasks = new ArrayList<>();
        // Sports Day tasks
        tasks.add(new EventTask("t1", "evt_sports", "Book athletics ground", "Confirm permit with city office", "u1", "High", "Done", "2027-01-05", true));
        tasks.add(new EventTask("t2", "evt_sports", "Arrange medals and trophies", "Order 30 medals and 3 team cups", "u2", "Medium", "In Progress", "2027-01-10", false));
        tasks.add(new EventTask("t3", "evt_sports", "Set up first-aid tent", "Coordinate with volunteer paramedics", "u3", "High", "Pending", "2027-01-15", false));

        // Cultural Festival tasks
        tasks.add(new EventTask("t4", "evt_cultural", "Finalize stage schedule", "Confirm dance and music slots", "u1", "High", "Done", "2027-01-12", true));
        tasks.add(new EventTask("t5", "evt_cultural", "Book sound and lighting", "Test microphones and spotlights", "u2", "High", "Pending", "2027-01-20", false));

        // Cleaning Drive tasks
        tasks.add(new EventTask("t6", "evt_cleaning", "Collect gloves and trash bags", "Prepare kits for 120 volunteers", "u3", "High", "In Progress", "2027-02-02", false));
        tasks.add(new EventTask("t7", "evt_cleaning", "Arrange waste pickup truck", "Schedule municipal disposal van", "u1", "Medium", "Pending", "2027-02-05", false));

        // Charity Event tasks
        tasks.add(new EventTask("t8", "evt_charity", "Set up donation booths", "Label books, clothes, and food zones", "u2", "Medium", "Pending", "2027-02-15", false));
        tasks.add(new EventTask("t9", "evt_charity", "Coordinate with shelter homes", "Confirm delivery schedule and count", "u3", "High", "Done", "2027-02-10", true));
        return tasks;
    }

    public static List<Milestone> getSampleMilestones() {
        List<Milestone> milestones = new ArrayList<>();
        milestones.add(new Milestone("m1", "evt_sports", "Venue Confirmed", "Ground booking approved", "2027-01-05", 100, true));
        milestones.add(new Milestone("m2", "evt_cultural", "Performer Lineup Locked", "All cultural teams confirmed", "2027-01-14", 75, false));
        milestones.add(new Milestone("m3", "evt_cleaning", "Volunteer Registration Open", "Target 120 volunteers signed up", "2027-01-30", 50, false));
        milestones.add(new Milestone("m4", "evt_charity", "Partner Shelters Confirmed", "3 local shelters onboarded", "2027-02-10", 100, true));
        return milestones;
    }

    public static List<Notification> getSampleNotifications(long now) {
        List<Notification> notifications = new ArrayList<>();
        notifications.add(new Notification("n1", "u1", "Sports Day Permit Approved", "City Athletics Ground is booked for Jan 16, 2027.", "milestone", "evt_sports", false, now - 3600000));
        notifications.add(new Notification("n2", "u2", "New Task Assigned", "Arrange medals and trophies before Jan 10, 2027.", "task", "evt_sports", false, now - 7200000));
        notifications.add(new Notification("n3", "u3", "Cleaning Drive Reminder", "Collect gloves and trash bags by Feb 02, 2027.", "reminder", "evt_cleaning", true, now - 86400000));
        return notifications;
    }
}
