package com.cineflow.app.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.cineflow.app.models.User;
import com.google.gson.Gson;

public class SessionManager {
    private static final String PREF_NAME = "CineflowPrefs";
    private static final String KEY_USER = "user";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    
    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Gson gson;
    
    public SessionManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
        gson = new Gson();
    }
    
    public void saveUser(User user) {
        String json = gson.toJson(user);
        editor.putString(KEY_USER, json);
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.apply();
    }
    
    public User getUser() {
        String json = pref.getString(KEY_USER, null);
        if (json != null) {
            return gson.fromJson(json, User.class);
        }
        return null;
    }
    
    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }
    
    public void logout() {
        editor.clear();
        editor.apply();
    }
}