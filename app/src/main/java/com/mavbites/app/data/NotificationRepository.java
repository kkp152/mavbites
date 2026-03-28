package com.mavbites.app.data;

import com.mavbites.app.model.AppNotification;
import com.mavbites.app.model.OrderStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public final class NotificationRepository {
    private static NotificationRepository instance;
    private final List<AppNotification> items = new ArrayList<>();

    private NotificationRepository() {}

    public static synchronized NotificationRepository get() {
        if (instance == null) instance = new NotificationRepository();
        return instance;
    }

    public void addForUser(String userEmail, String title, String message) {
        items.add(0, new AppNotification(
                UUID.randomUUID().toString(),
                title,
                message,
                System.currentTimeMillis(),
                false));
    }

    public void addWelcome(String userEmail) {
        addForUser(userEmail, "Welcome to MavBites", "Thanks for signing up — check Daily hot picks on your home screen.");
    }

    public void onOrderPlaced(String userEmail, String orderId) {
        addForUser(userEmail, "Order placed",
                String.format(Locale.US, "Your order #%s is placed. We'll keep you updated.", orderId));
    }

    public void onOrderStatus(String userEmail, String orderId, OrderStatus status) {
        String msg;
        switch (status) {
            case ACCEPTED:
                msg = String.format(Locale.US, "Order #%s: accepted — we're preparing it.", orderId);
                break;
            case OUT_FOR_DELIVERY:
                msg = String.format(Locale.US, "Order #%s: out for delivery.", orderId);
                break;
            case DELIVERED:
                msg = String.format(Locale.US, "Order #%s: delivered. Enjoy your meal!", orderId);
                break;
            default:
                msg = String.format(Locale.US, "Order #%s status: %s", orderId, status.name());
        }
        addForUser(userEmail, "Order update", msg);
    }

    public List<AppNotification> all() {
        return Collections.unmodifiableList(new ArrayList<>(items));
    }
}
