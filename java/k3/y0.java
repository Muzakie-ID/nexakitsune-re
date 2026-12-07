package k3;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends r0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(k0 k0Var) {
        super(true);
        boolean z3 = true;
        C(k0Var);
        c cVarY = y();
        d dVar = cVarY instanceof d ? (d) cVarY : null;
        if (dVar == null) {
            z3 = false;
            break;
        }
        r0 r0VarJ = dVar.j();
        while (!r0VarJ.v()) {
            c cVarY2 = r0VarJ.y();
            d dVar2 = cVarY2 instanceof d ? (d) cVarY2 : null;
            if (dVar2 == null) {
                z3 = false;
                break;
            }
            r0VarJ = dVar2.j();
        }
        this.f3443e = z3;
    }

    @Override // k3.r0
    public final boolean p(Throwable th) {
        return false;
    }

    @Override // k3.r0
    public final boolean v() {
        return this.f3443e;
    }

    @Override // k3.r0
    public final /* bridge */ /* synthetic */ boolean w() {
        return true;
    }
}
