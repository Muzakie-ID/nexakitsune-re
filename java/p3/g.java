package p3;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import k3.e0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f4184e;

    public g(int i4, int i5, long j4, String str) {
        this.f4184e = new b(i4, i5, j4, str);
    }

    @Override // k3.k
    public final void d(v2.j jVar, Runnable runnable) {
        b bVar = this.f4184e;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f4169j;
        bVar.b(runnable, j.f4194g, false);
    }
}
