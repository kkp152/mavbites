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

import com.mavbites.app.data.CartRepository;
import com.mavbites.app.data.MenuRepository;
import com.mavbites.app.databinding.FragmentSearchBinding;
import com.mavbites.app.ui.adapters.MenuListAdapter;

public class SearchFragment extends Fragment {

    private FragmentSearchBinding binding;
    private MenuListAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSearchBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        adapter = new MenuListAdapter(item -> {
            CartRepository.get().addOrIncrement(item);
            Toast.makeText(requireContext(), "Added to cart", Toast.LENGTH_SHORT).show();
        });
        binding.recyclerResults.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerResults.setAdapter(adapter);
        adapter.setItems(MenuRepository.get().getAvailable());

        binding.buttonSearch.setOnClickListener(v -> runSearch());
    }

    private void runSearch() {
        String q = binding.inputSearch.getText() != null ? binding.inputSearch.getText().toString() : "";
        adapter.setItems(MenuRepository.get().search(q));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
