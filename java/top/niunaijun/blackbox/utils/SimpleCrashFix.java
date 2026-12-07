package top.niunaijun.blackbox.utils;

import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.core.GmsCore;

/* JADX INFO: loaded from: classes.dex */
public class SimpleCrashFix {
    private static final String TAG = "SimpleCrashFix";
    private static boolean sIsInstalled = false;

    private static void installContextWrapperHook() {
        try {
            ContextWrapperHook.installHook();
            Slog.d(TAG, "Context wrapper hook installed");
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to install context wrapper hook: " + e4.getMessage(), e4);
        }
    }

    private static void installGlobalExceptionHandler() {
        try {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: top.niunaijun.blackbox.utils.SimpleCrashFix.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th) {
                    if (SimpleCrashFix.isNullContextCrash(th)) {
                        Slog.w(SimpleCrashFix.TAG, "Caught null context crash, preventing crash: " + th.getMessage());
                        BlackBoxCore.get().sendLogs("CRASH DETECTED (Caught/NullContext): " + th.getMessage(), true);
                        return;
                    }
                    if (SimpleCrashFix.isGooglePlayServicesCrash(th)) {
                        Slog.w(SimpleCrashFix.TAG, "Caught Google Play Services crash, preventing crash: " + th.getMessage());
                        BlackBoxCore.get().sendLogs("CRASH DETECTED (Caught/GMS): " + th.getMessage(), true);
                        return;
                    }
                    if (SimpleCrashFix.isWebViewCrash(th)) {
                        Slog.w(SimpleCrashFix.TAG, "Caught WebView crash, preventing crash: " + th.getMessage());
                        BlackBoxCore.get().sendLogs("CRASH DETECTED (Caught/WebView): " + th.getMessage(), true);
                        return;
                    }
                    if (SimpleCrashFix.isAttributionSourceCrash(th)) {
                        Slog.w(SimpleCrashFix.TAG, "Caught AttributionSource crash, preventing crash: " + th.getMessage());
                        BlackBoxCore.get().sendLogs("CRASH DETECTED (Caught/Attribution): " + th.getMessage(), true);
                        return;
                    }
                    if (SimpleCrashFix.isSocialMediaAppCrash(th)) {
                        Slog.w(SimpleCrashFix.TAG, "Caught social media app crash, preventing crash: " + th.getMessage());
                        BlackBoxCore.get().sendLogs("CRASH DETECTED (Caught/SocialMedia): " + th.getMessage(), true);
                        return;
                    }
                    Slog.e(SimpleCrashFix.TAG, "Fatal crash detected, attempting to report before death...");
                    try {
                        BlackBoxCore.get().sendLogs("FATAL CRASH (Uncaught): " + th.getMessage(), false);
                    } catch (Throwable th2) {
                        Slog.e(SimpleCrashFix.TAG, "Failed to report fatal crash: " + th2.getMessage());
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
            Slog.d(TAG, "Global exception handler installed successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to install global exception handler: " + e4.getMessage(), e4);
        }
    }

    public static void installSimpleFix() {
        if (sIsInstalled) {
            Slog.d(TAG, "Simple crash fix already installed");
            return;
        }
        try {
            Slog.d(TAG, "Installing essential crash fix...");
            installGlobalExceptionHandler();
            installContextWrapperHook();
            sIsInstalled = true;
            Slog.d(TAG, "Essential crash fix installed successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to install essential crash fix: " + e4.getMessage(), e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAttributionSourceCrash(Throwable th) {
        if (th == null) {
            return false;
        }
        String message = th.getMessage();
        if (message != null) {
            return message.contains("AttributionSource") || message.contains("attribution") || message.contains("Calling uid") || message.contains("source uid") || message.contains("UID mismatch");
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                if (className.contains("AttributionSource") || className.contains("ContentProvider") || methodName.contains("enforceCallingUid") || methodName.contains("enforceCallingUidAndPid")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isGooglePlayServicesCrash(Throwable th) {
        if (th == null) {
            return false;
        }
        String message = th.getMessage();
        if (message != null) {
            return message.contains("Google Play Services") || message.contains("GooglePlayServicesUtil") || message.contains("GoogleApiAvailability") || message.contains(GmsCore.GMS_PKG);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                if (className.contains(GmsCore.GMS_PKG) || className.contains("GooglePlayServicesUtil") || className.contains("GoogleApiAvailability")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNullContextCrash(Throwable th) {
        if (th == null) {
            return false;
        }
        String message = th.getMessage();
        if (message != null) {
            return message.contains("Context") || message.contains("context") || message.contains("getResources") || message.contains("getPackageManager") || message.contains("getClassLoader");
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                if (className.contains("Context") || className.contains("ContextWrapper") || methodName.contains("getResources") || methodName.contains("getPackageManager") || methodName.contains("getClassLoader")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSocialMediaAppCrash(Throwable th) {
        if (th == null) {
            return false;
        }
        String message = th.getMessage();
        if (message != null) {
            return message.contains("Facebook") || message.contains("Instagram") || message.contains("WhatsApp") || message.contains("Telegram") || message.contains("Twitter") || message.contains("TikTok") || message.contains("Snapchat") || message.contains("YouTube") || message.contains("LinkedIn");
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                if (className.contains("com.facebook") || className.contains("com.instagram") || className.contains("com.whatsapp") || className.contains("org.telegram") || className.contains("com.twitter") || className.contains("com.zhiliaoapp.musically") || className.contains("com.snapchat") || className.contains("com.google.android.youtube") || className.contains("com.linkedin")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWebViewCrash(Throwable th) {
        if (th == null) {
            return false;
        }
        String message = th.getMessage();
        if (message != null) {
            return message.contains("WebView") || message.contains("webview") || message.contains("WebViewDatabase") || message.contains("WebSettings") || message.contains("data directory");
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                if (className.contains("WebView") || className.contains("WebViewDatabase") || className.contains("WebSettings") || methodName.contains("webView") || methodName.contains("WebView")) {
                    return true;
                }
            }
        }
        return false;
    }
}
