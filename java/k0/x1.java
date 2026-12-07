package k0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class x1 extends z1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f3135c;

    public x1() {
        this.f3135c = androidx.lifecycle.i0.f();
    }

    @Override // k0.z1
    public h2 b() {
        a();
        h2 h2VarG = h2.g(null, this.f3135c.build());
        h2VarG.f3068a.o(this.f3140b);
        return h2VarG;
    }

    @Override // k0.z1
    public void d(d0.c cVar) {
        this.f3135c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // k0.z1
    public void e(d0.c cVar) {
        this.f3135c.setStableInsets(cVar.d());
    }

    @Override // k0.z1
    public void f(d0.c cVar) {
        this.f3135c.setSystemGestureInsets(cVar.d());
    }

    @Override // k0.z1
    public void g(d0.c cVar) {
        this.f3135c.setSystemWindowInsets(cVar.d());
    }

    @Override // k0.z1
    public void h(d0.c cVar) {
        this.f3135c.setTappableElementInsets(cVar.d());
    }

    public x1(h2 h2Var) {
        WindowInsets.Builder builderF;
        super(h2Var);
        WindowInsets windowInsetsF = h2Var.f();
        if (windowInsetsF != null) {
            builderF = androidx.lifecycle.i0.g(windowInsetsF);
        } else {
            builderF = androidx.lifecycle.i0.f();
        }
        this.f3135c = builderF;
    }
}
