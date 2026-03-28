package com.mavbites.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.mavbites.app.R;
import com.mavbites.app.data.CartRepository;
import com.mavbites.app.data.OrderRepository;
import com.mavbites.app.data.SessionManager;
import com.mavbites.app.data.UserAccounts;
import com.mavbites.app.databinding.ActivityCheckoutDetailsBinding;
import com.mavbites.app.model.CartLine;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CheckoutDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCheckoutDetailsBinding b = ActivityCheckoutDetailsBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        if (CartRepository.get().isEmpty()) {
            Toast.makeText(this, R.string.empty_cart, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        SessionManager session = new SessionManager(this);
        b.inputName.setText(session.getName());
        b.inputAddress.setText(session.getAddress());
        b.inputPhone.setText(session.getPhone());

        double total = CartRepository.get().subtotal();
        b.textTotal.setText(String.format(Locale.US, "%s: $%.2f", getString(R.string.total_amount), total));

        ArrayAdapter<CharSequence> payAdapter = ArrayAdapter.createFromResource(this,
                R.array.payment_methods, android.R.layout.simple_spinner_item);
        payAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        b.spinnerPayment.setAdapter(payAdapter);

        b.buttonPlaceOrder.setOnClickListener(v -> {
            String name = text(b.inputName);
            String address = text(b.inputAddress);
            String phone = text(b.inputPhone);
            if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please fill name, address, and phone.", Toast.LENGTH_SHORT).show();
                return;
            }
            session.updateProfile(name, phone, address);
            new UserAccounts(this).updateAccountFields(session.getEmail(), name, phone, address);

            List<CartLine> copy = new ArrayList<>(CartRepository.get().getLines());
            String oid = OrderRepository.get().placeOrder(session.getEmail(), copy).getId();
            CartRepository.get().clear();

            Intent i = new Intent(this, OrderConfirmationActivity.class);
            i.putExtra(OrderConfirmationActivity.EXTRA_ORDER_ID, oid);
            startActivity(i);
            finish();
        });
    }

    private static String text(com.google.android.material.textfield.TextInputEditText e) {
        return e.getText() != null ? e.getText().toString().trim() : "";
    }
}
