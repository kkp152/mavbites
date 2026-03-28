package com.mavbites.app.data;

import com.mavbites.app.model.MenuItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Single-restaurant menu (Iteration 2). Daily hot picks derive from order frequency.
 */
public final class MenuRepository {
    private static MenuRepository instance;

    private final List<MenuItem> items = new ArrayList<>();
    private final Map<String, Integer> orderCountByItemId = new HashMap<>();

    private MenuRepository() {
        seed();
    }

    public static synchronized MenuRepository get() {
        if (instance == null) instance = new MenuRepository();
        return instance;
    }

    private void seed() {
        items.add(new MenuItem("m1", "Maverick Burger", "Beef patty, cheddar, house sauce", "Mains", 10.99, true));
        items.add(new MenuItem("m2", "Campus Crunch Wrap", "Grilled chicken, veggies, chipotle", "Mains", 9.49, true));
        items.add(new MenuItem("m3", "Code & Crave Bowl", "Rice, black beans, avocado, salsa", "Bowls", 8.99, true));
        items.add(new MenuItem("m4", "Study Snack Fries", "Seasoned fries + dip", "Sides", 4.50, true));
        items.add(new MenuItem("m5", "Library Latte", "Espresso + steamed milk", "Drinks", 4.25, true));
        items.add(new MenuItem("m6", "Iteration Ice Cream", "Vanilla + caramel", "Desserts", 5.00, true));
        orderCountByItemId.put("m1", 12);
        orderCountByItemId.put("m2", 9);
        orderCountByItemId.put("m3", 7);
        orderCountByItemId.put("m4", 5);
        orderCountByItemId.put("m5", 8);
        orderCountByItemId.put("m6", 4);
    }

    public List<MenuItem> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(items));
    }

    public List<MenuItem> getAvailable() {
        List<MenuItem> out = new ArrayList<>();
        for (MenuItem m : items) if (m.isAvailable()) out.add(m);
        return out;
    }

    public List<MenuItem> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return getAvailable();
        String k = keyword.trim().toLowerCase(Locale.US);
        List<MenuItem> out = new ArrayList<>();
        for (MenuItem m : items) {
            if (!m.isAvailable()) continue;
            if (m.getName().toLowerCase(Locale.US).contains(k)
                    || m.getCategory().toLowerCase(Locale.US).contains(k)
                    || m.getDescription().toLowerCase(Locale.US).contains(k)) {
                out.add(m);
            }
        }
        return out;
    }

    /** Daily hot picks: top items by popularity (order frequency). */
    public List<MenuItem> getDailyHotPicks(int limit) {
        List<MenuItem> sorted = new ArrayList<>(items);
        sorted.sort(Comparator.comparingInt((MenuItem m) -> orderCountByItemId.getOrDefault(m.getId(), 0)).reversed());
        if (sorted.size() > limit) return new ArrayList<>(sorted.subList(0, limit));
        return sorted;
    }

    public void recordOrderLines(List<String> menuItemIds) {
        for (String id : menuItemIds) {
            orderCountByItemId.put(id, orderCountByItemId.getOrDefault(id, 0) + 1);
        }
    }

    public MenuItem findById(String id) {
        for (MenuItem m : items) if (m.getId().equals(id)) return m;
        return null;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public boolean removeById(String id) {
        return items.removeIf(m -> m.getId().equals(id));
    }

    public void updateItem(MenuItem updated) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId().equals(updated.getId())) {
                items.set(i, updated);
                return;
            }
        }
    }
}
