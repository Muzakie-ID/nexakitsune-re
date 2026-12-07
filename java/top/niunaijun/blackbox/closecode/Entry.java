package top.niunaijun.blackbox.closecode;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.x;
import java.io.File;
import top.niunaijun.blackbox.BlackBoxCore;
import top.niunaijun.blackbox.app.configuration.AppLifecycleCallback;
import top.niunaijun.blackbox.utils.Slog;

/* JADX INFO: loaded from: classes.dex */
public class Entry {
    private static final String TAG = "Lib Injection";
    private static final String targetpackagename = "com.whatever";

    public static void attach() {
        BlackBoxCore.get().addAppLifecycleCallback(new AppLifecycleCallback() { // from class: top.niunaijun.blackbox.closecode.Entry.1
            @Override // top.niunaijun.blackbox.app.configuration.AppLifecycleCallback
            public void afterMainActivityOnCreate(Activity activity) {
                if (activity == null || !activity.getPackageName().equals(Entry.targetpackagename)) {
                    return;
                }
                String strG = x.g(activity.getFilesDir().getAbsolutePath(), "/inject.so");
                try {
                    if (new File(strG).exists()) {
                        System.load(strG);
                        Slog.d(Entry.TAG, "Injected native lib before Application created: " + strG + " for package: com.whatever");
                    } else {
                        Slog.d(Entry.TAG, "Failed to inject because lib not found");
                    }
                } catch (Throwable th) {
                    Slog.e(Entry.TAG, "Failed to inject native lib after main activity onCreate: " + strG + " for package: com.whatever", th);
                }
            }

            @Override // top.niunaijun.blackbox.app.configuration.AppLifecycleCallback
            public void beforeMainApplicationAttach(Application application, Context context) {
                if (application == null || !application.getPackageName().equals(Entry.targetpackagename)) {
                    return;
                }
                String strG = x.g(application.getFilesDir().getAbsolutePath(), "/inject.so");
                try {
                    if (new File(strG).exists()) {
                        System.load(strG);
                        Slog.d(Entry.TAG, "Injected native lib before Application created: " + strG + " for package: com.whatever");
                    } else {
                        Slog.d(Entry.TAG, "Failed to inject because lib not found");
                    }
                } catch (Throwable th) {
                    Slog.e(Entry.TAG, "Failed to inject native lib before Application created: " + strG + " for package: com.whatever", th);
                }
            }
        });
        Slog.d(TAG, "Custom closed code initialized!");
    }
}
