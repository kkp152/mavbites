package com.mavbites.app.data;

import com.mavbites.app.model.CartLine;
import com.mavbites.app.model.MenuItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CartRepository {
    private static CartRepository instance;
    private final List<CartLine> lines = new ArrayList<>();

    private CartRepository() {}

    public static synchronized CartRepository get() {
        if (instance == null) instance = new CartRepository();
        return instance;
    }

    public List<CartLine> getLines() {
        return Collections.unmodifiableList(new ArrayList<>(lines));
    }

    public void addOrIncrement(MenuItem item) {
        for (CartLine line : lines) {
            if (line.getItem().getId().equals(item.getId())) {
                line.setQuantity(line.getQuantity() + 1);
                return;
            }
        }
        lines.add(new CartLine(item, 1));
    }

    public void removeLine(MenuItem item) {
        lines.removeIf(l -> l.getItem().getId().equals(item.getId()));
    }

    public void setQuantity(MenuItem item, int qty) {
        for (CartLine line : lines) {
            if (line.getItem().getId().equals(item.getId())) {
                line.setQuantity(qty);
                if (line.getQuantity() <= 0) lines.remove(line);
                return;
            }
        }
    }

    public void clear() {
        lines.clear();
    }

    public int totalItems() {
        int n = 0;
        for (CartLine l : lines) n += l.getQuantity();
        return n;
    }

    public double subtotal() {
        double t = 0;
        for (CartLine l : lines) t += l.lineTotal();
        return t;
    }

    public boolean isEmpty() {
        return lines.isEmpty();
    }
}
