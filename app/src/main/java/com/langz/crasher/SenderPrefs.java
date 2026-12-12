package com.langz.crasher;

import android.content.Context;
import android.content.SharedPreferences;

public class SenderPrefs {
    private static final String PREF_NAME = "langz_prefs";
    private static final String KEY_MODE = "mode";
    private static final String KEY_OWNER = "is_owner";
    private static final String KEY_USER = "username";

    public static final String OWNER_USER = "langz";
    public static final String OWNER_PASS = "LANGZ7";
    public static final String USER_USER = "user";
    public static final String USER_PASS = "user123";

    public static final String MODE_GLOBAL = "global";
    public static final String MODE_PRIVATE = "private";

    private SharedPreferences prefs;

    public SenderPrefs(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void setMode(String mode) { prefs.edit().putString(KEY_MODE, mode).apply(); }
    public String getMode() { return prefs.getString(KEY_MODE, MODE_PRIVATE); }
    public void setOwner(boolean isOwner) { prefs.edit().putBoolean(KEY_OWNER, isOwner).apply(); }
    public boolean isOwner() { return prefs.getBoolean(KEY_OWNER, false); }
    public void setUsername(String username) { prefs.edit().putString(KEY_USER, username).apply(); }
    public String getUsername() { return prefs.getString(KEY_USER, ""); }
    public void clear() { prefs.edit().clear().apply(); }
}
