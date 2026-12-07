package top.niunaijun.blackbox.core.system;

import a0.o;
import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.app.job.a;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class DaemonService extends Service {
    private static final String CHANNEL_DESCRIPTION = "Keeps BlackBox core services running";
    private static final String CHANNEL_ID = "blackbox_daemon_channel";
    private static final String CHANNEL_NAME = "BlackBox Daemon Service";
    private static final int NOTIFY_ID = BlackBoxCore.getHostPkg().hashCode();
    public static final String TAG = "DaemonService";

    public static class DaemonInnerService extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            Log.i(DaemonService.TAG, "DaemonInnerService -> onCreate");
            super.onCreate();
        }

        @Override // android.app.Service
        public void onDestroy() {
            Log.i(DaemonService.TAG, "DaemonInnerService -> onDestroy");
            super.onDestroy();
        }

        @Override // android.app.Service
        public int onStartCommand(Intent intent, int i4, int i5) {
            Log.i(DaemonService.TAG, "DaemonInnerService -> onStartCommand");
            try {
                NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(DaemonService.NOTIFY_ID);
                    Log.d(DaemonService.TAG, "Notification cancelled successfully");
                }
                stopSelf();
                return 2;
            } catch (Exception e4) {
                Log.e(DaemonService.TAG, "Error in DaemonInnerService: " + e4.getMessage(), e4);
                stopSelf();
                return 2;
            }
        }
    }

    private Notification createNotification() {
        try {
            o oVar = new o(this, CHANNEL_ID);
            oVar.f101e = "BlackBox Core".length() > 5120 ? "BlackBox Core".subSequence(0, 5120) : "BlackBox Core";
            oVar.f102f = "Core services are running".length() > 5120 ? "Core services are running".subSequence(0, 5120) : "Core services are running";
            Notification notification = oVar.f108l;
            notification.icon = R.drawable.ic_dialog_info;
            oVar.f103g = -1;
            notification.flags = (notification.flags | 2) & (-17);
            return oVar.a();
        } catch (Exception e4) {
            Log.e(TAG, "Failed to create notification: " + e4.getMessage(), e4);
            return null;
        }
    }

    private void createNotificationChannel() {
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                a.i();
                NotificationChannel notificationChannelV = a.v();
                notificationChannelV.setDescription("Keeps BlackBox core services running");
                notificationChannelV.setShowBadge(false);
                notificationChannelV.setSound(null, null);
                notificationChannelV.enableVibration(false);
                NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.createNotificationChannel(notificationChannelV);
                    Log.d(TAG, "Notification channel created successfully");
                }
            }
        } catch (Exception e4) {
            Log.e(TAG, "Failed to create notification channel: " + e4.getMessage(), e4);
        }
    }

    private boolean startForegroundService() {
        try {
            Notification notificationCreateNotification = createNotification();
            if (notificationCreateNotification == null) {
                Log.e(TAG, "Failed to create notification");
                return false;
            }
            startForeground(NOTIFY_ID, notificationCreateNotification);
            Log.d(TAG, "Foreground service started successfully");
            return true;
        } catch (Exception e4) {
            Log.e(TAG, "Failed to start foreground service: " + e4.getMessage(), e4);
            return false;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "DaemonService onCreate");
        if (BuildCompat.isOreo()) {
            createNotificationChannel();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.d(TAG, "DaemonService onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i4, int i5) {
        Log.d(TAG, "DaemonService onStartCommand");
        try {
            startService(new Intent(this, (Class<?>) DaemonInnerService.class));
            if (!BuildCompat.isOreo() || startForegroundService()) {
                Log.d(TAG, "DaemonService started successfully");
                return 1;
            }
            Log.w(TAG, "Failed to start foreground service, falling back to regular service");
            return 1;
        } catch (Exception e4) {
            Log.e(TAG, "Error starting DaemonService: " + e4.getMessage(), e4);
            return 1;
        }
    }
}
