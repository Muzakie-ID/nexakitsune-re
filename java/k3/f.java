package k3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f3376b = AtomicIntegerFieldUpdater.newUpdater(f.class, "_handled");
    private volatile int _handled = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f3377a;

    public f(Throwable th) {
        this.f3377a = th;
    }

    public final String toString() {
        return f.class.getSimpleName() + '[' + this.f3377a + ']';
    }
}
