package com.mavbites.app.ui;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.mavbites.app.ui.fragments.AdminMenuFragment;
import com.mavbites.app.ui.fragments.AdminOrdersFragment;

public class AdminPagerAdapter extends FragmentStateAdapter {

    public AdminPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return position == 0 ? new AdminMenuFragment() : new AdminOrdersFragment();
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
