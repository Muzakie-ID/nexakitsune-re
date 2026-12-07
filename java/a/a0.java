package a;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements androidx.lifecycle.s, c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.n f1c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f2d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f3e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f4f;

    public a0(d0 d0Var, androidx.lifecycle.n nVar, z0.d0 d0Var2) {
        g2.j.q(d0Var2, "onBackPressedCallback");
        this.f4f = d0Var;
        this.f1c = nVar;
        this.f2d = d0Var2;
        nVar.a(this);
    }

    @Override // androidx.lifecycle.s
    public final void a(androidx.lifecycle.u uVar, androidx.lifecycle.l lVar) {
        if (lVar != androidx.lifecycle.l.ON_START) {
            if (lVar != androidx.lifecycle.l.ON_STOP) {
                if (lVar == androidx.lifecycle.l.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                b0 b0Var = this.f3e;
                if (b0Var != null) {
                    b0Var.cancel();
                    return;
                }
                return;
            }
        }
        d0 d0Var = this.f4f;
        d0Var.getClass();
        t tVar = this.f2d;
        g2.j.q(tVar, "onBackPressedCallback");
        d0Var.f15b.a(tVar);
        b0 b0Var2 = new b0(d0Var, tVar);
        tVar.f65b.add(b0Var2);
        d0Var.d();
        tVar.f66c = new c0(1, d0Var);
        this.f3e = b0Var2;
    }

    @Override // a.c
    public final void cancel() {
        this.f1c.b(this);
        t tVar = this.f2d;
        tVar.getClass();
        tVar.f65b.remove(this);
        b0 b0Var = this.f3e;
        if (b0Var != null) {
            b0Var.cancel();
        }
        this.f3e = null;
    }
}
