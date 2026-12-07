package l;

import android.os.Looper;
import g2.j;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3449f;

    public d() {
        Executors.newFixedThreadPool(4, new c());
    }

    public final boolean P0() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
