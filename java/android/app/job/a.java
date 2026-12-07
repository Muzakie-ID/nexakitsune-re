package android.app.job;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ Notification.Builder b(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    public static /* synthetic */ NotificationChannel c() {
        return new NotificationChannel("blackbox_main", "BlackBox Core", 4);
    }

    public static /* synthetic */ NotificationChannel d(String str) {
        return new NotificationChannel(str, "blackbox_core", 4);
    }

    public static /* bridge */ /* synthetic */ JobWorkItem e(Object obj) {
        return (JobWorkItem) obj;
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ NotificationChannel r() {
        return new NotificationChannel("blackbox_background", "BlackBox Background", 2);
    }

    public static /* synthetic */ NotificationChannel v() {
        return new NotificationChannel("blackbox_daemon_channel", "BlackBox Daemon Service", 2);
    }
}
