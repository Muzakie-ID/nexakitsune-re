package top.niunaijun.blackbox.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public class UIDSpoofingHelper {
    private static final String TAG = "UIDSpoofingHelper";

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int getBestUIDForOperation(String str, String str2) {
        byte b4;
        try {
            switch (str.hashCode()) {
                case -2109357178:
                    if (!str.equals("job_enqueue")) {
                        b4 = -1;
                    } else {
                        b4 = 1;
                    }
                    break;
                case -1315792640:
                    if (!str.equals("settings_access")) {
                        b4 = -1;
                    } else {
                        b4 = 3;
                    }
                    break;
                case -782042377:
                    if (!str.equals("content_provider")) {
                        b4 = -1;
                    } else {
                        b4 = 2;
                    }
                    break;
                case 513871065:
                    if (!str.equals("job_schedule")) {
                        b4 = -1;
                    } else {
                        b4 = 0;
                    }
                    break;
                case 718857390:
                    if (!str.equals("package_operation")) {
                        b4 = -1;
                    } else {
                        b4 = 4;
                    }
                    break;
                default:
                    b4 = -1;
                    break;
            }
            if (b4 == 0 || b4 == 1) {
                return getJobSchedulingUID(str2);
            }
            if (b4 == 2 || b4 == 3) {
                return getSystemUID();
            }
            if (b4 == 4) {
                return getPackageUID(str2);
            }
            int packageUID = getPackageUID(str2);
            return packageUID > 0 ? packageUID : getSystemUID();
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to get best UID for operation " + str + ", using system UID", e4);
            return getSystemUID();
        }
    }

    public static int getJobSchedulingUID(String str) {
        try {
            int packageUID = getPackageUID(str);
            if (packageUID <= 0) {
                Slog.w(TAG, "Using system UID for job scheduling as fallback");
                return getSystemUID();
            }
            Slog.d(TAG, "Using package UID for job scheduling: " + packageUID);
            return packageUID;
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to get job scheduling UID, using system UID", e4);
            return getSystemUID();
        }
    }

    public static int getPackageUID(String str) {
        PackageManager packageManager;
        int packageUid;
        try {
            Context context = BlackBoxCore.getContext();
            if (context == null || (packageManager = context.getPackageManager()) == null || (packageUid = packageManager.getPackageUid(str, 0)) <= 0) {
                Slog.w(TAG, "Package UID not found for " + str + ", using system UID");
                return getSystemUID();
            }
            Slog.d(TAG, "Found real UID for package " + str + ": " + packageUid);
            return packageUid;
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to get package UID for " + str + ", using system UID", e4);
            return getSystemUID();
        }
    }

    public static int getSystemUID() {
        return 1000;
    }

    public static void logUIDInfo(String str, String str2) {
        try {
            Slog.d(TAG, String.format("UID Info - Operation: %s, Package: %s, Current: %d, Best: %d, NeedsSpoofing: %s", str, str2, Integer.valueOf(Process.myUid()), Integer.valueOf(getBestUIDForOperation(str, str2)), Boolean.valueOf(needsUIDSpoofing(str, str2))));
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to log UID info", e4);
        }
    }

    public static boolean needsUIDSpoofing(String str, String str2) {
        try {
            int iMyUid = Process.myUid();
            int packageUID = getPackageUID(str2);
            boolean z3 = iMyUid != packageUID;
            Slog.d(TAG, "UID spoofing check: current=" + iMyUid + ", target=" + packageUID + ", needsSpoofing=" + z3);
            return z3;
        } catch (Exception e4) {
            Slog.w(TAG, "Failed to check UID spoofing need, assuming yes", e4);
            return true;
        }
    }
}
