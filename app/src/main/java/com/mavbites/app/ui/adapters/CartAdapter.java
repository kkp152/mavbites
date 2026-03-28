package com.mavbites.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mavbites.app.databinding.ItemCartRowBinding;
import com.mavbites.app.model.CartLine;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.VH> {

    public interface Listener {
        void onRemove(CartLine line);
    }

    private final List<CartLine> lines = new ArrayList<>();
    private final Listener listener;

    public CartAdapter(Listener listener) {
        this.listener = listener;
    }

    public void setLines(List<CartLine> next) {
        lines.clear();
        if (next != null) lines.addAll(next);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemCartRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        CartLine line = lines.get(position);
        h.b.textName.setText(line.getItem().getName());
        h.b.textLineTotal.setText(String.format(Locale.US, "%d × $%.2f = $%.2f",
                line.getQuantity(), line.getItem().getPrice(), line.lineTotal()));
        h.b.buttonDelete.setOnClickListener(v -> listener.onRemove(line));
    }

    @Override
    public int getItemCount() {
        return lines.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final ItemCartRowBinding b;

        VH(ItemCartRowBinding b) {
            super(b.getRoot());
            this.b = b;
        }
    }
}
