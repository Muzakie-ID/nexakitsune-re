package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class p implements s, k3.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v2.j f534d;

    public p(n nVar, v2.j jVar) {
        g2.j.q(jVar, "coroutineContext");
        this.f533c = nVar;
        this.f534d = jVar;
        if (((w) nVar).f546d == m.f515c) {
            e2.a.i(jVar, null);
        }
    }

    @Override // androidx.lifecycle.s
    public final void a(u uVar, l lVar) {
        n nVar = this.f533c;
        if (((w) nVar).f546d.compareTo(m.f515c) <= 0) {
            nVar.b(this);
            e2.a.i(this.f534d, null);
        }
    }

    @Override // k3.n
    public final v2.j e() {
        return this.f534d;
    }
}
