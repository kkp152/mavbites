package com.mavbites.app.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Order {
    private final String id;
    private final String userEmail;
    private final List<CartLine> lines;
    private OrderStatus status;
    private final long placedAtMillis;

    public Order(String userEmail, List<CartLine> lines) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.userEmail = userEmail;
        this.lines = new ArrayList<>();
        for (CartLine line : lines) {
            this.lines.add(new CartLine(line.getItem(), line.getQuantity()));
        }
        this.status = OrderStatus.PENDING;
        this.placedAtMillis = System.currentTimeMillis();
    }

    public String getId() {
        return id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public List<CartLine> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public long getPlacedAtMillis() {
        return placedAtMillis;
    }

    public double total() {
        double t = 0;
        for (CartLine line : lines) {
            t += line.lineTotal();
        }
        return t;
    }
}
