package com.mavbites.app.model;

/**
 * Aligns with Iteration 2 notebook: pending → accept (preparing) → dispatch (out for delivery) → delivered.
 */
public enum OrderStatus {
    PENDING,
    ACCEPTED,
    OUT_FOR_DELIVERY,
    DELIVERED,
    CANCELLED
}
