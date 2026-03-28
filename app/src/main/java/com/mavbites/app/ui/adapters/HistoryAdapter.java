package com.mavbites.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mavbites.app.databinding.ItemHistoryHeaderBinding;
import com.mavbites.app.databinding.ItemOrderRowBinding;
import com.mavbites.app.model.Order;
import com.mavbites.app.ui.OrderUi;

import java.util.ArrayList;
import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ORDER = 1;

    public interface Listener {
        void onOrderClicked(Order order);
    }

    private static class HeaderRow {
        final String title;

        HeaderRow(String title) {
            this.title = title;
        }
    }

    private final List<Object> rows = new ArrayList<>();
    private final Listener listener;

    public HistoryAdapter(Listener listener) {
        this.listener = listener;
    }

    public void setSections(String recentTitle, List<Order> recent, String pastTitle, List<Order> past) {
        rows.clear();
        rows.add(new HeaderRow(recentTitle));
        for (Order o : recent) rows.add(o);
        rows.add(new HeaderRow(pastTitle));
        for (Order o : past) rows.add(o);
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return rows.get(position) instanceof Order ? TYPE_ORDER : TYPE_HEADER;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            return new HeaderVH(ItemHistoryHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
        }
        return new OrderVH(ItemOrderRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Object o = rows.get(position);
        if (holder instanceof HeaderVH) {
            ((HeaderVH) holder).b.textHeader.setText(((HeaderRow) o).title);
        } else if (holder instanceof OrderVH) {
            Order order = (Order) o;
            OrderVH h = (OrderVH) holder;
            h.b.textOrderId.setText("Order #" + order.getId());
            h.b.textStatus.setText(OrderUi.statusLabel(order.getStatus()));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < order.getLines().size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(order.getLines().get(i).getItem().getName());
            }
            h.b.textSummary.setText(sb.toString());
            h.itemView.setOnClickListener(v -> listener.onOrderClicked(order));
        }
    }

    @Override
    public int getItemCount() {
        return rows.size();
    }

    static class HeaderVH extends RecyclerView.ViewHolder {
        final ItemHistoryHeaderBinding b;

        HeaderVH(ItemHistoryHeaderBinding b) {
            super(b.getRoot());
            this.b = b;
        }
    }

    static class OrderVH extends RecyclerView.ViewHolder {
        final ItemOrderRowBinding b;

        OrderVH(ItemOrderRowBinding b) {
            super(b.getRoot());
            this.b = b;
        }
    }
}
