package top.niunaijun.blackbox.core.system.permission;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.job.a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import androidx.lifecycle.x;
import b0.e;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.utils.ShellUtils;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public class XiaomiPermissionManager {
    private static final String POST_NOTIFICATIONS = "android.permission.POST_NOTIFICATIONS";
    private static final String TAG = "XiaomiPermissionManager";
    private static final String XIAOMI_AUTOSTART_PERMISSION = "miui.permission.USE_INTERNAL_GENERAL_API";
    private static final String XIAOMI_AUTOSTART_SETTINGS = "miui.intent.action.OP_AUTO_START";
    private static final String XIAOMI_BACKGROUND_RUNNING = "miui.permission.RUN_IN_BACKGROUND";
    private static final String XIAOMI_BATTERY_OPTIMIZATION = "miui.permission.OPTIMIZE_POWER";
    private static final String XIAOMI_BATTERY_SETTINGS = "miui.intent.action.POWER_HIDE_MODE_APP_LIST";
    private static final String XIAOMI_NOTIFICATION_PERMISSION = "miui.permission.POST_NOTIFICATIONS";
    private static final String XIAOMI_NOTIFICATION_SETTINGS = "miui.intent.action.NOTIFICATION_SETTINGS";
    private static final XiaomiPermissionManager sInstance = new XiaomiPermissionManager();

    private XiaomiPermissionManager() {
    }

    private void createNotificationChannels() {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        NotificationManager notificationManager = (NotificationManager) BlackBoxCore.getContext().getSystemService("notification");
        if (notificationManager == null) {
            Slog.w(TAG, "NotificationManager not available");
            return;
        }
        try {
            a.i();
            NotificationChannel notificationChannelC = a.c();
            notificationChannelC.setDescription("Core BlackBox functionality notifications");
            notificationChannelC.enableLights(true);
            notificationChannelC.enableVibration(true);
            notificationChannelC.setShowBadge(true);
            notificationManager.createNotificationChannel(notificationChannelC);
            Slog.d(TAG, "Created main notification channel");
            a.i();
            NotificationChannel notificationChannelR = a.r();
            notificationChannelR.setDescription("Background service notifications");
            notificationChannelR.enableLights(false);
            notificationChannelR.enableVibration(false);
            notificationChannelR.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannelR);
            Slog.d(TAG, "Created background notification channel");
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Failed to create notification channels: "), TAG);
        }
    }

    private void disableBatteryOptimization() {
        Context context = BlackBoxCore.getContext();
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager == null) {
                return;
            }
            String packageName = context.getPackageName();
            if (powerManager.isIgnoringBatteryOptimizations(packageName)) {
                Slog.d(TAG, "App is already ignoring battery optimizations");
            } else {
                Slog.d(TAG, "App is not ignoring battery optimizations, attempting to disable");
                try {
                    PowerManager.class.getMethod("setIgnoreBatteryOptimizations", String.class, Boolean.TYPE).invoke(powerManager, packageName, Boolean.TRUE);
                    Slog.d(TAG, "Successfully disabled battery optimization through reflection");
                } catch (Exception e4) {
                    Slog.w(TAG, "Failed to disable battery optimization through reflection: " + e4.getMessage());
                }
            }
        } catch (Exception e5) {
            x.p(e5, new StringBuilder("Error checking battery optimization: "), TAG);
        }
    }

    public static XiaomiPermissionManager get() {
        return sInstance;
    }

    private void grantPermissionThroughReflection(String str) {
        try {
            Context context = BlackBoxCore.getContext();
            PackageManager.class.getMethod("grantRuntimePermission", String.class, String.class, Integer.TYPE).invoke(context.getPackageManager(), context.getPackageName(), str, Integer.valueOf(Process.myUserHandle().hashCode()));
            Slog.d(TAG, "Successfully granted permission: " + str);
        } catch (Exception e4) {
            x.p(e4, x.i("Failed to grant permission ", str, " through reflection: "), TAG);
        }
    }

    public boolean areAllPermissionsGranted() {
        boolean zIsNotificationPermissionGranted = isNotificationPermissionGranted();
        boolean zIsXiaomiBackgroundPermissionGranted = isXiaomiBackgroundPermissionGranted();
        Slog.d(TAG, "Permission status - Notification: " + zIsNotificationPermissionGranted + ", Xiaomi: " + zIsXiaomiBackgroundPermissionGranted);
        return zIsNotificationPermissionGranted && zIsXiaomiBackgroundPermissionGranted;
    }

    public String getPermissionStatusSummary() {
        StringBuilder sb = new StringBuilder("Permission Status Summary:\n");
        if (Build.VERSION.SDK_INT >= 33) {
            sb.append("• POST_NOTIFICATIONS: ");
            sb.append(isNotificationPermissionGranted() ? "GRANTED" : "DENIED");
            sb.append(ShellUtils.COMMAND_LINE_END);
        } else {
            sb.append("• POST_NOTIFICATIONS: NOT_REQUIRED (Android < 12)\n");
        }
        if (isXiaomiDevice()) {
            sb.append("• Xiaomi Autostart: ");
            sb.append(isXiaomiBackgroundPermissionGranted() ? "GRANTED" : "DENIED");
            sb.append("\n• Xiaomi Battery Optimization: ");
            sb.append(isXiaomiBackgroundPermissionGranted() ? "DISABLED" : "ENABLED");
            sb.append("\n• Xiaomi Background Running: ");
            sb.append(isXiaomiBackgroundPermissionGranted() ? "ALLOWED" : "RESTRICTED");
            sb.append(ShellUtils.COMMAND_LINE_END);
        } else {
            sb.append("• Xiaomi Permissions: NOT_APPLICABLE\n");
        }
        return sb.toString();
    }

    public void grantAllRequiredPermissions() {
        Slog.d(TAG, "Granting all required permissions for optimal functionality");
        grantNotificationPermission();
        grantXiaomiBackgroundPermissions();
        createNotificationChannels();
        Slog.d(TAG, "Permission grant process completed");
    }

    public void grantNotificationPermission() {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 33) {
            Slog.d(TAG, "Notification permission not required on Android " + i4);
        } else {
            if (isNotificationPermissionGranted()) {
                Slog.d(TAG, "Notification permission already granted");
                return;
            }
            Slog.d(TAG, "Attempting to grant notification permission automatically");
            try {
                grantPermissionThroughReflection(POST_NOTIFICATIONS);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Failed to grant notification permission automatically: "), TAG);
            }
        }
    }

    public void grantXiaomiBackgroundPermissions() {
        if (!isXiaomiDevice()) {
            Slog.d(TAG, "Not a Xiaomi device, skipping background permission grant");
            return;
        }
        if (isXiaomiBackgroundPermissionGranted()) {
            Slog.d(TAG, "Xiaomi background permissions already granted");
            return;
        }
        Slog.d(TAG, "Attempting to grant Xiaomi background permissions automatically");
        try {
            grantPermissionThroughReflection(XIAOMI_AUTOSTART_PERMISSION);
            grantPermissionThroughReflection(XIAOMI_BATTERY_OPTIMIZATION);
            grantPermissionThroughReflection(XIAOMI_BACKGROUND_RUNNING);
            grantPermissionThroughReflection(XIAOMI_NOTIFICATION_PERMISSION);
            disableBatteryOptimization();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to grant Xiaomi background permissions automatically: "), TAG);
        }
    }

    public boolean isNotificationPermissionGranted() {
        return Build.VERSION.SDK_INT < 33 || e.a(BlackBoxCore.getContext(), POST_NOTIFICATIONS) == 0;
    }

    public boolean isXiaomiBackgroundPermissionGranted() {
        if (!isXiaomiDevice()) {
            return true;
        }
        Context context = BlackBoxCore.getContext();
        try {
            if (e.a(context, XIAOMI_AUTOSTART_PERMISSION) != 0) {
                Slog.d(TAG, "Xiaomi autostart permission not granted");
                return false;
            }
            if (e.a(context, XIAOMI_BATTERY_OPTIMIZATION) != 0) {
                Slog.d(TAG, "Xiaomi battery optimization permission not granted");
                return false;
            }
            if (e.a(context, XIAOMI_BACKGROUND_RUNNING) != 0) {
                Slog.d(TAG, "Xiaomi background running permission not granted");
                return false;
            }
            if (e.a(context, XIAOMI_NOTIFICATION_PERMISSION) == 0) {
                return true;
            }
            Slog.d(TAG, "Xiaomi notification permission not granted");
            return false;
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error checking Xiaomi permissions: "), TAG);
            return false;
        }
    }

    public boolean isXiaomiDevice() {
        return BuildCompat.isMIUI() || Build.MANUFACTURER.toLowerCase().contains("xiaomi") || Build.BRAND.toLowerCase().contains("xiaomi") || Build.DISPLAY.toLowerCase().contains("hyperos");
    }

    public void openNotificationSettings() {
        Context context = BlackBoxCore.getContext();
        try {
            Intent intent = new Intent();
            if (Build.VERSION.SDK_INT >= 26) {
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            } else {
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            }
            intent.setFlags(268435456);
            context.startActivity(intent);
            Slog.d(TAG, "Opened notification settings");
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Failed to open notification settings: "), TAG);
        }
    }

    public void openXiaomiPermissionSettings() {
        if (!isXiaomiDevice()) {
            Slog.w(TAG, "Not a Xiaomi device, cannot open Xiaomi settings");
            return;
        }
        Context context = BlackBoxCore.getContext();
        try {
            Intent intent = new Intent(XIAOMI_AUTOSTART_SETTINGS);
            intent.setFlags(268435456);
            context.startActivity(intent);
            Slog.d(TAG, "Opened Xiaomi autostart settings");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to open Xiaomi autostart settings: "), TAG);
            try {
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.fromParts("package", context.getPackageName(), null));
                intent2.setFlags(268435456);
                context.startActivity(intent2);
                Slog.d(TAG, "Opened general app settings as fallback");
            } catch (Exception e5) {
                x.l(e5, new StringBuilder("Failed to open any settings: "), TAG);
            }
        }
    }
}
