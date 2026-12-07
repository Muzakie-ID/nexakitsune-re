package f;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class p0 implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1494c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f1495d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f1496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f1497f;

    public p0(q0 q0Var) {
        this.f1496e = q0Var;
    }

    public final void a() {
        synchronized (this.f1494c) {
            try {
                Runnable runnable = (Runnable) this.f1495d.poll();
                this.f1497f = runnable;
                if (runnable != null) {
                    this.f1496e.execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f1494c) {
            try {
                this.f1495d.add(new o0(this, 0, runnable));
                if (this.f1497f == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
