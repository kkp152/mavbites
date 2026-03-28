package com.mavbites.app.data;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.List;

/**
 * Local account store (Iteration 2). Replace with Firebase/MySQL for production.
 */
public class UserAccounts {
    private static final String PREFS = "mavbites_accounts";
    private static final String KEY_RECORDS = "records";
    private static final String SEP = ";;";
    private static final String F = "|";

    private final SharedPreferences prefs;

    public UserAccounts(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public boolean emailExists(String email) {
        String e = normalize(email);
        for (String[] row : readAll()) {
            if (e.equals(row[0])) return true;
        }
        return false;
    }

    public boolean register(String email, String password, String name, String phone) {
        if (emailExists(email)) return false;
        String row = encodeRow(normalize(email), password, name, phone == null ? "" : phone, "");
        String cur = prefs.getString(KEY_RECORDS, "");
        prefs.edit().putString(KEY_RECORDS, cur.isEmpty() ? row : cur + SEP + row).apply();
        return true;
    }

    public boolean validate(String email, String password) {
        String e = normalize(email);
        for (String[] row : readAll()) {
            if (e.equals(row[0]) && password != null && password.equals(row[1])) return true;
        }
        return false;
    }

    public String[] getUser(String email) {
        String e = normalize(email);
        for (String[] row : readAll()) {
            if (e.equals(row[0])) return row;
        }
        return null;
    }

    private List<String[]> readAll() {
        List<String[]> out = new ArrayList<>();
        String raw = prefs.getString(KEY_RECORDS, "");
        if (raw.isEmpty()) return out;
        for (String piece : raw.split(SEP)) {
            String[] row = decodeRow(piece);
            if (row != null) out.add(row);
        }
        return out;
    }

    public void updateAccountFields(String email, String name, String phone, String address) {
        List<String[]> all = new ArrayList<>();
        String e = normalize(email);
        String raw = prefs.getString(KEY_RECORDS, "");
        if (!raw.isEmpty()) {
            for (String piece : raw.split(SEP)) {
                String[] row = decodeRow(piece);
                if (row == null) continue;
                if (e.equals(row[0])) {
                    row[2] = name == null ? row[2] : name.replace(F, " ");
                    row[3] = phone == null ? row[3] : phone.replace(F, " ");
                    row[4] = address == null ? row[4] : address.replace(F, " ");
                }
                all.add(row);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < all.size(); i++) {
            if (i > 0) sb.append(SEP);
            sb.append(encodeRow(all.get(i)[0], all.get(i)[1], all.get(i)[2], all.get(i)[3], all.get(i)[4]));
        }
        prefs.edit().putString(KEY_RECORDS, sb.toString()).apply();
    }

    private static String encodeRow(String email, String pass, String name, String phone, String address) {
        String a = address == null ? "" : address;
        return email + F + pass + F + name.replace(F, " ") + F + phone.replace(F, " ") + F + a.replace(F, " ");
    }

    private static String[] decodeRow(String piece) {
        String[] p = piece.split("\\|", -1);
        if (p.length < 4) return null;
        if (p.length == 4) return new String[]{p[0], p[1], p[2], p[3], ""};
        return new String[]{p[0], p[1], p[2], p[3], p[4]};
    }

    private static String normalize(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }
}
