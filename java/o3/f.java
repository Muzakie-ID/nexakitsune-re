package o3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import k3.w;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k3.k implements k3.s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f3933j = AtomicIntegerFieldUpdater.newUpdater(f.class, "runningWorkers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k3.k f3934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k3.s f3936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f3937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3938i;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public f(p3.k kVar, int i4) {
        this.f3934e = kVar;
        this.f3935f = i4;
        k3.s sVar = kVar instanceof k3.s ? (k3.s) kVar : null;
        this.f3936g = sVar == null ? k3.r.f3431a : sVar;
        this.f3937h = new i();
        this.f3938i = new Object();
    }

    @Override // k3.s
    public final w c(long j4, Runnable runnable, v2.j jVar) {
        return this.f3936g.c(j4, runnable, jVar);
    }

    @Override // k3.k
    public final void d(v2.j jVar, Runnable runnable) {
        this.f3937h.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3933j;
        if (atomicIntegerFieldUpdater.get(this) < this.f3935f) {
            synchronized (this.f3938i) {
                if (atomicIntegerFieldUpdater.get(this) >= this.f3935f) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable runnableF = f();
                if (runnableF == null) {
                    return;
                }
                this.f3934e.d(this, new k.j(this, 7, runnableF));
            }
        }
    }

    public final Runnable f() {
        while (true) {
            Runnable runnable = (Runnable) this.f3937h.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f3938i) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f3933j;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f3937h.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
