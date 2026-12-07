package k3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends d0 implements s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3364h = AtomicReferenceFieldUpdater.newUpdater(c0.class, Object.class, "_queue");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3365i = AtomicReferenceFieldUpdater.newUpdater(c0.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f3366j = AtomicIntegerFieldUpdater.newUpdater(c0.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // k3.s
    public w c(long j4, Runnable runnable, v2.j jVar) {
        return g2.j.Y(j4, runnable, jVar);
    }

    @Override // k3.k
    public final void d(v2.j jVar, Runnable runnable) {
        n(runnable);
    }

    @Override // k3.d0
    public void m() {
        a0 a0VarD;
        ThreadLocal threadLocal = a1.f3360a;
        a1.f3360a.set(null);
        f3366j.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3364h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            z1.c cVar = p.f3413j;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, cVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof o3.k) {
                ((o3.k) obj).b();
                break;
            } else {
                if (obj == cVar) {
                    break;
                }
                o3.k kVar = new o3.k(8, true);
                kVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (q() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            b0 b0Var = (b0) f3365i.get(this);
            if (b0Var == null) {
                return;
            }
            synchronized (b0Var) {
                a0VarD = o3.t.f3959b.get(b0Var) > 0 ? b0Var.d(0) : null;
            }
            if (a0VarD == null) {
                return;
            } else {
                l(jNanoTime, a0VarD);
            }
        }
    }

    public void n(Runnable runnable) {
        if (!o(runnable)) {
            q.f3425k.n(runnable);
            return;
        }
        Thread threadJ = j();
        if (Thread.currentThread() != threadJ) {
            LockSupport.unpark(threadJ);
        }
    }

    public final boolean o(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3364h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f3366j.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof o3.k)) {
                if (obj == p.f3413j) {
                    return false;
                }
                o3.k kVar = new o3.k(8, true);
                kVar.a((Runnable) obj);
                kVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            o3.k kVar2 = (o3.k) obj;
            int iA = kVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                o3.k kVarC = kVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, kVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean p() {
        t2.g gVar = this.f3371g;
        if (gVar != null && !gVar.isEmpty()) {
            return false;
        }
        b0 b0Var = (b0) f3365i.get(this);
        if (b0Var != null && o3.t.f3959b.get(b0Var) != 0) {
            return false;
        }
        Object obj = f3364h.get(this);
        if (obj != null) {
            if (obj instanceof o3.k) {
                long j4 = o3.k.f3945f.get((o3.k) obj);
                if (((int) (1073741823 & j4)) != ((int) ((j4 & 1152921503533105152L) >> 30))) {
                    return false;
                }
            } else if (obj != p.f3413j) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    public final long q() {
        b0 b0Var;
        a0 a0VarB;
        a0 a0VarD;
        if (k()) {
            return 0L;
        }
        b0 b0Var2 = (b0) f3365i.get(this);
        Runnable runnable = null;
        if (b0Var2 != null && o3.t.f3959b.get(b0Var2) != 0) {
            long jNanoTime = System.nanoTime();
            do {
                synchronized (b0Var2) {
                    a0[] a0VarArr = b0Var2.f3960a;
                    a0 a0Var = a0VarArr != null ? a0VarArr[0] : null;
                    if (a0Var == null) {
                        a0VarD = null;
                    } else {
                        a0VarD = (jNanoTime - a0Var.f3358c < 0 || !o(a0Var)) ? null : b0Var2.d(0);
                    }
                }
            } while (a0VarD != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3364h;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                break;
            }
            if (obj instanceof o3.k) {
                o3.k kVar = (o3.k) obj;
                Object objD = kVar.d();
                if (objD != o3.k.f3946g) {
                    runnable = (Runnable) objD;
                    break;
                }
                o3.k kVarC = kVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, kVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else {
                if (obj == p.f3413j) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        runnable = (Runnable) obj;
                        break loop1;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        t2.g gVar = this.f3371g;
        long jNanoTime2 = Long.MAX_VALUE;
        if (((gVar == null || gVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f3364h.get(this);
        if (obj2 == null) {
            b0Var = (b0) f3365i.get(this);
            if (b0Var != null && (a0VarB = b0Var.b()) != null) {
                jNanoTime2 = a0VarB.f3358c - System.nanoTime();
                if (jNanoTime2 < 0) {
                    return 0L;
                }
            }
        } else if (obj2 instanceof o3.k) {
            long j4 = o3.k.f3945f.get((o3.k) obj2);
            if (((int) (1073741823 & j4)) != ((int) ((j4 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
            b0Var = (b0) f3365i.get(this);
            if (b0Var != null) {
                jNanoTime2 = a0VarB.f3358c - System.nanoTime();
                if (jNanoTime2 < 0) {
                    return 0L;
                }
            }
        } else if (obj2 != p.f3413j) {
            return 0L;
        }
        return jNanoTime2;
    }

    public final void r(long j4, a0 a0Var) {
        int iC;
        Thread threadJ;
        boolean z3 = f3366j.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3365i;
        if (z3) {
            iC = 1;
        } else {
            b0 b0Var = (b0) atomicReferenceFieldUpdater.get(this);
            if (b0Var == null) {
                b0 b0Var2 = new b0();
                b0Var2.f3362c = j4;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, b0Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                g2.j.n(obj);
                b0Var = (b0) obj;
            }
            iC = a0Var.c(j4, b0Var, this);
        }
        if (iC != 0) {
            if (iC == 1) {
                l(j4, a0Var);
                return;
            } else {
                if (iC != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        b0 b0Var3 = (b0) atomicReferenceFieldUpdater.get(this);
        if ((b0Var3 != null ? b0Var3.b() : null) != a0Var || Thread.currentThread() == (threadJ = j())) {
            return;
        }
        LockSupport.unpark(threadJ);
    }
}
