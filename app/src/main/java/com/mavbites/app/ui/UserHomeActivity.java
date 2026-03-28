package com.mavbites.app.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.mavbites.app.R;
import com.mavbites.app.data.NotificationRepository;
import com.mavbites.app.data.SessionManager;
import com.mavbites.app.databinding.ActivityUserHomeBinding;
import com.mavbites.app.model.AppNotification;
import com.mavbites.app.model.UserRole;
import com.mavbites.app.ui.fragments.CartFragment;
import com.mavbites.app.ui.fragments.HistoryFragment;
import com.mavbites.app.ui.fragments.HomeFragment;
import com.mavbites.app.ui.fragments.ProfileFragment;
import com.mavbites.app.ui.fragments.SearchFragment;

import java.util.List;

public class UserHomeActivity extends AppCompatActivity {

    private ActivityUserHomeBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityUserHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        SessionManager session = new SessionManager(this);
        if (!session.isLoggedIn() || session.getRole() != UserRole.USER) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        binding.toolbar.inflateMenu(R.menu.menu_user_home);
        binding.toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_alerts) {
                showAlerts();
                return true;
            }
            return false;
        });

        binding.bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                showFragment(new HomeFragment());
                binding.toolbar.setTitle(R.string.app_name);
                return true;
            }
            if (id == R.id.nav_search) {
                showFragment(new SearchFragment());
                binding.toolbar.setTitle(R.string.search);
                return true;
            }
            if (id == R.id.nav_cart) {
                showFragment(new CartFragment());
                binding.toolbar.setTitle(R.string.cart);
                return true;
            }
            if (id == R.id.nav_history) {
                showFragment(new HistoryFragment());
                binding.toolbar.setTitle(R.string.history);
                return true;
            }
            if (id == R.id.nav_profile) {
                showFragment(new ProfileFragment());
                binding.toolbar.setTitle(R.string.profile);
                return true;
            }
            return false;
        });

        if (savedInstanceState == null) {
            binding.bottomNav.setSelectedItemId(R.id.nav_home);
            showFragment(new HomeFragment());
        }
    }

    private void showFragment(Fragment f) {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, f).commit();
    }

    private void showAlerts() {
        List<AppNotification> list = NotificationRepository.get().all();
        if (list.isEmpty()) {
            new AlertDialog.Builder(this).setTitle(R.string.alerts).setMessage("No alerts yet.").setPositiveButton(R.string.ok, null).show();
            return;
        }
        String[] lines = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            AppNotification n = list.get(i);
            lines[i] = n.getTitle() + "\n" + n.getMessage();
        }
        new AlertDialog.Builder(this).setTitle(R.string.alerts).setItems(lines, null).setPositiveButton(R.string.ok, null).show();
    }
}
