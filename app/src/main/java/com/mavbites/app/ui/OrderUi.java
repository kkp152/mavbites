package com.mavbites.app.ui;

import com.mavbites.app.model.OrderStatus;

public final class OrderUi {
    private OrderUi() {}

    public static String statusLabel(OrderStatus s) {
        if (s == null) return "";
        switch (s) {
            case PENDING:
                return "Pending";
            case ACCEPTED:
                return "Accepted — preparing";
            case OUT_FOR_DELIVERY:
                return "Out for delivery";
            case DELIVERED:
                return "Delivered";
            case CANCELLED:
                return "Cancelled";
            default:
                return s.name();
        }
    }
}
