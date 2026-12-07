package k3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends o3.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o3.h f3427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o3.h f3428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f3429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3430e;

    public q0(o3.h hVar, r0 r0Var, Object obj) {
        this.f3429d = r0Var;
        this.f3430e = obj;
        this.f3427b = hVar;
    }

    @Override // o3.b
    public final void b(Object obj, Object obj2) {
        o3.h hVar = (o3.h) obj;
        boolean z3 = obj2 == null;
        o3.h hVar2 = this.f3427b;
        o3.h hVar3 = z3 ? hVar2 : this.f3428c;
        if (hVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o3.h.f3939c;
            while (!atomicReferenceFieldUpdater.compareAndSet(hVar, this, hVar3)) {
                if (atomicReferenceFieldUpdater.get(hVar) != this) {
                    return;
                }
            }
            if (z3) {
                o3.h hVar4 = this.f3428c;
                g2.j.n(hVar4);
                hVar2.f(hVar4);
            }
        }
    }

    @Override // o3.b
    public final z1.c c(Object obj) {
        if (this.f3429d.z() == this.f3430e) {
            return null;
        }
        return o3.a.f3923d;
    }
}
