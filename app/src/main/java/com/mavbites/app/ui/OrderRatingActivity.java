package com.mavbites.app.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.mavbites.app.data.OrderRepository;
import com.mavbites.app.data.RatingRepository;
import com.mavbites.app.data.SessionManager;
import com.mavbites.app.databinding.ActivityOrderRatingBinding;
import com.mavbites.app.model.FoodRating;
import com.mavbites.app.model.Order;
import com.mavbites.app.ui.adapters.RatingRowsAdapter;

public class OrderRatingActivity extends AppCompatActivity {

    public static final String EXTRA_ORDER_ID = "order_id";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityOrderRatingBinding b = ActivityOrderRatingBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        String orderId = getIntent().getStringExtra(EXTRA_ORDER_ID);
        Order order = orderId != null ? OrderRepository.get().find(orderId) : null;
        SessionManager session = new SessionManager(this);
        if (order == null || !order.getUserEmail().equalsIgnoreCase(session.getEmail())) {
            Toast.makeText(this, "Order not found.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        b.textTitle.setText(getString(com.mavbites.app.R.string.rate_items) + " — #" + order.getId());
        RatingRowsAdapter adapter = new RatingRowsAdapter();
        adapter.setFromOrderLines(order.getLines());
        b.recyclerRating.setLayoutManager(new LinearLayoutManager(this));
        b.recyclerRating.setAdapter(adapter);

        b.buttonSubmit.setOnClickListener(v -> {
            adapter.syncVisibleRows(b.recyclerRating);
            String email = session.getEmail();
            int saved = 0;
            for (RatingRowsAdapter.Row r : adapter.getRows()) {
                if (r.stars <= 0) continue;
                if (RatingRepository.get().hasRated(email, order.getId(), r.menuItemId)) continue;
                RatingRepository.get().add(new FoodRating(r.menuItemId, order.getId(), email, r.stars, r.comment));
                saved++;
            }
            Toast.makeText(this, saved > 0 ? "Thanks for your feedback!" : "Select at least one star to rate.", Toast.LENGTH_SHORT).show();
            if (saved > 0) finish();
        });
    }
}
