package k3;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends x0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v2.e f3434f;

    public s0(v2.j jVar, c3.p pVar) {
        super(jVar, false);
        this.f3434f = g2.j.B(this, this, pVar);
    }

    @Override // k3.r0
    public final void K() {
        try {
            o3.a.b(g2.j.W(this.f3434f), s2.g.f4412a, null);
        } catch (Throwable th) {
            f(e2.a.s(th));
            throw th;
        }
    }
}
