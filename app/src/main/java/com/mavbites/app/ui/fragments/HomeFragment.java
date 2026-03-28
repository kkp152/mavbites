package com.mavbites.app.ui.fragments;

import android.content.Intent;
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
import com.mavbites.app.databinding.FragmentHomeBinding;
import com.mavbites.app.ui.MenuBrowseActivity;
import com.mavbites.app.ui.adapters.MenuListAdapter;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private MenuListAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        adapter = new MenuListAdapter(item -> {
            CartRepository.get().addOrIncrement(item);
            Toast.makeText(requireContext(), "Added to cart", Toast.LENGTH_SHORT).show();
        });
        binding.recyclerHotPicks.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerHotPicks.setAdapter(adapter);
        adapter.setItems(MenuRepository.get().getDailyHotPicks(6));
        binding.buttonViewMenu.setOnClickListener(v -> startActivity(new Intent(requireContext(), MenuBrowseActivity.class)));
    }

    @Override
    public void onResume() {
        super.onResume();
        if (adapter != null) adapter.setItems(MenuRepository.get().getDailyHotPicks(6));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
