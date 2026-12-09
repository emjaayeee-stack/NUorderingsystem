package com.degalicia.nuorderingsystem;

import android.content.Context;
import android.content.SharedPreferences;

public class UserSessionManager {
    private static final String PREF_NAME = "nu_ordering_user_prefs";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_FULL_NAME = "full_name";
    private static final String KEY_ADDRESS = "address";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_CONTACT = "contact";
    private static final String KEY_PASSWORD = "password";

    private final SharedPreferences prefs;

    public UserSessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveUser(UserRegistrationData user) {
        prefs.edit()
                .putString(KEY_USERNAME, user.getUsername())
                .putString(KEY_FULL_NAME, user.getFullName())
                .putString(KEY_ADDRESS, user.getAddress())
                .putString(KEY_EMAIL, user.getEmail())
                .putString(KEY_CONTACT, user.getContactNumber())
                .putString(KEY_PASSWORD, user.getPassword())
                .apply();
    }

    public UserRegistrationData getSavedUser() {
        String username = prefs.getString(KEY_USERNAME, null);
        String password = prefs.getString(KEY_PASSWORD, null);
        if (username == null || password == null) {
            return null;
        }
        return new UserRegistrationData(
                username,
                prefs.getString(KEY_FULL_NAME, ""),
                prefs.getString(KEY_ADDRESS, ""),
                prefs.getString(KEY_EMAIL, ""),
                prefs.getString(KEY_CONTACT, ""),
                password
        );
    }
}