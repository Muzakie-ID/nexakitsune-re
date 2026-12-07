package z0;

/* JADX INFO: loaded from: classes.dex */
public final class a1 implements androidx.lifecycle.i, g1.g, androidx.lifecycle.u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.t0 f5053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.w f5054b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g1.f f5055c = null;

    public a1(androidx.lifecycle.t0 t0Var) {
        this.f5053a = t0Var;
    }

    @Override // g1.g
    public final g1.e a() {
        c();
        return this.f5055c.f2010b;
    }

    public final void b(androidx.lifecycle.l lVar) {
        this.f5054b.e(lVar);
    }

    public final void c() {
        if (this.f5054b == null) {
            this.f5054b = new androidx.lifecycle.w(this);
            this.f5055c = new g1.f(this);
        }
    }

    @Override // androidx.lifecycle.i
    public final b1.b d() {
        return b1.a.f633b;
    }

    @Override // androidx.lifecycle.u0
    public final androidx.lifecycle.t0 f() {
        c();
        return this.f5053a;
    }

    @Override // androidx.lifecycle.u
    public final androidx.lifecycle.w h() {
        c();
        return this.f5054b;
    }
}
