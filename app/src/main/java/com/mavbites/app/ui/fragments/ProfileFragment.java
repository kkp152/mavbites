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

import com.mavbites.app.data.SessionManager;
import com.mavbites.app.data.UserAccounts;
import com.mavbites.app.databinding.FragmentProfileBinding;
import com.mavbites.app.ui.LoginActivity;

public class ProfileFragment extends Fragment {

    private FragmentProfileBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        SessionManager session = new SessionManager(requireContext());
        binding.inputName.setText(session.getName());
        binding.inputPhone.setText(session.getPhone());
        binding.inputEmail.setText(session.getEmail());
        binding.inputAddress.setText(session.getAddress());

        binding.buttonSave.setOnClickListener(v -> {
            String name = text(binding.inputName);
            String phone = text(binding.inputPhone);
            String address = text(binding.inputAddress);
            session.updateProfile(name, phone, address);
            new UserAccounts(requireContext()).updateAccountFields(session.getEmail(), name, phone, address);
            Toast.makeText(requireContext(), "Profile saved.", Toast.LENGTH_SHORT).show();
        });

        binding.buttonLogout.setOnClickListener(v -> {
            session.logout();
            Intent i = new Intent(requireContext(), LoginActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            requireActivity().finish();
        });
    }

    private static String text(com.google.android.material.textfield.TextInputEditText e) {
        return e.getText() != null ? e.getText().toString().trim() : "";
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
