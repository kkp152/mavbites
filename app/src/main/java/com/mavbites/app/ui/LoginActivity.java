package com.mavbites.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.mavbites.app.data.SessionManager;
import com.mavbites.app.data.UserAccounts;
import com.mavbites.app.databinding.ActivityLoginBinding;
import com.mavbites.app.model.UserRole;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private SessionManager session;
    private UserAccounts accounts;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        session = new SessionManager(this);
        accounts = new UserAccounts(this);

        if (session.isLoggedIn()) {
            openPostLogin();
            finish();
            return;
        }

        binding.buttonLogin.setOnClickListener(v -> attemptLogin());
        binding.buttonRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void attemptLogin() {
        String email = text(binding.inputEmail);
        String password = text(binding.inputPassword);
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Enter email/phone and password.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (SessionManager.isAdminCredentials(email, password)) {
            session.login(email.trim(), "Admin", "", "", UserRole.ADMIN);
            openPostLogin();
            finish();
            return;
        }
        if (accounts.validate(email, password)) {
            String[] u = accounts.getUser(email);
            String name = u != null && u.length > 2 ? u[2] : "";
            String phone = u != null && u.length > 3 ? u[3] : "";
            String address = u != null && u.length > 4 ? u[4] : "";
            session.login(email.trim(), name, phone, address, UserRole.USER);
            openPostLogin();
            finish();
            return;
        }
        Toast.makeText(this, "Invalid credentials.", Toast.LENGTH_SHORT).show();
    }

    private void openPostLogin() {
        if (session.getRole() == UserRole.ADMIN) {
            startActivity(new Intent(this, AdminDashboardActivity.class));
        } else {
            startActivity(new Intent(this, UserHomeActivity.class));
        }
    }

    private static String text(com.google.android.material.textfield.TextInputEditText e) {
        return e.getText() != null ? e.getText().toString().trim() : "";
    }
}
