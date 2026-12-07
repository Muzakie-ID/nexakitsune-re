package k3;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends n0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r0 f3400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p0 f3401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f3402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3403j;

    public o0(r0 r0Var, p0 p0Var, d dVar, Object obj) {
        this.f3400g = r0Var;
        this.f3401h = p0Var;
        this.f3402i = dVar;
        this.f3403j = obj;
    }

    @Override // c3.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        k((Throwable) obj);
        return s2.g.f4412a;
    }

    @Override // k3.n0
    public final void k(Throwable th) {
        r0 r0Var = this.f3400g;
        r0Var.getClass();
        d dVarH = r0.H(this.f3402i);
        p0 p0Var = this.f3401h;
        Object obj = this.f3403j;
        if (dVarH != null) {
            while (g2.j.X(dVarH.f3368g, false, new o0(r0Var, p0Var, dVarH, obj), 1) == v0.f3439c) {
                dVarH = r0.H(dVarH);
                if (dVarH == null) {
                }
            }
            return;
        }
        r0Var.k(r0Var.s(p0Var, obj));
    }
}
