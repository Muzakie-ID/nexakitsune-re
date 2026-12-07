package p3;

import d3.m;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f4160k = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f4161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f4162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4167i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f4168j;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    public a(b bVar, int i4) {
        this.f4168j = bVar;
        setDaemon(true);
        this.f4161c = new l();
        this.f4162d = new m();
        this.f4163e = 4;
        this.nextParkedWorker = b.f4172m;
        e3.e.f1355c.getClass();
        this.f4166h = e3.e.f1356d.a().nextInt();
        f(i4);
    }

    public final h a(boolean z3) {
        h hVarE;
        h hVarE2;
        long j4;
        int i4 = this.f4163e;
        b bVar = this.f4168j;
        h hVar = null;
        l lVar = this.f4161c;
        if (i4 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f4170k;
            do {
                j4 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j4) >> 42)) == 0) {
                    lVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f4197b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 == null || hVar2.f4186d.f2016a != 1) {
                            int i5 = l.f4199d.get(lVar);
                            int i6 = l.f4198c.get(lVar);
                            while (i5 != i6 && l.f4200e.get(lVar) != 0) {
                                i6--;
                                h hVarC = lVar.c(i6, true);
                                if (hVarC != null) {
                                    hVar = hVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(lVar, hVar2, null)) {
                                hVar = hVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(lVar) == hVar2);
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) bVar.f4178h.d();
                    return hVar3 == null ? i(1) : hVar3;
                }
            } while (!b.f4170k.compareAndSet(bVar, j4, j4 - 4398046511104L));
            this.f4163e = 1;
        }
        if (z3) {
            boolean z4 = d(bVar.f4173c * 2) == 0;
            if (z4 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            lVar.getClass();
            h hVarB = (h) l.f4197b.getAndSet(lVar, null);
            if (hVarB == null) {
                hVarB = lVar.b();
            }
            if (hVarB != null) {
                return hVarB;
            }
            if (!z4 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i4) {
        int i5 = this.f4166h;
        int i6 = i5 ^ (i5 << 13);
        int i7 = i6 ^ (i6 >> 17);
        int i8 = i7 ^ (i7 << 5);
        this.f4166h = i8;
        int i9 = i4 - 1;
        return (i9 & i4) == 0 ? i8 & i9 : (i8 & Integer.MAX_VALUE) % i4;
    }

    public final h e() {
        int iD = d(2);
        b bVar = this.f4168j;
        if (iD == 0) {
            h hVar = (h) bVar.f4177g.d();
            return hVar != null ? hVar : (h) bVar.f4178h.d();
        }
        h hVar2 = (h) bVar.f4178h.d();
        return hVar2 != null ? hVar2 : (h) bVar.f4177g.d();
    }

    public final void f(int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4168j.f4176f);
        sb.append("-worker-");
        sb.append(i4 == 0 ? "TERMINATED" : String.valueOf(i4));
        setName(sb.toString());
        this.indexInArray = i4;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i4) {
        int i5 = this.f4163e;
        boolean z3 = i5 == 1;
        if (z3) {
            b.f4170k.addAndGet(this.f4168j, 4398046511104L);
        }
        if (i5 != i4) {
            this.f4163e = i4;
        }
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00df A[SYNTHETIC] */
    public final h i(int i4) {
        int i5;
        h hVarC;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f4170k;
        b bVar = this.f4168j;
        int i6 = (int) (atomicLongFieldUpdater.get(bVar) & 2097151);
        h hVar = null;
        if (i6 < 2) {
            return null;
        }
        int iD = d(i6);
        int i7 = 0;
        long jMin = Long.MAX_VALUE;
        while (i7 < i6) {
            int i8 = iD + 1;
            if (i8 > i6) {
                i8 = 1;
            }
            a aVar = (a) bVar.f4179i.b(i8);
            if (aVar == null || aVar == this) {
                i5 = i8;
            } else {
                l lVar = aVar.f4161c;
                if (i4 != 3) {
                    lVar.getClass();
                    int i9 = l.f4199d.get(lVar);
                    int i10 = l.f4198c.get(lVar);
                    boolean z3 = i4 == 1;
                    while (true) {
                        if (i9 != i10 && (!z3 || l.f4200e.get(lVar) != 0)) {
                            int i11 = i9 + 1;
                            hVarC = lVar.c(i9, z3);
                            if (hVarC != null) {
                                break;
                            }
                            i9 = i11;
                        } else {
                            hVarC = hVar;
                            break;
                        }
                    }
                } else {
                    hVarC = lVar.b();
                }
                m mVar = this.f4162d;
                if (hVarC != null) {
                    mVar.f1320c = hVarC;
                    i5 = i8;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f4197b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 != null) {
                            if (((hVar2.f4186d.f2016a == 1 ? 1 : 2) & i4) != 0) {
                                j.f4193f.getClass();
                                i5 = i8;
                                long jNanoTime = System.nanoTime() - hVar2.f4185c;
                                long j5 = j.f4189b;
                                if (jNanoTime < j5) {
                                    j4 = j5 - jNanoTime;
                                    hVar = null;
                                    break;
                                }
                                while (true) {
                                    hVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(lVar, hVar2, null)) {
                                        mVar.f1320c = hVar2;
                                    } else if (atomicReferenceFieldUpdater.get(lVar) != hVar2) {
                                        i8 = i5;
                                        hVar = null;
                                    }
                                }
                            }
                        }
                        i5 = i8;
                        j4 = -2;
                        break;
                    }
                    if (j4 == -1) {
                        h hVar3 = (h) mVar.f1320c;
                        mVar.f1320c = hVar;
                        return hVar3;
                    }
                    if (j4 > 0) {
                        jMin = Math.min(jMin, j4);
                    }
                }
                j4 = -1;
                if (j4 == -1) {
                    h hVar4 = (h) mVar.f1320c;
                    mVar.f1320c = hVar;
                    return hVar4;
                }
                if (j4 > 0) {
                    jMin = Math.min(jMin, j4);
                }
            }
            i7++;
            iD = i5;
            hVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f4165g = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        int i4;
        loop0: while (true) {
            boolean z3 = false;
            while (true) {
                b bVar = this.f4168j;
                bVar.getClass();
                int i5 = 5;
                if (b.f4171l.get(bVar) != 0 || this.f4163e == 5) {
                    break loop0;
                }
                h hVarA = a(this.f4167i);
                int i6 = 3;
                if (hVarA == null) {
                    this.f4167i = false;
                    if (this.f4165g == 0) {
                        Object obj = this.nextParkedWorker;
                        z1.c cVar = b.f4172m;
                        if (obj != cVar) {
                            f4160k.set(this, -1);
                            while (this.nextParkedWorker != b.f4172m) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4160k;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                b bVar2 = this.f4168j;
                                bVar2.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = b.f4171l;
                                if (atomicIntegerFieldUpdater2.get(bVar2) != 0 || this.f4163e == i5) {
                                    break;
                                }
                                h(i6);
                                Thread.interrupted();
                                if (this.f4164f == 0) {
                                    this.f4164f = System.nanoTime() + this.f4168j.f4175e;
                                }
                                LockSupport.parkNanos(this.f4168j.f4175e);
                                if (System.nanoTime() - this.f4164f >= 0) {
                                    this.f4164f = 0L;
                                    b bVar3 = this.f4168j;
                                    synchronized (bVar3.f4179i) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(bVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = b.f4170k;
                                                if (((int) (atomicLongFieldUpdater2.get(bVar3) & 2097151)) > bVar3.f4173c) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i7 = this.indexInArray;
                                                        f(0);
                                                        bVar3.c(this, i7, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(bVar3) & 2097151);
                                                        if (andDecrement != i7) {
                                                            Object objB = bVar3.f4179i.b(andDecrement);
                                                            g2.j.n(objB);
                                                            a aVar = (a) objB;
                                                            bVar3.f4179i.c(i7, aVar);
                                                            aVar.f(i7);
                                                            bVar3.c(aVar, andDecrement, i7);
                                                        }
                                                        bVar3.f4179i.c(andDecrement, null);
                                                        this.f4163e = 5;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                i5 = 5;
                                i6 = 3;
                            }
                        } else {
                            b bVar4 = this.f4168j;
                            bVar4.getClass();
                            if (this.nextParkedWorker == cVar) {
                                do {
                                    atomicLongFieldUpdater = b.f4169j;
                                    j4 = atomicLongFieldUpdater.get(bVar4);
                                    i4 = this.indexInArray;
                                    this.nextParkedWorker = bVar4.f4179i.b((int) (j4 & 2097151));
                                } while (!atomicLongFieldUpdater.compareAndSet(bVar4, j4, ((j4 + 2097152) & (-2097152)) | ((long) i4)));
                            }
                        }
                    } else {
                        if (z3) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f4165g);
                            this.f4165g = 0L;
                            break;
                        }
                        z3 = true;
                    }
                } else {
                    this.f4165g = 0L;
                    int i8 = hVarA.f4186d.f2016a;
                    this.f4164f = 0L;
                    if (this.f4163e == 3) {
                        this.f4163e = 2;
                    }
                    b bVar5 = this.f4168j;
                    if (i8 != 0 && h(2) && !bVar5.e() && !bVar5.d(b.f4170k.get(bVar5))) {
                        bVar5.e();
                    }
                    bVar5.getClass();
                    try {
                        hVarA.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                    }
                    if (i8 != 0) {
                        b.f4170k.addAndGet(bVar5, -2097152L);
                        if (this.f4163e == 5) {
                            break;
                        }
                        this.f4163e = 4;
                        break;
                    }
                    break;
                }
            }
        }
        h(5);
    }
}
