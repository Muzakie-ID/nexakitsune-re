package o3;

/* JADX INFO: loaded from: classes.dex */
public class q extends k3.a implements x2.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v2.e f3953f;

    public q(v2.e eVar, v2.j jVar) {
        super(jVar, true);
        this.f3953f = eVar;
    }

    @Override // k3.r0
    public final boolean E() {
        return true;
    }

    @Override // x2.d
    public final x2.d c() {
        v2.e eVar = this.f3953f;
        if (eVar instanceof x2.d) {
            return (x2.d) eVar;
        }
        return null;
    }

    @Override // k3.r0
    public void k(Object obj) {
        a.b(g2.j.W(this.f3953f), e2.a.a0(obj), null);
    }

    @Override // k3.r0
    public void l(Object obj) {
        this.f3953f.f(e2.a.a0(obj));
    }
}
