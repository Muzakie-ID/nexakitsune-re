package x2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import v2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f4994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient v2.e f4995e;

    public c(v2.e eVar, j jVar) {
        super(eVar);
        this.f4994d = jVar;
    }

    @Override // v2.e
    public final j d() {
        j jVar = this.f4994d;
        g2.j.n(jVar);
        return jVar;
    }

    @Override // x2.a
    public final void i() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        v2.e eVar = this.f4995e;
        if (eVar != null && eVar != this) {
            j jVar = this.f4994d;
            g2.j.n(jVar);
            v2.h hVarH = jVar.h(v2.f.f4771c);
            g2.j.n(hVarH);
            o3.e eVar2 = (o3.e) eVar;
            do {
                atomicReferenceFieldUpdater = o3.e.f3928j;
            } while (atomicReferenceFieldUpdater.get(eVar2) == o3.a.f3922c);
            atomicReferenceFieldUpdater.get(eVar2);
        }
        this.f4995e = b.f4993c;
    }

    public c(v2.e eVar) {
        this(eVar, eVar != null ? eVar.d() : null);
    }
}
