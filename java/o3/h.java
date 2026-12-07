package o3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3939c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_next");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3940d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_prev");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f3941e = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    public final h e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3940d;
            h hVar = (h) atomicReferenceFieldUpdater2.get(this);
            h hVar2 = hVar;
            while (true) {
                h hVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f3939c;
                    obj = atomicReferenceFieldUpdater.get(hVar2);
                    if (obj == this) {
                        if (hVar == hVar2) {
                            return hVar2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, hVar, hVar2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != hVar) {
                                break;
                            }
                        }
                        return hVar2;
                    }
                    if (i()) {
                        return null;
                    }
                    if (obj == null) {
                        return hVar2;
                    }
                    if (obj instanceof n) {
                        ((n) obj).a(hVar2);
                        break;
                    }
                    if (!(obj instanceof o)) {
                        g2.j.o(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        hVar3 = hVar2;
                        hVar2 = (h) obj;
                    } else {
                        if (hVar3 != null) {
                            break;
                        }
                        hVar2 = (h) atomicReferenceFieldUpdater2.get(hVar2);
                    }
                }
                h hVar4 = ((o) obj).f3952a;
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar3, hVar2, hVar4)) {
                    if (atomicReferenceFieldUpdater.get(hVar3) != hVar2) {
                        break;
                    }
                }
                hVar2 = hVar3;
            }
        }
    }

    public final void f(h hVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3940d;
            h hVar2 = (h) atomicReferenceFieldUpdater.get(hVar);
            if (g() != hVar) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(hVar, hVar2, this)) {
                    if (i()) {
                        hVar.e();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(hVar) == hVar2);
        }
    }

    public final Object g() {
        while (true) {
            Object obj = f3939c.get(this);
            if (!(obj instanceof n)) {
                return obj;
            }
            ((n) obj).a(this);
        }
    }

    public final h h() {
        h hVar;
        Object objG = g();
        o oVar = objG instanceof o ? (o) objG : null;
        if (oVar != null && (hVar = oVar.f3952a) != null) {
            return hVar;
        }
        g2.j.o(objG, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (h) objG;
    }

    public boolean i() {
        return g() instanceof o;
    }

    public String toString() {
        return new g(this) + '@' + k3.p.h(this);
    }
}
