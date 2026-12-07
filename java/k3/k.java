package k3;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends v2.a implements v2.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f3394d = new j(0);

    public k() {
        super(v2.f.f4771c);
    }

    public abstract void d(v2.j jVar, Runnable runnable);

    public boolean e() {
        return !(this instanceof e1);
    }

    @Override // v2.a, v2.j
    public final v2.h h(v2.i iVar) {
        g2.j.q(iVar, "key");
        if (!(iVar instanceof v2.b)) {
            if (v2.f.f4771c == iVar) {
                return this;
            }
            return null;
        }
        v2.b bVar = (v2.b) iVar;
        v2.i iVar2 = this.f4763c;
        g2.j.q(iVar2, "key");
        if (iVar2 != bVar && bVar.f4765d != iVar2) {
            return null;
        }
        v2.h hVar = (v2.h) bVar.f4764c.c(this);
        if (hVar instanceof v2.h) {
            return hVar;
        }
        return null;
    }

    @Override // v2.a, v2.j
    public final v2.j i(v2.i iVar) {
        g2.j.q(iVar, "key");
        boolean z3 = iVar instanceof v2.b;
        v2.k kVar = v2.k.f4773c;
        if (z3) {
            v2.b bVar = (v2.b) iVar;
            v2.i iVar2 = this.f4763c;
            g2.j.q(iVar2, "key");
            if ((iVar2 == bVar || bVar.f4765d == iVar2) && ((v2.h) bVar.f4764c.c(this)) != null) {
                return kVar;
            }
        } else if (v2.f.f4771c == iVar) {
            return kVar;
        }
        return this;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + p.h(this);
    }
}
