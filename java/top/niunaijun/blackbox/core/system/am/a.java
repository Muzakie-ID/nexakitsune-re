package top.niunaijun.blackbox.core.system.am;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ Notification.Builder b(Context context) {
        return new Notification.Builder(context, "BlackBoxVPN");
    }

    public static /* synthetic */ NotificationChannel c() {
        return new NotificationChannel("BlackBoxVPN", "BlackBox VPN Service", 2);
    }

    public static /* bridge */ /* synthetic */ NotificationChannel d(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* synthetic */ NotificationChannel e(String str) {
        return new NotificationChannel(str, "black-box-app", 4);
    }

    public static /* bridge */ /* synthetic */ NotificationChannelGroup f(Object obj) {
        return (NotificationChannelGroup) obj;
    }
}
