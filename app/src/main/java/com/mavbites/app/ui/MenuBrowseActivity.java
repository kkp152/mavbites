package com.mavbites.app.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.mavbites.app.data.CartRepository;
import com.mavbites.app.data.MenuRepository;
import com.mavbites.app.databinding.ActivityMenuBrowseBinding;
import com.mavbites.app.ui.adapters.MenuListAdapter;

public class MenuBrowseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMenuBrowseBinding b = ActivityMenuBrowseBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        b.toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());
        MenuListAdapter adapter = new MenuListAdapter(item -> {
            CartRepository.get().addOrIncrement(item);
            Toast.makeText(this, "Added to cart", Toast.LENGTH_SHORT).show();
        });
        b.recyclerMenu.setLayoutManager(new LinearLayoutManager(this));
        b.recyclerMenu.setAdapter(adapter);
        adapter.setItems(MenuRepository.get().getAvailable());
    }
}
