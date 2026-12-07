package top.niunaijun.blackbox.core;

import android.os.Process;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.lifecycle.x;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.system.JarManager;
import top.niunaijun.blackbox.core.system.pm.Settings;
import top.niunaijun.blackbox.utils.BBDiag;
import top.niunaijun.blackbox.utils.Slog;
import top.niunaijun.blackbox.utils.compat.DexFileCompat;

/* JADX INFO: loaded from: classes.dex */
public class NativeCore {
    private static final int DIAG_MAX = 150;
    public static final String TAG = "NativeCore";
    private static final Set<String> sDiagLogged;
    private static volatile boolean sDiagStarted;
    private static final ThreadLocal<Boolean> sInDiag;

    static {
        System.loadLibrary("blackbox");
        sDiagLogged = Collections.synchronizedSet(new HashSet());
        sInDiag = new ThreadLocal<>();
        sDiagStarted = false;
    }

    public static native void addIORule(String str, String str2);

    private static String callerSummary() {
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            String className = stackTraceElement.getClassName();
            if (!className.startsWith("java.lang.Thread") && !className.startsWith("java.io.") && !className.startsWith("top.niunaijun") && !className.startsWith("dalvik.") && !className.startsWith("libcore.")) {
                sb.append(className);
                sb.append('.');
                sb.append(stackTraceElement.getMethodName());
                sb.append(" < ");
                i4++;
                if (i4 >= 6) {
                    break;
                }
            }
        }
        return sb.toString();
    }

    private static long[] createFallbackEmptyDex() {
        try {
            Slog.d(TAG, "Creating fallback empty DEX");
            byte[] bArrCreateMinimalDexBytes = createMinimalDexBytes();
            File fileCreateTempFile = File.createTempFile("fallback_empty", ".dex");
            fileCreateTempFile.deleteOnExit();
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(bArrCreateMinimalDexBytes);
            fileOutputStream.close();
            List<Long> cookies = DexFileCompat.getCookies(new DexFile(fileCreateTempFile));
            if (cookies != null && !cookies.isEmpty()) {
                long[] jArr = new long[cookies.size()];
                for (int i4 = 0; i4 < cookies.size(); i4++) {
                    jArr[i4] = cookies.get(i4).longValue();
                }
                Slog.d(TAG, "Successfully created fallback empty DEX with " + cookies.size() + " cookies");
                return jArr;
            }
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Error creating fallback empty DEX: "), TAG);
        }
        Slog.w(TAG, "Returning empty DEX array as last resort");
        return new long[0];
    }

    private static byte[] createMinimalDexBytes() {
        return new byte[]{100, 101, 120, 10, 48, 51, 53, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 112, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    private static void diagRedirect(String str, String str2, String str3) {
        int i4;
        try {
            boolean zIsRootLikePath = isRootLikePath(str2);
            if (str2 == null || str2.contains("com.nexa_kitsune")) {
                return;
            }
            if (zIsRootLikePath || str2.contains("/Android/data/")) {
                Boolean bool = Boolean.TRUE;
                ThreadLocal<Boolean> threadLocal = sInDiag;
                if (bool.equals(threadLocal.get())) {
                    return;
                }
                threadLocal.set(bool);
                try {
                    boolean z3 = false;
                    for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                        i4 = ("statvfs".equals(stackTraceElement.getMethodName()) || "android.os.StatFs".equals(stackTraceElement.getClassName())) ? 0 : i4 + 1;
                        z3 = true;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(z3 ? "|STATFS|" : "|");
                    sb.append(str2);
                    String string = sb.toString();
                    Set<String> set = sDiagLogged;
                    if (set.size() < DIAG_MAX && set.add(string)) {
                        if (!sDiagStarted) {
                            sDiagStarted = true;
                            BBDiag.log(TAG, "redirect-diag aktif (v1) pid=" + Process.myPid());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("redirect[");
                        sb2.append(str);
                        sb2.append(z3 ? ",StatFs" : "");
                        sb2.append(zIsRootLikePath ? ",ROOT" : "");
                        sb2.append("] ");
                        sb2.append(str2);
                        sb2.append(" -> ");
                        sb2.append(str3);
                        sb2.append(str2.equals(str3) ? "  (TIDAK BERUBAH)" : "");
                        sb2.append(zIsRootLikePath ? "  caller=" + callerSummary() : "");
                        BBDiag.log(TAG, sb2.toString());
                    }
                } finally {
                    sInDiag.set(Boolean.FALSE);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Keep
    public static String diagVersion() {
        return "diag-v4";
    }

    public static native boolean disableHiddenApi();

    public static native boolean disableResourceLoading();

    public static native void enableIO();

    @Keep
    public static int getCallingUid(int i4) {
        if ((i4 > 0 && i4 < 10000) || i4 > 19999) {
            return i4;
        }
        try {
            if (i4 != BlackBoxCore.getHostUid()) {
                return i4;
            }
            String appPackageName = BlackBoxCore.getAppPackageName();
            if (appPackageName != null) {
                appPackageName.equals(GmsCore.GMS_PKG);
            }
            if (appPackageName != null && appPackageName.equals("com.google.android.webview")) {
                return Process.myUid();
            }
            try {
                int callingBUid = BlackBoxCore.getCallingBUid();
                if (callingBUid > 0 && callingBUid < 19999) {
                    return callingBUid;
                }
            } catch (Exception e4) {
                Log.w(TAG, "Error getting calling BUid: " + e4.getMessage());
            }
            try {
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    String className = stackTraceElement.getClassName();
                    String methodName = stackTraceElement.getMethodName();
                    if (className.contains(Settings.TAG) || className.contains("FeatureFlag")) {
                        if (!methodName.contains("getString") && !methodName.contains("getInt") && !methodName.contains("getLong") && !methodName.contains("getFloat")) {
                        }
                        Log.d(TAG, "System settings access detected, using system UID to prevent mismatch");
                        return 1000;
                    }
                }
            } catch (Exception e5) {
                Log.w(TAG, "Error analyzing stack trace for UID resolution: " + e5.getMessage());
            }
            return BlackBoxCore.getHostUid();
        } catch (Exception e6) {
            Log.e(TAG, "Error in getCallingUid: " + e6.getMessage());
            return Process.myUid();
        }
    }

    public static native void hideXposed();

    public static native void init(int i4);

    private static boolean isRootLikePath(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("/storage/emulated/0") || str.equals("/storage/emulated/0/") || str.equals("/sdcard") || str.equals("/sdcard/") || str.equals("/storage/self/primary") || str.equals("/storage/self/primary/") || str.equals("/storage/emulated") || str.equals("/storage/emulated/");
    }

    @Keep
    public static long[] loadEmptyDex() {
        try {
            File emptyJar = JarManager.getInstance().getEmptyJar();
            if (emptyJar == null) {
                Log.w(TAG, "Empty JAR not available, attempting sync initialization");
                JarManager.getInstance().initializeSync();
                emptyJar = JarManager.getInstance().getEmptyJar();
            }
            if (emptyJar != null && emptyJar.exists()) {
                List<Long> cookies = DexFileCompat.getCookies(new DexFile(emptyJar));
                long[] jArr = new long[cookies.size()];
                for (int i4 = 0; i4 < cookies.size(); i4++) {
                    jArr[i4] = cookies.get(i4).longValue();
                }
                Log.d(TAG, "Successfully loaded empty DEX with " + cookies.size() + " cookies");
                return jArr;
            }
            Log.e(TAG, "Empty JAR file not found or invalid");
            return new long[0];
        } catch (Exception e4) {
            Log.e(TAG, "Failed to load empty DEX", e4);
            return new long[0];
        }
    }

    @Keep
    public static String redirectPath(String str) {
        String strRedirectPath = IOCore.get().redirectPath(str);
        diagRedirect("S", str, strRedirectPath);
        return strRedirectPath;
    }

    @Keep
    public static File redirectPath(File file) {
        File fileRedirectPath = IOCore.get().redirectPath(file);
        diagRedirect("F", file == null ? null : file.getAbsolutePath(), fileRedirectPath != null ? fileRedirectPath.getAbsolutePath() : null);
        return fileRedirectPath;
    }
}
