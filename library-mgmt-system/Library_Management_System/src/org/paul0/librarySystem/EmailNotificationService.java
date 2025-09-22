package org.paul0.librarySystem;

public class EmailNotificationService implements NotificationService {
    @Override
    public void notify(String message, PatronEntity patron) {
        System.out.println("Email to " + patron.getName() + ": " + message);
    }
}
