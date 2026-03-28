package com.mavbites.app.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabLayoutMediator;

import com.mavbites.app.R;
import com.mavbites.app.data.SessionManager;
import com.mavbites.app.databinding.ActivityAdminDashboardBinding;
import com.mavbites.app.model.UserRole;

public class AdminDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAdminDashboardBinding b = ActivityAdminDashboardBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        SessionManager session = new SessionManager(this);
        if (!session.isLoggedIn() || session.getRole() != UserRole.ADMIN) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        b.toolbar.inflateMenu(R.menu.menu_admin);
        b.toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_logout) {
                session.logout();
                Intent i = new Intent(this, LoginActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
                finish();
                return true;
            }
            return false;
        });

        b.viewPager.setAdapter(new AdminPagerAdapter(this));
        new TabLayoutMediator(b.tabLayout, b.viewPager, (tab, position) -> {
            if (position == 0) tab.setText(R.string.admin_menu_tab);
            else tab.setText(R.string.admin_orders_tab);
        }).attach();
    }
}
