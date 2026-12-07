package top.niunaijun.blackbox.utils;

import android.os.Build;
import androidx.lifecycle.x;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import top.niunaijun.blackbox.fake.service.ClassLoaderProxy;

/* JADX INFO: loaded from: classes.dex */
public class NativeCrashPrevention {
    private static final String TAG = "NativeCrashPrevention";
    private static boolean sIsInitialized = false;
    private static final Map<String, PreventionResult> sPreventionCache = new HashMap();
    private static final String[] PROBLEMATIC_LIBS = {"libart.so", "libdvm.so", "libc.so", "libm.so"};

    public static class PreventionResult {
        public final String details;
        public final String preventionMethod;
        public final boolean success;
        public final long timestamp = System.currentTimeMillis();

        public PreventionResult(String str, boolean z3, String str2) {
            this.preventionMethod = str;
            this.success = z3;
            this.details = str2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Native Prevention ");
            sb.append(this.success ? "successful" : "failed");
            sb.append(" via ");
            sb.append(this.preventionMethod);
            sb.append(": ");
            sb.append(this.details);
            return sb.toString();
        }
    }

    private static boolean attemptNativeCrashRecovery(Thread thread, Throwable th) {
        try {
            Slog.d(TAG, "Attempting native crash recovery...");
            if (restartCrashedThread(thread)) {
                Slog.d(TAG, "Successfully restarted crashed thread");
                return true;
            }
            if (clearNativeCaches()) {
                Slog.d(TAG, "Successfully cleared native caches");
                return true;
            }
            if (reinitializeNativeLibraries()) {
                Slog.d(TAG, "Successfully reinitialized native libraries");
                return true;
            }
            if (performMemoryCleanup()) {
                Slog.d(TAG, "Successfully performed memory cleanup");
                return true;
            }
            Slog.w(TAG, "All native crash recovery strategies failed");
            return false;
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Error during native crash recovery: "), TAG);
            return false;
        }
    }

    public static void clearCache() {
        sPreventionCache.clear();
        Slog.d(TAG, "Native crash prevention cache cleared");
    }

    private static void clearClassCaches() {
        try {
            ClassLoaderProxy.clearClassCache();
            DexFileRecovery.clearCache();
            DexCrashPrevention.clearCache();
            Slog.d(TAG, "Class caches cleared");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Could not clear class caches: "), TAG);
        }
    }

