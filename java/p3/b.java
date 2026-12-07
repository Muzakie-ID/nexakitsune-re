package p3;

import androidx.lifecycle.x;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import o3.p;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor, Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f4169j = AtomicLongFieldUpdater.newUpdater(b.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f4170k = AtomicLongFieldUpdater.newUpdater(b.class, "controlState");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4171l = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isTerminated");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final z1.c f4172m = new z1.c(4, "NOT_IN_STACK");
    private volatile int _isTerminated;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4173c;
    private volatile long controlState;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f4177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f4178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f4179i;
    private volatile long parkedWorkersStack;

    public b(int i4, int i5, long j4, String str) {
        this.f4173c = i4;
        this.f4174d = i5;
        this.f4175e = j4;
        this.f4176f = str;
        if (i4 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i4 + " should be at least 1").toString());
        }
        if (i5 < i4) {
            throw new IllegalArgumentException(("Max pool size " + i5 + " should be greater than or equals to core pool size " + i4).toString());
        }
        if (i5 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i5 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j4 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j4 + " must be positive").toString());
        }
        this.f4177g = new e();
        this.f4178h = new e();
        this.f4179i = new p((i4 + 1) * 2);
        this.controlState = ((long) i4) << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        synchronized (this.f4179i) {
            try {
                if (f4171l.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f4170k;
                long j4 = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j4 & 2097151);
                int i5 = i4 - ((int) ((j4 & 4398044413952L) >> 21));
                if (i5 < 0) {
                    i5 = 0;
                }
                if (i5 >= this.f4173c) {
                    return 0;
                }
                if (i4 >= this.f4174d) {
                    return 0;
                }
                int i6 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i6 <= 0 || this.f4179i.b(i6) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                a aVar = new a(this, i6);
                this.f4179i.c(i6, aVar);
                if (i6 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i7 = i5 + 1;
                aVar.start();
                return i7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, g2.e eVar, boolean z3) {
        h iVar;
        int i4;
        j.f4193f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof h) {
            iVar = (h) runnable;
            iVar.f4185c = jNanoTime;
            iVar.f4186d = eVar;
        } else {
            iVar = new i(runnable, jNanoTime, eVar);
        }
        boolean z4 = false;
        boolean z5 = iVar.f4186d.f2016a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4170k;
        long jAddAndGet = z5 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
        if (aVar == null || !g2.j.d(aVar.f4168j, this)) {
            aVar = null;
        }
        if (aVar != null && (i4 = aVar.f4163e) != 5 && (iVar.f4186d.f2016a != 0 || i4 != 2)) {
            aVar.f4167i = true;
            l lVar = aVar.f4161c;
            if (z3) {
                iVar = lVar.a(iVar);
            } else {
                lVar.getClass();
                h hVar = (h) l.f4197b.getAndSet(lVar, iVar);
                iVar = hVar == null ? null : lVar.a(hVar);
            }
        }
        if (iVar != null) {
            if (!(iVar.f4186d.f2016a == 1 ? this.f4178h.a(iVar) : this.f4177g.a(iVar))) {
                throw new RejectedExecutionException(x.h(new StringBuilder(), this.f4176f, " was terminated"));
            }
        }
        if (z3 && aVar != null) {
            z4 = true;
        }
        if (z5) {
            if (z4 || e() || d(jAddAndGet)) {
                return;
            }
            e();
            return;
        }
        if (z4 || e() || d(atomicLongFieldUpdater.get(this))) {
            return;
        }
        e();
    }

    public final void c(a aVar, int i4, int i5) {
        while (true) {
            long j4 = f4169j.get(this);
            int i6 = (int) (2097151 & j4);
            long j5 = (2097152 + j4) & (-2097152);
            if (i6 == i4) {
                if (i5 == 0) {
                    Object objC = aVar.c();
                    while (true) {
                        if (objC == f4172m) {
                            i6 = -1;
                            break;
                        }
                        if (objC == null) {
                            i6 = 0;
                            break;
                        }
                        a aVar2 = (a) objC;
                        int iB = aVar2.b();
                        if (iB != 0) {
                            i6 = iB;
                            break;
                        }
                        objC = aVar2.c();
                    }
                } else {
                    i6 = i5;
                }
            }
            if (i6 >= 0 && f4169j.compareAndSet(this, j4, ((long) i6) | j5)) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i4;
        h hVarA;
        if (f4171l.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = threadCurrentThread instanceof a ? (a) threadCurrentThread : null;
            if (aVar == null || !g2.j.d(aVar.f4168j, this)) {
                aVar = null;
            }
            synchronized (this.f4179i) {
                i4 = (int) (f4170k.get(this) & 2097151);
            }
            if (1 <= i4) {
                int i5 = 1;
                while (true) {
                    Object objB = this.f4179i.b(i5);
                    g2.j.n(objB);
                    a aVar2 = (a) objB;
                    if (aVar2 != aVar) {
                        while (aVar2.isAlive()) {
                            LockSupport.unpark(aVar2);
                            aVar2.join(10000L);
                        }
                        l lVar = aVar2.f4161c;
                        e eVar = this.f4178h;
                        lVar.getClass();
                        h hVar = (h) l.f4197b.getAndSet(lVar, null);
                        if (hVar != null) {
                            eVar.a(hVar);
                        }
                        while (true) {
                            h hVarB = lVar.b();
                            if (hVarB == null) {
                                break;
                            } else {
                                eVar.a(hVarB);
                            }
                        }
                    }
                    if (i5 == i4) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.f4178h.b();
            this.f4177g.b();
            while (true) {
                if (aVar != null) {
                    hVarA = aVar.a(true);
                    if (hVarA == null) {
                        hVarA = (h) this.f4177g.d();
                        if (hVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    hVarA = (h) this.f4177g.d();
                    if (hVarA == null && (hVarA = (h) this.f4178h.d()) == null) {
                        break;
                    }
                }
                try {
                    hVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (aVar != null) {
                aVar.h(5);
            }
            f4169j.set(this, 0L);
            f4170k.set(this, 0L);
        }
    }

    public final boolean d(long j4) {
        int i4 = ((int) (2097151 & j4)) - ((int) ((j4 & 4398044413952L) >> 21));
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = this.f4173c;
        if (i4 < i5) {
            int iA = a();
            if (iA == 1 && i5 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        z1.c cVar;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f4169j;
            long j4 = atomicLongFieldUpdater.get(this);
            a aVar = (a) this.f4179i.b((int) (2097151 & j4));
            if (aVar == null) {
                aVar = null;
            } else {
                long j5 = (2097152 + j4) & (-2097152);
                Object objC = aVar.c();
                while (true) {
                    cVar = f4172m;
                    if (objC == cVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a aVar2 = (a) objC;
                    iB = aVar2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = aVar2.c();
                }
                if (iB >= 0 && atomicLongFieldUpdater.compareAndSet(this, j4, j5 | ((long) iB))) {
                    aVar.g(cVar);
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.f4160k.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, j.f4194g, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        p pVar = this.f4179i;
        int iA = pVar.a();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 1; i9 < iA; i9++) {
            a aVar = (a) pVar.b(i9);
            if (aVar != null) {
                l lVar = aVar.f4161c;
                lVar.getClass();
                int i10 = l.f4197b.get(lVar) != null ? (l.f4198c.get(lVar) - l.f4199d.get(lVar)) + 1 : l.f4198c.get(lVar) - l.f4199d.get(lVar);
                int iA2 = r.h.a(aVar.f4163e);
                if (iA2 == 0) {
                    i4++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i10);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iA2 == 1) {
                    i5++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i10);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iA2 == 2) {
                    i6++;
                } else if (iA2 == 3) {
                    i7++;
                    if (i10 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i10);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iA2 == 4) {
                    i8++;
                }
            }
        }
        long j4 = f4170k.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f4176f);
        sb4.append('@');
        sb4.append(k3.p.h(this));
        sb4.append("[Pool Size {core = ");
        int i11 = this.f4173c;
        sb4.append(i11);
        sb4.append(", max = ");
        sb4.append(this.f4174d);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i4);
        sb4.append(", blocking = ");
        sb4.append(i5);
        sb4.append(", parked = ");
        sb4.append(i6);
        sb4.append(", dormant = ");
        sb4.append(i7);
        sb4.append(", terminated = ");
        sb4.append(i8);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f4177g.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f4178h.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j4));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j4) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i11 - ((int) ((j4 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
