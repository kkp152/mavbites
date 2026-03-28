package com.mavbites.app.ui.fragments;

import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.mavbites.app.data.MenuRepository;
import com.mavbites.app.databinding.FragmentAdminMenuBinding;
import com.mavbites.app.model.MenuItem;
import com.mavbites.app.ui.adapters.AdminMenuAdapter;

public class AdminMenuFragment extends Fragment {

    private FragmentAdminMenuBinding binding;
    private AdminMenuAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentAdminMenuBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        adapter = new AdminMenuAdapter(item -> {
            MenuRepository.get().removeById(item.getId());
            refresh();
            Toast.makeText(requireContext(), "Item removed.", Toast.LENGTH_SHORT).show();
        });
        binding.recyclerAdminMenu.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerAdminMenu.setAdapter(adapter);
        binding.fabAdd.setOnClickListener(v -> showAddDialog());
        refresh();
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        if (adapter != null) adapter.setItems(MenuRepository.get().getAll());
    }

    private void showAddDialog() {
        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        layout.setPadding(pad, pad, pad, pad);
        EditText name = new EditText(requireContext());
        name.setHint("Name");
        EditText desc = new EditText(requireContext());
        desc.setHint("Description");
        EditText category = new EditText(requireContext());
        category.setHint("Category");
        EditText price = new EditText(requireContext());
        price.setHint("Price");
        price.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        layout.addView(name);
        layout.addView(desc);
        layout.addView(category);
        layout.addView(price);
        new AlertDialog.Builder(requireContext())
                .setTitle(com.mavbites.app.R.string.add_menu)
                .setView(layout)
                .setPositiveButton(com.mavbites.app.R.string.add_item, (d, w) -> {
                    try {
                        double p = Double.parseDouble(price.getText().toString().trim());
                        MenuItem m = new MenuItem(
                                name.getText().toString().trim(),
                                desc.getText().toString().trim(),
                                category.getText().toString().trim(),
                                p,
                                true);
                        MenuRepository.get().addItem(m);
                        refresh();
                    } catch (Exception e) {
                        Toast.makeText(requireContext(), "Invalid price or empty fields.", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
