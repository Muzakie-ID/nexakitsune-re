package o3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3942a = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_cur");
    private volatile Object _cur = new k(8, false);

    public final boolean a(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3942a;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            int iA = kVar.a(obj);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                k kVarC = kVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, kVar, kVarC) && atomicReferenceFieldUpdater.get(this) == kVar) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3942a;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            if (kVar.b()) {
                return;
            }
            k kVarC = kVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, kVar, kVarC) && atomicReferenceFieldUpdater.get(this) == kVar) {
            }
        }
    }

    public final int c() {
        k kVar = (k) f3942a.get(this);
        kVar.getClass();
        long j4 = k.f3945f.get(kVar);
        return (((int) ((j4 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j4))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3942a;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            Object objD = kVar.d();
            if (objD != k.f3946g) {
                return objD;
            }
            k kVarC = kVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, kVar, kVarC) && atomicReferenceFieldUpdater.get(this) == kVar) {
            }
        }
    }
}
