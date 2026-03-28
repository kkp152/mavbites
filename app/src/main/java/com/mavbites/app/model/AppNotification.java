package com.mavbites.app.model;

public class AppNotification {
    private final String id;
    private final String title;
    private final String message;
    private final long createdAtMillis;
    private final boolean read;

    public AppNotification(String id, String title, String message, long createdAtMillis, boolean read) {
        this.id = id;
        this.title = title;
        this.message = message;
        this.createdAtMillis = createdAtMillis;
        this.read = read;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public long getCreatedAtMillis() {
        return createdAtMillis;
    }

    public boolean isRead() {
        return read;
    }
}
