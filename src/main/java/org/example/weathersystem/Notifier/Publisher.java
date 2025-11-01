package org.example.weathersystem.Notifier;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Publisher {
    public List<Notifier> notifiers;

    public Publisher() {
        notifiers = new ArrayList<>();
    }

    public void add(Notifier notifier) {
        notifiers.add(notifier);
    }

    public void remove(Class<? extends Notifier> type) {
        synchronized (notifiers) {
            notifiers.removeIf(notifier -> notifier.getClass().equals(type));
        }
    }

    public String getNotifications(String location) {
        StringBuilder notifications = new StringBuilder();
        notifications.append("Now in Astana  ");
        for (Notifier notifier : notifiers) {
            notifications.append(notifier.sendNotification(location)).append(", ");
        }
        notifications.replace(notifications.length() - 2, notifications.length(), ".");
        return notifications.toString();
    }

}
