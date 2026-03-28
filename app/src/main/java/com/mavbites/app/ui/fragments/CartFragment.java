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
import com.mavbites.app.databinding.FragmentCartBinding;
import com.mavbites.app.ui.CheckoutDetailsActivity;
import com.mavbites.app.ui.adapters.CartAdapter;

import java.util.Locale;

public class CartFragment extends Fragment {

    private FragmentCartBinding binding;
    private CartAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentCartBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        adapter = new CartAdapter(line -> {
            CartRepository.get().removeLine(line.getItem());
            refresh();
        });
        binding.recyclerCart.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerCart.setAdapter(adapter);
        binding.buttonProceed.setOnClickListener(v -> {
            if (CartRepository.get().isEmpty()) {
                Toast.makeText(requireContext(), com.mavbites.app.R.string.empty_cart, Toast.LENGTH_SHORT).show();
                return;
            }
            startActivity(new Intent(requireContext(), CheckoutDetailsActivity.class));
        });
        refresh();
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        if (binding == null) return;
        boolean empty = CartRepository.get().isEmpty();
        binding.textEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
        binding.recyclerCart.setVisibility(empty ? View.GONE : View.VISIBLE);
        binding.buttonProceed.setEnabled(!empty);
        adapter.setLines(CartRepository.get().getLines());
        binding.textSubtotal.setText(String.format(Locale.US, "Subtotal: $%.2f", CartRepository.get().subtotal()));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
