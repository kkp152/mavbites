package com.mavbites.app.ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mavbites.app.databinding.ItemRatingRowBinding;
import com.mavbites.app.model.CartLine;

import java.util.ArrayList;
import java.util.List;

public class RatingRowsAdapter extends RecyclerView.Adapter<RatingRowsAdapter.VH> {

    public static class Row {
        public final String menuItemId;
        public final String name;
        public int stars;
        public String comment = "";

        public Row(String menuItemId, String name) {
            this.menuItemId = menuItemId;
            this.name = name;
        }
    }

    private final List<Row> rows = new ArrayList<>();

    public void setFromOrderLines(List<CartLine> lines) {
        rows.clear();
        for (CartLine line : lines) {
            rows.add(new Row(line.getItem().getId(), line.getItem().getName()));
        }
        notifyDataSetChanged();
    }

    public List<Row> getRows() {
        return rows;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(ItemRatingRowBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Row r = rows.get(position);
        h.b.textItemName.setText(r.name);
        h.b.ratingBar.setRating(r.stars);
        h.b.inputComment.setText(r.comment);
        h.b.ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            if (fromUser) r.stars = (int) rating;
        });
        h.b.inputComment.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) r.comment = h.b.inputComment.getText() != null ? h.b.inputComment.getText().toString() : "";
        });
    }

    @Override
    public int getItemCount() {
        return rows.size();
    }

    public void syncVisibleRows(RecyclerView rv) {
        for (int i = 0; i < getItemCount(); i++) {
            Row r = rows.get(i);
            RecyclerView.ViewHolder vh = rv.findViewHolderForAdapterPosition(i);
            if (vh instanceof VH) {
                VH h = (VH) vh;
                r.stars = (int) h.b.ratingBar.getRating();
                r.comment = h.b.inputComment.getText() != null ? h.b.inputComment.getText().toString().trim() : "";
            }
        }
    }

    static class VH extends RecyclerView.ViewHolder {
        final ItemRatingRowBinding b;

        VH(ItemRatingRowBinding b) {
            super(b.getRoot());
            this.b = b;
        }
    }
}
