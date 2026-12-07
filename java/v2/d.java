package v2;

import c3.p;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements j, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f4769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f4770d;

    public d(h hVar, j jVar) {
        g2.j.q(jVar, "left");
        g2.j.q(hVar, "element");
        this.f4769c = jVar;
        this.f4770d = hVar;
    }

    @Override // v2.j
    public final Object b(Object obj, p pVar) {
        return pVar.e(this.f4769c.b(obj, pVar), this.f4770d);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                dVar.getClass();
                int i4 = 2;
                d dVar2 = dVar;
                int i5 = 2;
                while (true) {
                    j jVar = dVar2.f4769c;
                    dVar2 = jVar instanceof d ? (d) jVar : null;
                    if (dVar2 == null) {
                        break;
                    }
                    i5++;
                }
                d dVar3 = this;
                while (true) {
                    j jVar2 = dVar3.f4769c;
                    dVar3 = jVar2 instanceof d ? (d) jVar2 : null;
                    if (dVar3 == null) {
                        break;
                    }
                    i4++;
                }
                if (i5 == i4) {
                    d dVar4 = this;
                    while (true) {
                        h hVar = dVar4.f4770d;
                        if (!g2.j.d(dVar.h(hVar.getKey()), hVar)) {
                            break;
                        }
                        j jVar3 = dVar4.f4769c;
                        if (jVar3 instanceof d) {
                            dVar4 = (d) jVar3;
                        } else {
                            g2.j.o(jVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                            h hVar2 = (h) jVar3;
                            if (g2.j.d(dVar.h(hVar2.getKey()), hVar2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // v2.j
    public final j g(j jVar) {
        return g2.j.u0(this, jVar);
    }

    @Override // v2.j
    public final h h(i iVar) {
        g2.j.q(iVar, "key");
        d dVar = this;
        while (true) {
            h hVarH = dVar.f4770d.h(iVar);
            if (hVarH != null) {
                return hVarH;
            }
            j jVar = dVar.f4769c;
            if (!(jVar instanceof d)) {
                return jVar.h(iVar);
            }
            dVar = (d) jVar;
        }
    }

    public final int hashCode() {
        return this.f4770d.hashCode() + this.f4769c.hashCode();
    }

    @Override // v2.j
    public final j i(i iVar) {
        g2.j.q(iVar, "key");
        h hVar = this.f4770d;
        h hVarH = hVar.h(iVar);
        j jVar = this.f4769c;
        if (hVarH != null) {
            return jVar;
        }
        j jVarI = jVar.i(iVar);
        if (jVarI == jVar) {
            return this;
        }
        return jVarI == k.f4773c ? hVar : new d(hVar, jVarI);
    }

    public final String toString() {
        return "[" + ((String) b("", c.f4766e)) + ']';
    }
}
