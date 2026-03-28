package com.mavbites.app.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.mavbites.app.R;
import com.mavbites.app.data.OrderRepository;
import com.mavbites.app.data.SessionManager;
import com.mavbites.app.databinding.FragmentHistoryBinding;
import com.mavbites.app.model.Order;
import com.mavbites.app.ui.OrderRatingActivity;
import com.mavbites.app.ui.adapters.HistoryAdapter;

import java.util.ArrayList;
import java.util.List;

public class HistoryFragment extends Fragment {

    private FragmentHistoryBinding binding;
    private HistoryAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHistoryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        adapter = new HistoryAdapter(this::openRating);
        binding.recyclerHistory.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerHistory.setAdapter(adapter);
        load();
    }

    @Override
    public void onResume() {
        super.onResume();
        load();
    }

    private void load() {
        SessionManager sm = new SessionManager(requireContext());
        String email = sm.getEmail();
        List<Order> all = OrderRepository.get().forUser(email);
        long weekMs = 7L * 24 * 60 * 60 * 1000;
        long now = System.currentTimeMillis();
        List<Order> recent = new ArrayList<>();
        List<Order> past = new ArrayList<>();
        for (Order o : all) {
            if (now - o.getPlacedAtMillis() <= weekMs) recent.add(o);
            else past.add(o);
        }
        adapter.setSections(
                getString(R.string.recent_orders),
                recent,
                getString(R.string.past_orders),
                past);
    }

    private void openRating(Order order) {
        Intent i = new Intent(requireContext(), OrderRatingActivity.class);
        i.putExtra(OrderRatingActivity.EXTRA_ORDER_ID, order.getId());
        startActivity(i);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
