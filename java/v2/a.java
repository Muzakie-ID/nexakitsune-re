package v2;

import c3.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f4763c;

    public a(i iVar) {
        this.f4763c = iVar;
    }

    @Override // v2.j
    public final Object b(Object obj, p pVar) {
        return pVar.e(obj, this);
    }

    @Override // v2.j
    public final j g(j jVar) {
        g2.j.q(jVar, "context");
        return g2.j.u0(this, jVar);
    }

    @Override // v2.h
    public final i getKey() {
        return this.f4763c;
    }

    @Override // v2.j
    public h h(i iVar) {
        return e2.a.v(this, iVar);
    }

    @Override // v2.j
    public j i(i iVar) {
        return e2.a.P(this, iVar);
    }
}
