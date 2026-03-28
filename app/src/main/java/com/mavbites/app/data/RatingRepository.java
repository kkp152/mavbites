package com.mavbites.app.data;

import com.mavbites.app.model.FoodRating;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class RatingRepository {
    private static RatingRepository instance;
    private final List<FoodRating> ratings = new ArrayList<>();

    private RatingRepository() {}

    public static synchronized RatingRepository get() {
        if (instance == null) instance = new RatingRepository();
        return instance;
    }

    public void add(FoodRating r) {
        ratings.removeIf(x -> x.getMenuItemId().equals(r.getMenuItemId())
                && x.getOrderId().equals(r.getOrderId())
                && x.getUserEmail().equalsIgnoreCase(r.getUserEmail()));
        ratings.add(r);
    }

    public boolean hasRated(String userEmail, String orderId, String menuItemId) {
        String u = userEmail == null ? "" : userEmail.trim().toLowerCase(Locale.US);
        for (FoodRating r : ratings) {
            if (r.getOrderId().equals(orderId) && r.getMenuItemId().equals(menuItemId)
                    && r.getUserEmail().trim().toLowerCase(Locale.US).equals(u)) return true;
        }
        return false;
    }

    public float averageStarsForItem(String menuItemId) {
        int sum = 0, n = 0;
        for (FoodRating r : ratings) {
            if (r.getMenuItemId().equals(menuItemId)) {
                sum += r.getStars();
                n++;
            }
        }
        return n == 0 ? 0f : sum / (float) n;
    }

    public List<FoodRating> feedbackForItem(String menuItemId) {
        List<FoodRating> out = new ArrayList<>();
        for (FoodRating r : ratings) if (r.getMenuItemId().equals(menuItemId)) out.add(r);
        return Collections.unmodifiableList(out);
    }

    public Map<String, Float> averageByItemId() {
        Map<String, List<Integer>> tmp = new HashMap<>();
        for (FoodRating r : ratings) {
            tmp.computeIfAbsent(r.getMenuItemId(), k -> new ArrayList<>()).add(r.getStars());
        }
        Map<String, Float> out = new HashMap<>();
        for (Map.Entry<String, List<Integer>> e : tmp.entrySet()) {
            int s = 0;
            for (int v : e.getValue()) s += v;
            out.put(e.getKey(), s / (float) e.getValue().size());
        }
        return out;
    }
}
