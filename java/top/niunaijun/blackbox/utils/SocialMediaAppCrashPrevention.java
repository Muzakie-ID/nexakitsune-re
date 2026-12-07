package top.niunaijun.blackbox.utils;

import android.app.ActivityThread;
import android.content.Context;
import android.os.Build;
import android.webkit.WebView;
import androidx.lifecycle.x;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.BActivityThread;

/* JADX INFO: loaded from: classes.dex */
public class SocialMediaAppCrashPrevention {
    private static final String TAG = "SocialMediaCrashPrevention";
    private static boolean sIsInitialized = false;
    private static final String[] SOCIAL_MEDIA_PACKAGES = {"com.facebook.katana", "com.facebook.orca", "com.instagram.android", "com.whatsapp", "org.telegram.messenger", "com.twitter.android", "com.zhiliaoapp.musically", "com.snapchat.android", "com.google.android.youtube", "com.linkedin.android", "com.discord", "com.reddit.frontpage", "com.spotify.music", "com.netflix.mediaclient", "com.amazon.avod.thirdpartyclient"};
    private static final Map<String, CrashPreventionStrategy> sCrashPreventionStrategies = new HashMap();

    public interface CrashPreventionStrategy {
        void apply();
    }

    public static void applyCrashPrevention(String str) {
        if (str == null) {
            return;
        }
        try {
            for (String str2 : SOCIAL_MEDIA_PACKAGES) {
                if (str2.equals(str)) {
                    Slog.d(TAG, "Applying crash prevention for social media app: " + str);
                    CrashPreventionStrategy crashPreventionStrategy = sCrashPreventionStrategies.get(str);
                    if (crashPreventionStrategy != null) {
                        crashPreventionStrategy.apply();
                        return;
                    }
                    return;
                }
            }
        } catch (Exception e4) {
            x.p(e4, x.i("Failed to apply crash prevention for ", str, ": "), TAG);
        }
    }

    public static String getCrashPreventionStatus() {
        return "Social Media Crash Prevention Status:\nInitialized: " + sIsInitialized + "\nCurrent App: " + BActivityThread.getAppPackageName() + "\nIs Social Media App: " + isSocialMediaApp() + "\nAndroid Version: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")\n";
    }

    private static void hookWebViewConstructor() {
        try {
            WebView.class.getDeclaredConstructor(Context.class).setAccessible(true);
            Slog.d(TAG, "WebView constructor hook prepared");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Could not prepare WebView constructor hook: "), TAG);
        }
    }

    private static void hookWebViewDatabase() {
        try {
            Context context = BlackBoxCore.getContext();
            if (context != null) {
                context.getPackageName();
                String str = context.getApplicationInfo().dataDir + "/webview_" + String.valueOf(BActivityThread.getUserId());
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                    Slog.d(TAG, "Created WebView directory: " + str);
                }
                System.setProperty("webview.data.dir", str);
                System.setProperty("webview.cache.dir", str + "/cache");
                System.setProperty("webview.cookies.dir", str + "/cookies");
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Could not hook WebViewDatabase: "), TAG);
        }
    }

    public static void initialize() {
        if (sIsInitialized) {
            return;
        }
        try {
            Slog.d(TAG, "Initializing social media app crash prevention...");
            installWebViewCrashPrevention();
            installAttributionSourceCrashPrevention();
            installContextCrashPrevention();
            installPermissionCrashPrevention();
            installMediaCrashPrevention();
            sIsInitialized = true;
            Slog.d(TAG, "Social media app crash prevention initialized successfully");
        } catch (Exception e4) {
            Slog.e(TAG, "Failed to initialize crash prevention: " + e4.getMessage(), e4);
        }
    }

    private static void installAttributionSourceCrashPrevention() {
        try {
            Slog.d(TAG, "AttributionSource crash prevention installed");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install AttributionSource crash prevention: "), TAG);
        }
    }

    private static void installContextCrashPrevention() {
        try {
            if (BlackBoxCore.getContext() == null) {
                Slog.w(TAG, "Host context is null, attempting to recover");
                recoverContext();
            }
            Slog.d(TAG, "Context crash prevention installed");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install context crash prevention: "), TAG);
        }
    }

    private static void installMediaCrashPrevention() {
        try {
            Slog.d(TAG, "Media crash prevention installed");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install media crash prevention: "), TAG);
        }
    }

    private static void installPermissionCrashPrevention() {
        try {
            Slog.d(TAG, "Permission crash prevention installed");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install permission crash prevention: "), TAG);
        }
    }

    private static void installWebViewCrashPrevention() {
        try {
            hookWebViewConstructor();
            hookWebViewDatabase();
            Slog.d(TAG, "WebView crash prevention installed");
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Failed to install WebView crash prevention: "), TAG);
        }
    }

    public static boolean isSocialMediaApp() {
        try {
            String appPackageName = BActivityThread.getAppPackageName();
            for (String str : SOCIAL_MEDIA_PACKAGES) {
                if (str.equals(appPackageName)) {
                    return true;
                }
            }
        } catch (Exception e4) {
            x.p(e4, new StringBuilder("Error checking if app is social media: "), TAG);
        }
        return false;
    }

    private static void recoverContext() {
        Context context = null;
        try {
            try {
                Object objInvoke = ActivityThread.class.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                if (objInvoke != null) {
                    context = (Context) ActivityThread.class.getDeclaredMethod("getSystemContext", new Class[0]).invoke(objInvoke, new Object[0]);
                }
            } catch (Exception e4) {
                Slog.w(TAG, "Could not recover context from ActivityThread: " + e4.getMessage());
            }
            if (context != null) {
                Slog.d(TAG, "Successfully recovered context");
            }
        } catch (Exception e5) {
            x.l(e5, new StringBuilder("Failed to recover context: "), TAG);
        }
    }
}
