package com.mavbites.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mavbites.app.databinding.ItemAdminOrderBinding;
import com.mavbites.app.model.Order;
import com.mavbites.app.model.OrderStatus;
import com.mavbites.app.ui.OrderUi;

import java.util.ArrayList;
import java.util.List;

public class AdminOrderAdapter extends RecyclerView.Adapter<AdminOrderAdapter.VH> {

    public interface Listener {
        void onAccept(Order order);

        void onDispatch(Order order);
    }

    private final List<Order> orders = new ArrayList<>();
    private final Listener listener;

    public AdminOrderAdapter(Listener listener) {
        this.listener = listener;
    }

    public void setOrders(List<Order> next) {
        orders.clear();
        if (next != null) orders.addAll(next);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemAdminOrderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Order o = orders.get(position);
        h.b.textOrderId.setText("Order #" + o.getId());
        h.b.textUser.setText(o.getUserEmail());
        h.b.textStatus.setText(OrderUi.statusLabel(o.getStatus()));

        h.b.buttonAccept.setVisibility(View.GONE);
        h.b.buttonDispatch.setVisibility(View.GONE);

        OrderStatus s = o.getStatus();
        if (s == OrderStatus.PENDING) {
            h.b.buttonAccept.setVisibility(View.VISIBLE);
            h.b.buttonAccept.setOnClickListener(v -> listener.onAccept(o));
        } else if (s == OrderStatus.ACCEPTED) {
            h.b.buttonDispatch.setVisibility(View.VISIBLE);
            h.b.buttonDispatch.setText(com.mavbites.app.R.string.dispatch);
            h.b.buttonDispatch.setOnClickListener(v -> listener.onDispatch(o));
        } else if (s == OrderStatus.OUT_FOR_DELIVERY) {
            h.b.buttonDispatch.setVisibility(View.VISIBLE);
            h.b.buttonDispatch.setText(com.mavbites.app.R.string.mark_delivered);
            h.b.buttonDispatch.setOnClickListener(v -> listener.onDispatch(o));
        }
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final ItemAdminOrderBinding b;

        VH(ItemAdminOrderBinding b) {
            super(b.getRoot());
            this.b = b;
        }
    }
}
