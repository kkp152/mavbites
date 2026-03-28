package com.mavbites.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mavbites.app.databinding.ItemAdminMenuBinding;
import com.mavbites.app.model.MenuItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AdminMenuAdapter extends RecyclerView.Adapter<AdminMenuAdapter.VH> {

    public interface Listener {
        void onDelete(MenuItem item);
    }

    private final List<MenuItem> items = new ArrayList<>();
    private final Listener listener;

    public AdminMenuAdapter(Listener listener) {
        this.listener = listener;
    }

    public void setItems(List<MenuItem> next) {
        items.clear();
        if (next != null) items.addAll(next);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemAdminMenuBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        MenuItem m = items.get(position);
        h.b.textName.setText(m.getName());
        h.b.textMeta.setText(String.format(Locale.US, "%s · $%.2f · %s",
                m.getCategory(), m.getPrice(), m.isAvailable() ? "Available" : "Unavailable"));
        h.b.buttonDelete.setOnClickListener(v -> listener.onDelete(m));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final ItemAdminMenuBinding b;

        VH(ItemAdminMenuBinding b) {
            super(b.getRoot());
            this.b = b;
        }
    }
}
