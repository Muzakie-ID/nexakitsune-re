package top.niunaijun.blackbox.utils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        StackTraceFilter.lambda$install$0(thread, th);
    }
}
