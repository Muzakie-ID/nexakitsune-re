package top.niunaijun.blackbox.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;

/* JADX INFO: loaded from: classes.dex */
public class StoragePermissionHelper {
    public static final int REQUEST_CODE_MANAGE_STORAGE = 1002;
    public static final int REQUEST_CODE_STORAGE_PERMISSION = 1001;
    private static final String TAG = "StoragePermissionHelper";

    public static String getPermissionRationale() {
        return Build.VERSION.SDK_INT >= 30 ? "This app needs access to all files to properly manage sandboxed applications. Please grant 'All files access' permission in the settings." : "This app needs storage permission to properly manage sandboxed applications. Please grant storage permission.";
    }

    public static boolean handleAllFilesAccessResult(int i4) {
        if (i4 != 1002 || Build.VERSION.SDK_INT < 30) {
            return false;
        }
        boolean zIsExternalStorageManager = Environment.isExternalStorageManager();
        if (zIsExternalStorageManager) {
            Slog.d(TAG, "All files access granted");
        } else {
            Slog.w(TAG, "All files access denied");
        }
        return zIsExternalStorageManager;
    }

    public static boolean handlePermissionResult(Activity activity, int i4, String[] strArr, int[] iArr) {
        if (i4 == 1001) {
            for (int i5 : iArr) {
                if (i5 == 0) {
                    Slog.d(TAG, "Storage permission granted");
                    return true;
                }
            }
            Slog.w(TAG, "Storage permission denied");
        }
        return false;
    }

    public static boolean hasAllFilesAccess() {
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        return true;
    }

    public static boolean hasFullFileAccess(Context context) {
        return hasAllFilesAccess() && hasStoragePermission(context);
    }

    public static boolean hasStoragePermission(Context context) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            return b0.e.a(context, "android.permission.READ_MEDIA_IMAGES") == 0 || b0.e.a(context, "android.permission.READ_MEDIA_VIDEO") == 0 || b0.e.a(context, "android.permission.READ_MEDIA_AUDIO") == 0;
        }
        if (i4 >= 30) {
            return Environment.isExternalStorageManager() || b0.e.a(context, "android.permission.READ_EXTERNAL_STORAGE") == 0;
        }
        return b0.e.a(context, "android.permission.READ_EXTERNAL_STORAGE") == 0 && b0.e.a(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public static void requestAllFilesAccess(Activity activity) {
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            return;
        }
        try {
            Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
            intent.setData(Uri.parse("package:" + activity.getPackageName()));
            activity.startActivityForResult(intent, REQUEST_CODE_MANAGE_STORAGE);
        } catch (Exception unused) {
            activity.startActivityForResult(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"), REQUEST_CODE_MANAGE_STORAGE);
        }
    }

    public static void requestAllFilesAccessForPackage(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                intent.setData(Uri.parse("package:" + str));
                activity.startActivityForResult(intent, REQUEST_CODE_MANAGE_STORAGE);
            } catch (Exception unused) {
                activity.startActivityForResult(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"), REQUEST_CODE_MANAGE_STORAGE);
            }
        }
    }

    public static void requestFullFileAccess(Activity activity) {
        if (!hasStoragePermission(activity)) {
            requestStoragePermission(activity);
        }
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            return;
        }
        requestAllFilesAccess(activity);
    }

    public static void requestStoragePermission(Activity activity) {
        if (Build.VERSION.SDK_INT >= 33) {
            a0.g.c(activity, new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"}, REQUEST_CODE_STORAGE_PERMISSION);
        } else {
            a0.g.c(activity, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, REQUEST_CODE_STORAGE_PERMISSION);
        }
    }

    public static boolean shouldShowStorageRationale(Activity activity) {
        return Build.VERSION.SDK_INT >= 33 ? a0.g.d(activity, "android.permission.READ_MEDIA_IMAGES") : a0.g.d(activity, "android.permission.READ_EXTERNAL_STORAGE");
    }
}
