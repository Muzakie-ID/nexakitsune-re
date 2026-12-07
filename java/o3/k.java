package o3;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3944e = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_next");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f3945f = AtomicLongFieldUpdater.newUpdater(k.class, "_state");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final z1.c f3946g = new z1.c(4, "REMOVE_FROZEN");
    private volatile Object _next;
    private volatile long _state;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceArray f3950d;

    public k(int i4, boolean z3) {
        this.f3947a = i4;
        this.f3948b = z3;
        int i5 = i4 - 1;
        this.f3949c = i5;
        this.f3950d = new AtomicReferenceArray(i4);
        if (i5 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if ((i4 & i5) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3945f;
            long j4 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j4) != 0) {
                return (j4 & 2305843009213693952L) != 0 ? 2 : 1;
            }
            int i4 = (int) (1073741823 & j4);
            int i5 = (int) ((1152921503533105152L & j4) >> 30);
            int i6 = this.f3949c;
            if (((i5 + 2) & i6) == (i4 & i6)) {
                return 1;
            }
            boolean z3 = this.f3948b;
            AtomicReferenceArray atomicReferenceArray = this.f3950d;
            if (!z3 && atomicReferenceArray.get(i5 & i6) != null) {
                int i7 = this.f3947a;
                if (i7 < 1024 || ((i5 - i4) & 1073741823) > (i7 >> 1)) {
                    return 1;
                }
            } else if (f3945f.compareAndSet(this, j4, ((-1152921503533105153L) & j4) | (((long) ((i5 + 1) & 1073741823)) << 30))) {
                atomicReferenceArray.set(i5 & i6, obj);
                k kVarC = this;
                while ((atomicLongFieldUpdater.get(kVarC) & 1152921504606846976L) != 0) {
                    kVarC = kVarC.c();
                    AtomicReferenceArray atomicReferenceArray2 = kVarC.f3950d;
                    int i8 = kVarC.f3949c & i5;
                    Object obj2 = atomicReferenceArray2.get(i8);
                    if ((obj2 instanceof j) && ((j) obj2).f3943a == i5) {
                        atomicReferenceArray2.set(i8, obj);
                    } else {
                        kVarC = null;
                    }
                    if (kVarC == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        do {
            atomicLongFieldUpdater = f3945f;
            j4 = atomicLongFieldUpdater.get(this);
            if ((j4 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j4) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j4, 2305843009213693952L | j4));
        return true;
    }

    public final k c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        while (true) {
            atomicLongFieldUpdater = f3945f;
            j4 = atomicLongFieldUpdater.get(this);
            if ((j4 & 1152921504606846976L) != 0) {
                break;
            }
            long j5 = j4 | 1152921504606846976L;
            if (atomicLongFieldUpdater.compareAndSet(this, j4, j5)) {
                j4 = j5;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3944e;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            if (kVar != null) {
                return kVar;
            }
            k kVar2 = new k(this.f3947a * 2, this.f3948b);
            int i4 = (int) (1073741823 & j4);
            int i5 = (int) ((1152921503533105152L & j4) >> 30);
            while (true) {
                int i6 = this.f3949c;
                int i7 = i4 & i6;
                if (i7 == (i6 & i5)) {
                    break;
                }
                Object jVar = this.f3950d.get(i7);
                if (jVar == null) {
                    jVar = new j(i4);
                }
                kVar2.f3950d.set(kVar2.f3949c & i4, jVar);
                i4++;
            }
            atomicLongFieldUpdater.set(kVar2, (-1152921504606846977L) & j4);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, kVar2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3945f;
            long j4 = atomicLongFieldUpdater.get(this);
            if ((j4 & 1152921504606846976L) != 0) {
                return f3946g;
            }
            int i4 = (int) (j4 & 1073741823);
            int i5 = this.f3949c;
            int i6 = i4 & i5;
            if ((((int) ((1152921503533105152L & j4) >> 30)) & i5) == i6) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.f3950d;
            Object obj = atomicReferenceArray.get(i6);
            boolean z3 = this.f3948b;
            if (obj == null) {
                if (z3) {
                    return null;
                }
            } else {
                if (obj instanceof j) {
                    return null;
                }
                long j5 = (i4 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(this, j4, (j4 & (-1073741824)) | j5)) {
                    atomicReferenceArray.set(i6, null);
                    return obj;
                }
                if (z3) {
                    k kVarC = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3945f;
                        long j6 = atomicLongFieldUpdater2.get(kVarC);
                        int i7 = (int) (j6 & 1073741823);
                        if ((j6 & 1152921504606846976L) != 0) {
                            kVarC = kVarC.c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(kVarC, j6, (j6 & (-1073741824)) | j5)) {
                                kVarC.f3950d.set(kVarC.f3949c & i7, null);
                                kVarC = null;
                            } else {
                                continue;
                            }
                        }
                        if (kVarC == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