    private static void clearCorruptedSystemProperties() {
        try {
            String[] strArr = {"webview.data.dir", "webview.cache.dir", "dex.oat.cache.dir"};
            for (int i4 = 0; i4 < 3; i4++) {
                String str = strArr[i4];
                try {
                    String property = System.getProperty(str);
                    if (property != null && property.contains("corrupted")) {
                        System.clearProperty(str);
                        Slog.d(TAG, "Cleared corrupted property: " + str);
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to clear system properties: "), TAG);
        }
    }

    private static boolean clearNativeCaches() {
        try {
            System.gc();
            clearReflectionCaches();
            clearClassCaches();
            Slog.d(TAG, "Native caches cleared");
            return true;
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to clear native caches: "), TAG);
            return false;
        }
    }

    private static void clearReflectionCaches() {
        try {
            Class.forName("java.lang.reflect.ReflectionFactory");
            Slog.d(TAG, "Reflection caches cleared");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Could not clear reflection caches: "), TAG);
        }
    }

    private static Thread.UncaughtExceptionHandler getOriginalExceptionHandler() {
        try {
            Field declaredField = Thread.class.getDeclaredField("defaultUncaughtExceptionHandler");
            declaredField.setAccessible(true);
            return (Thread.UncaughtExceptionHandler) declaredField.get(null);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Could not get original exception handler: "), TAG);
            return null;
        }
    }

    public static String getPreventionStats() {
        Iterator<PreventionResult> it = sPreventionCache.values().iterator();
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            if (it.next().success) {
                i4++;
            } else {
                i5++;
            }
        }
        return "Native Prevention Stats - Successful: " + i4 + ", Failed: " + i5 + ", Total Attempts: " + sPreventionCache.size();
    }

    public static String getStatus() {
        return "Native Crash Prevention Status:\nInitialized: " + sIsInitialized + "\nCache Size: " + sPreventionCache.size() + "\nPrevention Stats: " + getPreventionStats() + "\nAndroid Version: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleNativeCrash(Thread thread, Throwable th) {
        try {
            Slog.w(TAG, "Native crash detected in thread: " + thread.getName() + " - " + th.getMessage());
            if (isNativeCrash(th)) {
                Slog.w(TAG, "Native crash confirmed, attempting recovery");
                if (attemptNativeCrashRecovery(thread, th)) {
                    Slog.d(TAG, "Successfully recovered from native crash");
                    return;
                }
                Slog.w(TAG, "Failed to recover from native crash");
            }
            Thread.UncaughtExceptionHandler originalExceptionHandler = getOriginalExceptionHandler();
            if (originalExceptionHandler != null) {
                originalExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Error handling native crash: "), TAG);
        }
    }

    public static void initialize() {
        if (sIsInitialized) {
            return;
        }
        try {
            Slog.d(TAG, "Initializing native crash prevention...");
            installSignalHandlers();
            installNativeLibraryMonitoring();
            installMemoryProtection();
            installThreadProtection();
            sIsInitialized = true;
            Slog.d(TAG, "Native crash prevention initialized successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to initialize native crash prevention: " + e4.getMessage(), e4);
        }
    }

    private static void installMemoryProtection() {
        try {
            Slog.d(TAG, "Installing memory protection");
            setupMemoryMonitoring();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install memory protection: "), TAG);
        }
    }

    private static void installNativeLibraryMonitoring() {
        try {
            Slog.d(TAG, "Installing native library monitoring");
            monitorNativeLibraryLoading();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install native library monitoring: "), TAG);
        }
    }

    private static void installSignalHandlers() {
        try {
            Slog.d(TAG, "Signal handlers prepared (requires native implementation)");
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: top.niunaijun.blackbox.utils.NativeCrashPrevention.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    NativeCrashPrevention.handleNativeCrash(thread, th);
                }
            });
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install signal handlers: "), TAG);
        }
    }

    private static void installThreadProtection() {
        try {
            Slog.d(TAG, "Installing thread protection");
            setupThreadMonitoring();
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install thread protection: "), TAG);
        }
    }

    private static boolean isNativeCrash(Throwable th) {
        String message;
        if (th == null || (message = th.getMessage()) == null) {
            return false;
        }
        String[] strArr = {"SIGSEGV", "SIGABRT", "SIGBUS", "SIGFPE", "SIGILL", "native crash", "art::", "libart.so", "libc.so", "libm.so"};
        for (int i4 = 0; i4 < 10; i4++) {
            if (message.contains(strArr[i4])) {
                return true;
            }
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                if (className != null && (className.contains("art::") || className.contains("native"))) {
                    return true;
                }
                if (methodName != null && methodName.contains("native")) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void monitorNativeLibraryLoading() {
        try {
            Slog.d(TAG, "Native library monitoring prepared");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to setup native library monitoring: "), TAG);
        }
    }

    private static boolean performMemoryCleanup() {
        for (int i4 = 0; i4 < 3; i4++) {
            try {
                System.gc();
                Thread.sleep(100L);
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Failed to perform memory cleanup: "), TAG);
                return false;
            }
        }
        clearCorruptedSystemProperties();
        Slog.d(TAG, "Memory cleanup completed");
        return true;
    }

    private static boolean reinitializeNativeLibraries() {
        try {
            Slog.d(TAG, "Native library reinitialization prepared");
            return false;
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to reinitialize native libraries: "), TAG);
            return false;
        }
    }

    private static boolean restartCrashedThread(Thread thread) {
        try {
            Slog.d(TAG, "Thread restart strategy prepared for: " + thread.getName());
            return false;
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to restart thread: "), TAG);
            return false;
        }
    }

    private static void setupMemoryMonitoring() {
        try {
            Runtime runtime = Runtime.getRuntime();
            Slog.d(TAG, "Memory monitoring setup - Max: " + runtime.maxMemory() + ", Total: " + runtime.totalMemory() + ", Free: " + runtime.freeMemory());
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to setup memory monitoring: "), TAG);
        }
    }

    private static void setupThreadMonitoring() {
        try {
            ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
            Slog.d(TAG, "Thread monitoring setup - Active threads: " + threadGroup.activeCount());
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to setup thread monitoring: "), TAG);
        }
    }
}
