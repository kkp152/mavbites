package com.mavbites.app.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.mavbites.app.model.UserRole;

public class SessionManager {
    private static final String PREFS = "mavbites_session";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_NAME = "name";
    private static final String KEY_PHONE = "phone";
    private static final String KEY_ADDRESS = "address";
    private static final String KEY_ROLE = "role";
    private static final String KEY_LOGGED_IN = "logged_in";

    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public void login(String email, String name, String phone, String address, UserRole role) {
        prefs.edit()
                .putBoolean(KEY_LOGGED_IN, true)
                .putString(KEY_EMAIL, email)
                .putString(KEY_NAME, name)
                .putString(KEY_PHONE, phone)
                .putString(KEY_ADDRESS, address == null ? "" : address)
                .putString(KEY_ROLE, role.name())
                .apply();
    }

    public void logout() {
        prefs.edit().clear().apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_LOGGED_IN, false);
    }

    public String getEmail() {
        return prefs.getString(KEY_EMAIL, "");
    }

    public String getName() {
        return prefs.getString(KEY_NAME, "");
    }

    public String getPhone() {
        return prefs.getString(KEY_PHONE, "");
    }

    public String getAddress() {
        return prefs.getString(KEY_ADDRESS, "");
    }

    public void updateProfile(String name, String phone, String address) {
        prefs.edit()
                .putString(KEY_NAME, name)
                .putString(KEY_PHONE, phone)
                .putString(KEY_ADDRESS, address == null ? "" : address)
                .apply();
    }

    public UserRole getRole() {
        String r = prefs.getString(KEY_ROLE, UserRole.USER.name());
        try {
            return UserRole.valueOf(r);
        } catch (IllegalArgumentException e) {
            return UserRole.USER;
        }
    }

    public static boolean isAdminCredentials(String email, String password) {
        return "admin@mavbites.com".equalsIgnoreCase(email != null ? email.trim() : "")
                && "admin123".equals(password);
    }
}
