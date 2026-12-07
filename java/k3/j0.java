package k3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends m0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f3392h = AtomicIntegerFieldUpdater.newUpdater(j0.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c3.l f3393g;

    public j0(c3.l lVar) {
        this.f3393g = lVar;
    }

    @Override // c3.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        k((Throwable) obj);
        return s2.g.f4412a;
    }

    @Override // k3.n0
    public final void k(Throwable th) {
        if (f3392h.compareAndSet(this, 0, 1)) {
            this.f3393g.c(th);
        }
    }
}
