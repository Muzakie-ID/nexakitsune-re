package com.nexa_kitsune;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import e2.a;
import g2.j;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import o2.o1;
import top.niunaijun.blackbox.BlackBoxCore;

/* JADX INFO: loaded from: classes.dex */
public final class MyApp extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f1173a;

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        if (context != null) {
            try {
                File externalFilesDir = context.getExternalFilesDir(null);
                File parentFile = externalFilesDir != null ? externalFilesDir.getParentFile() : null;
                if (parentFile != null) {
                    File file = new File(parentFile, "files/blackbox/storage/emulated/0");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    Iterator it = a.K("DCIM/Camera", "Pictures", "Movies", "Download", "Android/data").iterator();
                    while (it.hasNext()) {
                        File file2 = new File(file, (String) it.next());
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        try {
            BlackBoxCore.get().doAttachBaseContext(context, new o1(context));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Object next;
        super.onCreate();
        int iMyPid = Process.myPid();
        Object systemService = getSystemService("activity");
        String str = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            Iterator<T> it = runningAppProcesses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
            if (runningAppProcessInfo != null) {
                str = runningAppProcessInfo.processName;
            }
        }
        if (j.d(str, getPackageName())) {
            return;
        }
        try {
            BlackBoxCore.get().doCreate();
            f1173a = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
