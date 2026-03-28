package com.mavbites.app.ui;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.mavbites.app.databinding.ActivityOrderConfirmationBinding;

public class OrderConfirmationActivity extends AppCompatActivity {

    public static final String EXTRA_ORDER_ID = "order_id";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityOrderConfirmationBinding b = ActivityOrderConfirmationBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        String id = getIntent().getStringExtra(EXTRA_ORDER_ID);
        if (id != null) b.textOrderId.setText("Order #" + id);
        b.buttonOk.setOnClickListener(v -> finish());
    }
}
