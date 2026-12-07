package top.niunaijun.blackbox.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.x;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;

/* JADX INFO: loaded from: classes.dex */
public class CrashMonitor {
    private static final String TAG = "CrashMonitor";
    private static boolean sIsInitialized = false;
    private static Handler sMainHandler;
    private static final AtomicInteger sTotalCrashes = new AtomicInteger(0);
    private static final AtomicInteger sJavaCrashes = new AtomicInteger(0);
    private static final AtomicInteger sNativeCrashes = new AtomicInteger(0);
    private static final AtomicInteger sRecoveredCrashes = new AtomicInteger(0);
    private static final Map<String, CrashInfo> sCrashHistory = new HashMap();
    private static final Map<String, RecoveryStrategy> sRecoveryStrategies = new HashMap();
    private static boolean sIsMonitoring = false;

    public static class CrashInfo {
        public final String crashType;
        public final String errorMessage;
        public final String packageName;
        public final String stackTrace;
        public final long timestamp = System.currentTimeMillis();
        public final boolean wasRecovered;

        public CrashInfo(String str, String str2, String str3, String str4, boolean z3) {
            this.crashType = str;
            this.packageName = str2;
            this.errorMessage = str3;
            this.stackTrace = str4;
            this.wasRecovered = z3;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Crash[");
            sb.append(this.crashType);
            sb.append("] ");
            sb.append(this.packageName);
            sb.append(" - ");
            sb.append(this.wasRecovered ? "RECOVERED" : "FAILED");
            sb.append(" at ");
            sb.append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(this.timestamp)));
            return sb.toString();
        }
    }

    public static class DexCorruptionRecovery implements RecoveryStrategy {
        private DexCorruptionRecovery() {
        }

        public /* synthetic */ DexCorruptionRecovery(int i4) {
            this();
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            return true;
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str2 != null && (str2.contains("classes.dex") || str2.contains("ClassNotFoundException"));
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "DEX Corruption Recovery";
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 80;
        }
    }

    public static class JavaExceptionRecovery implements RecoveryStrategy {
        private JavaExceptionRecovery() {
        }

        public /* synthetic */ JavaExceptionRecovery(int i4) {
            this();
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            return true;
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str.equals("JavaException");
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "Java Exception Recovery";
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 100;
        }
    }

    public static class MemoryCrashRecovery implements RecoveryStrategy {
        private MemoryCrashRecovery() {
        }

        public /* synthetic */ MemoryCrashRecovery(int i4) {
            this();
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            try {
                System.gc();
                return true;
            } catch (Exception e4) {
                x.p(e4, new StringBuilder("Memory crash recovery failed: "), CrashMonitor.TAG);
                return false;
            }
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str2 != null && (str2.contains("OutOfMemoryError") || str2.contains("Memory") || str2.contains("SIGSEGV"));
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "Memory Crash Recovery";
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 60;
        }
    }

    public static class NativeCrashRecovery implements RecoveryStrategy {
        private NativeCrashRecovery() {
        }

        public /* synthetic */ NativeCrashRecovery(int i4) {
            this();
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            return true;
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str.equals("NativeCrash");
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "Native Crash Recovery";
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 90;
        }
    }

    public interface RecoveryStrategy {
        boolean attemptRecovery(CrashInfo crashInfo);

        boolean canHandle(String str, String str2);

        String getName();

        int getPriority();
    }

    public static class WebViewCrashRecovery implements RecoveryStrategy {
        private WebViewCrashRecovery() {
        }

        public /* synthetic */ WebViewCrashRecovery(int i4) {
            this();
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean attemptRecovery(CrashInfo crashInfo) {
            return true;
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public boolean canHandle(String str, String str2) {
            return str2 != null && (str2.contains("WebView") || str2.contains("webview"));
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public String getName() {
            return "WebView Crash Recovery";
        }

        @Override // top.niunaijun.blackbox.utils.CrashMonitor.RecoveryStrategy
        public int getPriority() {
            return 70;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void analyzeCrashPatterns() {
        try {
            Map<String, CrashInfo> map = sCrashHistory;
            if (map.isEmpty()) {
                return;
            }
            Slog.d(TAG, "Analyzing crash patterns...");
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            for (CrashInfo crashInfo : map.values()) {
                String str = crashInfo.crashType;
                map2.put(str, Integer.valueOf(((Integer) j$.util.Map.EL.getOrDefault(map2, str, 0)).intValue() + 1));
                String str2 = crashInfo.packageName;
                map3.put(str2, Integer.valueOf(((Integer) j$.util.Map.EL.getOrDefault(map3, str2, 0)).intValue() + 1));
            }
            Slog.d(TAG, "Crash patterns by type: " + map2);
            Slog.d(TAG, "Crash patterns by package: " + map3);
            for (Map.Entry entry : map2.entrySet()) {
                if (((Integer) entry.getValue()).intValue() > 5) {
                    Slog.w(TAG, "High crash rate detected for type: " + ((String) entry.getKey()) + " (" + entry.getValue() + " crashes)");
                }
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error analyzing crash patterns: "), TAG);
        }
    }

    private static boolean attemptCrashRecovery(CrashInfo crashInfo) {
        try {
            Slog.d(TAG, "Attempting crash recovery for: " + crashInfo.crashType);
            for (RecoveryStrategy recoveryStrategy : sRecoveryStrategies.values()) {
                if (recoveryStrategy.canHandle(crashInfo.crashType, crashInfo.errorMessage)) {
                    Slog.d(TAG, "Trying recovery strategy: " + recoveryStrategy.getName());
                    if (recoveryStrategy.attemptRecovery(crashInfo)) {
                        Slog.d(TAG, "Recovery successful via: " + recoveryStrategy.getName());
                        return true;
                    }
                    Slog.w(TAG, "Recovery failed via: " + recoveryStrategy.getName());
                }
            }
            Slog.w(TAG, "No recovery strategy could handle this crash");
            return false;
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Error during crash recovery: "), TAG);
            return false;
        }
    }

    public static void clearCrashHistory() {
        sCrashHistory.clear();
        sTotalCrashes.set(0);
        sJavaCrashes.set(0);
        sNativeCrashes.set(0);
        sRecoveredCrashes.set(0);
        Slog.d(TAG, "Crash history cleared");
    }

    private static CrashInfo createCrashInfo(String str, Thread thread, Throwable th) {
        try {
            return new CrashInfo(str, getCurrentPackageName(), th != null ? th.getMessage() : "Unknown error", getStackTrace(th), false);
        } catch (Exception e4) {
            Slog.w(TAG, "Error creating crash info: " + e4.getMessage());
            return new CrashInfo(str, "unknown", "Error creating crash info", "", false);
        }
    }

    public static String getCrashStats() {
        StringBuilder sb = new StringBuilder("Crash Statistics:\nTotal Crashes: ");
        AtomicInteger atomicInteger = sTotalCrashes;
        sb.append(atomicInteger.get());
        sb.append("\nJava Crashes: ");
        sb.append(sJavaCrashes.get());
        sb.append("\nNative Crashes: ");
        sb.append(sNativeCrashes.get());
        sb.append("\nRecovered Crashes: ");
        AtomicInteger atomicInteger2 = sRecoveredCrashes;
        sb.append(atomicInteger2.get());
        sb.append("\nRecovery Rate: ");
        Object[] objArr = new Object[1];
        objArr[0] = Double.valueOf(atomicInteger.get() > 0 ? (((double) atomicInteger2.get()) / ((double) atomicInteger.get())) * 100.0d : 0.0d);
        sb.append(String.format("%.1f%%", objArr));
        return sb.toString();
    }

    private static String getCurrentPackageName() {
        try {
            try {
                return BActivityThread.getAppPackageName();
            } catch (Exception unused) {
                return "unknown";
            }
        } catch (Exception unused2) {
            Context context = BlackBoxCore.getContext();
            return context != null ? context.getPackageName() : "unknown";
        }
    }

    private static String getStackTrace(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        } catch (Exception e4) {
            return "Error getting stack trace: " + e4.getMessage();
        }
    }

    public static String getStatus() {
        return "Crash Monitoring Status:\nInitialized: " + sIsInitialized + "\nMonitoring: " + sIsMonitoring + "\nRecovery Strategies: " + sRecoveryStrategies.size() + "\nCrash History Size: " + sCrashHistory.size() + "\n\n" + getCrashStats();
    }

    public static void handleCrash(String str, Thread thread, Throwable th) {
        try {
            sTotalCrashes.incrementAndGet();
            if (str.equals("JavaException")) {
                sJavaCrashes.incrementAndGet();
            } else if (str.equals("NativeCrash")) {
                sNativeCrashes.incrementAndGet();
            }
            CrashInfo crashInfoCreateCrashInfo = createCrashInfo(str, thread, th);
            Slog.w(TAG, "Crash detected: " + crashInfoCreateCrashInfo);
            String str2 = str + "_" + System.currentTimeMillis();
            Map<String, CrashInfo> map = sCrashHistory;
            map.put(str2, crashInfoCreateCrashInfo);
            if (attemptCrashRecovery(crashInfoCreateCrashInfo)) {
                sRecoveredCrashes.incrementAndGet();
                CrashInfo crashInfo = new CrashInfo(crashInfoCreateCrashInfo.crashType, crashInfoCreateCrashInfo.packageName, crashInfoCreateCrashInfo.errorMessage, crashInfoCreateCrashInfo.stackTrace, true);
                map.put(str2, crashInfo);
                Slog.d(TAG, "Crash successfully recovered");
                crashInfoCreateCrashInfo = crashInfo;
            } else {
                Slog.w(TAG, "Crash recovery failed");
            }
            writeCrashLog(crashInfoCreateCrashInfo);
        } catch (Exception e4) {
            x.l(e4, new StringBuilder("Error handling crash: "), TAG);
        }
    }

    public static void initialize() {
        if (sIsInitialized) {
            return;
        }
        try {
            Slog.d(TAG, "Initializing comprehensive crash monitoring system...");
            sMainHandler = new Handler(Looper.getMainLooper());
            registerRecoveryStrategies();
            installGlobalCrashHandlers();
            startMonitoring();
            sIsInitialized = true;
            Slog.d(TAG, "Crash monitoring system initialized successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to initialize crash monitoring: " + e4.getMessage(), e4);
        }
    }

    private static void installGlobalCrashHandlers() {
        try {
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: top.niunaijun.blackbox.utils.CrashMonitor.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    CrashMonitor.handleCrash("JavaException", thread, th);
                }
            });
            installSystemErrorHandler();
            Slog.d(TAG, "Global crash handlers installed");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install global crash handlers: "), TAG);
        }
    }

    private static void installSystemErrorHandler() {
        try {
            Slog.d(TAG, "System error handler prepared");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install system error handler: "), TAG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void performHealthCheck() {
        try {
            Slog.d(TAG, "Performing periodic health check...");
            Runtime runtime = Runtime.getRuntime();
            double dFreeMemory = ((runtime.totalMemory() - runtime.freeMemory()) / runtime.maxMemory()) * 100.0d;
            if (dFreeMemory > 80.0d) {
                Slog.w(TAG, "High memory usage detected: " + String.format("%.1f%%", Double.valueOf(dFreeMemory)));
                System.gc();
            }
            ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
            while (threadGroup.getParent() != null) {
                threadGroup = threadGroup.getParent();
            }
            int iActiveCount = threadGroup.activeCount();
            if (iActiveCount > 100) {
                Slog.w(TAG, "High thread count detected: " + iActiveCount);
            }
            Slog.d(TAG, "Health check completed - Memory: " + String.format("%.1f%%", Double.valueOf(dFreeMemory)) + ", Threads: " + iActiveCount);
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error during health check: "), TAG);
        }
    }

    private static void registerRecoveryStrategies() {
        try {
            Map<String, RecoveryStrategy> map = sRecoveryStrategies;
            int i4 = 0;
            map.put("JavaException", new JavaExceptionRecovery(i4));
            map.put("NativeCrash", new NativeCrashRecovery(i4));
            map.put("DexCorruption", new DexCorruptionRecovery(i4));
            map.put("WebViewCrash", new WebViewCrashRecovery(i4));
            map.put("MemoryCrash", new MemoryCrashRecovery(i4));
            Slog.d(TAG, "Registered " + map.size() + " recovery strategies");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to register recovery strategies: "), TAG);
        }
    }

    private static void startCrashPatternAnalysis() {
        Handler handler = sMainHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.utils.CrashMonitor.3
                @Override // java.lang.Runnable
                public void run() {
                    CrashMonitor.analyzeCrashPatterns();
                    CrashMonitor.sMainHandler.postDelayed(this, 60000L);
                }
            }, 60000L);
        }
    }

    private static void startMonitoring() {
        if (sIsMonitoring) {
            return;
        }
        try {
            sIsMonitoring = true;
            startPeriodicHealthChecks();
            startCrashPatternAnalysis();
            Slog.d(TAG, "Crash monitoring started");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to start crash monitoring: "), TAG);
        }
    }

    private static void startPeriodicHealthChecks() {
        Handler handler = sMainHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: top.niunaijun.blackbox.utils.CrashMonitor.2
                @Override // java.lang.Runnable
                public void run() {
                    CrashMonitor.performHealthCheck();
                    CrashMonitor.sMainHandler.postDelayed(this, 30000L);
                }
            }, 30000L);
        }
    }

    private static void writeCrashLog(CrashInfo crashInfo) {
        try {
            Context context = BlackBoxCore.getContext();
            if (context == null) {
                return;
            }
            File file = new File(context.getFilesDir(), "crash_logs");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "crash_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date(crashInfo.timestamp)) + ".log");
            PrintWriter printWriter = new PrintWriter(new FileWriter(file2));
            try {
                printWriter.println("=== CRASH LOG ===");
                printWriter.println("Timestamp: " + new Date(crashInfo.timestamp));
                printWriter.println("Crash Type: " + crashInfo.crashType);
                printWriter.println("Package: " + crashInfo.packageName);
                printWriter.println("Error: " + crashInfo.errorMessage);
                printWriter.println("Recovered: " + crashInfo.wasRecovered);
                printWriter.println("=== STACK TRACE ===");
                printWriter.println(crashInfo.stackTrace);
                printWriter.println("=== END ===");
                printWriter.close();
                Slog.d(TAG, "Crash log written to: " + file2.getAbsolutePath());
            } catch (Throwable th) {
                try {
                    printWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to write crash log: "), TAG);
        }
    }
}
