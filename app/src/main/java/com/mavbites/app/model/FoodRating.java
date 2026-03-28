package com.mavbites.app.model;

public class FoodRating {
    private final String menuItemId;
    private final String orderId;
    private final String userEmail;
    private final int stars;
    private final String comment;

    public FoodRating(String menuItemId, String orderId, String userEmail, int stars, String comment) {
        this.menuItemId = menuItemId;
        this.orderId = orderId;
        this.userEmail = userEmail;
        this.stars = stars;
        this.comment = comment == null ? "" : comment;
    }

    public String getMenuItemId() {
        return menuItemId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public int getStars() {
        return stars;
    }

    public String getComment() {
        return comment;
    }
}
