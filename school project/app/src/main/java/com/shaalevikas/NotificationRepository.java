package com.shaalevikas;

import java.util.ArrayList;
import java.util.List;

public class NotificationRepository {
    private static final List<NotifItem> notifications = new ArrayList<>();

    static {
        // Initial sample notifications
        notifications.add(new NotifItem("Repair Progress Updated", "The status of 'Classroom Benches' has been updated to 'Completed'.", "2 hours ago"));
        notifications.add(new NotifItem("Thank You!", "Govt School Tumkur sent a thank you note for your recent contribution.", "1 day ago"));
        notifications.add(new NotifItem("Project Milestone", "Roof repair at Govt School Mysore has reached 70% completion.", "3 days ago"));
    }

    public static List<NotifItem> getNotifications() {
        return new ArrayList<>(notifications);
    }

    public static void addNotification(String title, String message, String time) {
        notifications.add(0, new NotifItem(title, message, time));
    }

    public static void addSupportRequestNotification(String schoolName, String needTitle) {
        addNotification("New Support Request", 
            "A donor is interested in supporting '" + needTitle + "' at " + schoolName + ".", 
            "Just now");
    }

    public static class NotifItem {
        public String title, message, time;
        public NotifItem(String title, String message, String time) {
            this.title = title;
            this.message = message;
            this.time = time;
        }
    }
}
