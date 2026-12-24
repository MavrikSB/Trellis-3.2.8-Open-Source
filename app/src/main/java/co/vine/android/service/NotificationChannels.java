package co.vine.android.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import co.vine.android.R;

public final class NotificationChannels {
    public static final String ACTIVITY = "vine_activity";
    public static final String UPDATES = "vine_updates";

    private NotificationChannels() {
    }

    public static void ensure(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        try {
            NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            if (manager == null) {
                return;
            }
            manager.createNotificationChannel(new NotificationChannel(ACTIVITY, context.getString(R.string.notif_channel_activity), NotificationManager.IMPORTANCE_DEFAULT));
            manager.createNotificationChannel(new NotificationChannel(UPDATES, context.getString(R.string.updates_title), NotificationManager.IMPORTANCE_DEFAULT));
        } catch (Exception ignored) {
        }
    }
}
