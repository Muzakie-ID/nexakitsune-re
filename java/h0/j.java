package h0;

import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class j extends Thread {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2165c;

    public j(Runnable runnable, String str, int i4) {
        super(runnable, str);
        this.f2165c = i4;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f2165c);
        super.run();
    }
}
