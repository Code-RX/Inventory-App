package com.example.scoutsinventoryapp.utils;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.scoutsinventoryapp.model.User;

public class UserSession {
    private static final String PREF_NAME = "UserSession";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_NAME = "name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_ROLE = "role";
    private static final String KEY_NOTIFICATIONS_ENABLED = "notifications_enabled";
    private final SharedPreferences sharedPrefs;

    public UserSession(Context context) {
        sharedPrefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void createSession(User user) {
        SharedPreferences.Editor editor = sharedPrefs.edit();
        editor.putString(KEY_USERNAME, user.getUsername());
        editor.putString(KEY_NAME, user.getFirstName() + " " + user.getLastName());
        editor.putString(KEY_EMAIL, user.getEmail());
        editor.putString(KEY_ROLE, user.getRole());
        if (!sharedPrefs.contains(KEY_NOTIFICATIONS_ENABLED)) {
            editor.putBoolean(KEY_NOTIFICATIONS_ENABLED, false);
        }
        editor.apply();
    }

    public String getUsername() { return sharedPrefs.getString(KEY_USERNAME, null); }

    public String getRole() { return sharedPrefs.getString(KEY_ROLE, null); }

    public boolean isNotificationsEnabled() {
        return sharedPrefs.getBoolean(KEY_NOTIFICATIONS_ENABLED, true);
    }

    public void setNotificationsEnabled(boolean enabled) {
        sharedPrefs.edit().putBoolean(KEY_NOTIFICATIONS_ENABLED, enabled).apply();
    }

    public void logout() {
    sharedPrefs.edit()
            .remove(KEY_USERNAME)
            .remove(KEY_NAME)
            .remove(KEY_EMAIL)
            .remove(KEY_ROLE)
            .apply(); // Notification setting is not removed here.
}

}
