package com.mavbites.app.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.mavbites.app.data.OrderRepository;
import com.mavbites.app.databinding.FragmentAdminOrdersBinding;
import com.mavbites.app.model.Order;
import com.mavbites.app.ui.adapters.AdminOrderAdapter;

public class AdminOrdersFragment extends Fragment implements OrderRepository.Listener {

    private FragmentAdminOrdersBinding binding;
    private AdminOrderAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAdminOrdersBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        adapter = new AdminOrderAdapter(new AdminOrderAdapter.Listener() {
            @Override
            public void onAccept(Order order) {
                if (OrderRepository.get().adminAccept(order.getId())) {
                    Toast.makeText(requireContext(), "Order accepted.", Toast.LENGTH_SHORT).show();
                    refresh();
                }
            }

            @Override
            public void onDispatch(Order order) {
                if (OrderRepository.get().adminDispatch(order.getId())) {
                    Toast.makeText(requireContext(), "Status updated.", Toast.LENGTH_SHORT).show();
                    refresh();
                }
            }
        });
        binding.recyclerAdminOrders.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerAdminOrders.setAdapter(adapter);
        OrderRepository.get().addListener(this);
        refresh();
    }

    @Override
    public void onDestroyView() {
        OrderRepository.get().removeListener(this);
        binding = null;
        super.onDestroyView();
    }

    private void refresh() {
        if (adapter != null) adapter.setOrders(OrderRepository.get().pendingForAdmin());
    }

    @Override
    public void onOrdersChanged() {
        if (!isAdded() || binding == null || adapter == null) return;
        refresh();
    }
}
