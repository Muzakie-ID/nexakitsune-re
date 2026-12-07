package k3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class t extends o3.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f3435g = AtomicIntegerFieldUpdater.newUpdater(t.class, "_decision");
    private volatile int _decision;

    @Override // o3.q, k3.r0
    public final void k(Object obj) {
        l(obj);
    }

    @Override // o3.q, k3.r0
    public final void l(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f3435g;
            int i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                o3.a.b(g2.j.W(this.f3953f), e2.a.a0(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
