package com.mavbites.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.mavbites.app.data.NotificationRepository;
import com.mavbites.app.data.SessionManager;
import com.mavbites.app.data.UserAccounts;
import com.mavbites.app.databinding.ActivityRegisterBinding;
import com.mavbites.app.model.UserRole;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityRegisterBinding b = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        UserAccounts accounts = new UserAccounts(this);
        SessionManager session = new SessionManager(this);

        b.buttonCreate.setOnClickListener(v -> {
            String name = text(b.inputName);
            String email = text(b.inputEmail);
            String phone = text(b.inputPhone);
            String password = text(b.inputPassword);
            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Name, email/phone, and password are required.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (accounts.emailExists(email)) {
                Toast.makeText(this, "An account with this email already exists.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!accounts.register(email, password, name, phone)) {
                Toast.makeText(this, "Could not create account.", Toast.LENGTH_SHORT).show();
                return;
            }
            session.login(email.trim(), name, phone, "", UserRole.USER);
            NotificationRepository.get().addWelcome(session.getEmail());
            Toast.makeText(this, "Account created.", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, UserHomeActivity.class));
            finish();
        });

        b.buttonBackLogin.setOnClickListener(v -> finish());
    }

    private static String text(com.google.android.material.textfield.TextInputEditText e) {
        return e.getText() != null ? e.getText().toString().trim() : "";
    }
}
