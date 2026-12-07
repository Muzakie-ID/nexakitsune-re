package top.niunaijun.blackbox.utils;

import j$.util.DesugarArrays;

/* JADX INFO: loaded from: classes.dex */
public class StackTraceFilter {
    static {
        install();
    }

    private static StackTraceElement[] filterStackTrace(StackTraceElement[] stackTraceElementArr) {
        return (StackTraceElement[]) DesugarArrays.stream(stackTraceElementArr).filter(new e()).toArray(new f());
    }

    public static void install() {
        try {
            Thread.setDefaultUncaughtExceptionHandler(new d());
        } catch (Throwable unused) {
        }
    }

    private static boolean isSuspicious(String str) {
        return str.toLowerCase().contains("xposed") || str.toLowerCase().contains("epic") || str.toLowerCase().contains("virtual") || str.toLowerCase().contains("blackbox") || str.toLowerCase().contains("hook");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$filterStackTrace$1(StackTraceElement stackTraceElement) {
        return !isSuspicious(stackTraceElement.getClassName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ StackTraceElement[] lambda$filterStackTrace$2(int i4) {
        return new StackTraceElement[i4];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$install$0(Thread thread, Throwable th) {
        th.setStackTrace(filterStackTrace(th.getStackTrace()));
    }
}
