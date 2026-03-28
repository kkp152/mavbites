package com.mavbites.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mavbites.app.data.RatingRepository;
import com.mavbites.app.databinding.ItemMenuRowBinding;
import com.mavbites.app.model.MenuItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MenuListAdapter extends RecyclerView.Adapter<MenuListAdapter.VH> {

    public interface Listener {
        void onAddToCart(MenuItem item);
    }

    private final List<MenuItem> items = new ArrayList<>();
    private final Listener listener;

    public MenuListAdapter(Listener listener) {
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
        ItemMenuRowBinding b = ItemMenuRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new VH(b);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        MenuItem m = items.get(position);
        h.b.textName.setText(m.getName());
        h.b.textDesc.setText(m.getDescription());
        h.b.textPrice.setText(String.format(Locale.US, "$%.2f", m.getPrice()));
        float avg = RatingRepository.get().averageStarsForItem(m.getId());
        if (avg <= 0) h.b.textRating.setText("—");
        else h.b.textRating.setText(String.format(Locale.US, "★ %.1f", avg));
        h.b.buttonAdd.setEnabled(m.isAvailable());
        h.b.buttonAdd.setOnClickListener(v -> listener.onAddToCart(m));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final ItemMenuRowBinding b;

        VH(ItemMenuRowBinding b) {
            super(b.getRoot());
            this.b = b;
        }
    }
}
