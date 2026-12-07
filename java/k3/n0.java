package k3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class n0 extends o3.h implements w, h0, c3.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r0 f3399f;

    @Override // k3.h0
    public final boolean a() {
        return true;
    }

    @Override // k3.w
    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        r0 r0VarJ = j();
        while (true) {
            Object objZ = r0VarJ.z();
            if (objZ instanceof n0) {
                if (objZ != this) {
                    return;
                }
                y yVar = p.f3420q;
                do {
                    atomicReferenceFieldUpdater2 = r0.f3432c;
                    if (atomicReferenceFieldUpdater2.compareAndSet(r0VarJ, objZ, yVar)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(r0VarJ) == objZ);
            } else {
                if (!(objZ instanceof h0) || ((h0) objZ).getList() == null) {
                    return;
                }
                while (true) {
                    Object objG = g();
                    if (objG instanceof o3.o) {
                        o3.h hVar = ((o3.o) objG).f3952a;
                        return;
                    }
                    if (objG == this) {
                        return;
                    }
                    g2.j.o(objG, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    o3.h hVar2 = (o3.h) objG;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = o3.h.f3941e;
                    o3.o oVar = (o3.o) atomicReferenceFieldUpdater3.get(hVar2);
                    if (oVar == null) {
                        oVar = new o3.o(hVar2);
                        atomicReferenceFieldUpdater3.lazySet(hVar2, oVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = o3.h.f3939c;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objG, oVar)) {
                            hVar2.e();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objG);
                }
            }
        }
    }

    @Override // k3.h0
    public final u0 getList() {
        return null;
    }

    public final r0 j() {
        r0 r0Var = this.f3399f;
        if (r0Var != null) {
            return r0Var;
        }
        g2.j.K0("job");
        throw null;
    }

    public abstract void k(Throwable th);

    @Override // o3.h
    public final String toString() {
        return getClass().getSimpleName() + '@' + p.h(this) + "[job@" + p.h(j()) + ']';
    }
}
