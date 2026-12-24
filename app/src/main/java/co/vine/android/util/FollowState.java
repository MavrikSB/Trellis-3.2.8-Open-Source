package co.vine.android.util;

import android.content.Context;
import android.content.SharedPreferences;

public final class FollowState {
    private static final String PREFS = "vine_notification_follow_state";
    private static final String KEY_PREFIX = "following_";

    private FollowState() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static void set(Context context, long userId, boolean following) {
        if (context == null || userId <= 0) {
            return;
        }
        prefs(context).edit().putBoolean(KEY_PREFIX + userId, following).apply();
    }

    public static void clear(Context context) {
        if (context != null) {
            prefs(context).edit().clear().apply();
        }
    }

    public static Boolean get(Context context, long userId) {
        if (context == null || userId <= 0) {
            return null;
        }
        SharedPreferences prefs = prefs(context);
        String key = KEY_PREFIX + userId;
        return prefs.contains(key) ? Boolean.valueOf(prefs.getBoolean(key, false)) : null;
    }
}
