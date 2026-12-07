package k0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class b2 extends a2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d0.c f3026m;

    public b2(h2 h2Var, WindowInsets windowInsets) {
        super(h2Var, windowInsets);
        this.f3026m = null;
    }

    @Override // k0.f2
    public h2 b() {
        return h2.g(null, this.f3018c.consumeStableInsets());
    }

    @Override // k0.f2
    public h2 c() {
        return h2.g(null, this.f3018c.consumeSystemWindowInsets());
    }

    @Override // k0.f2
    public final d0.c h() {
        if (this.f3026m == null) {
            WindowInsets windowInsets = this.f3018c;
            this.f3026m = d0.c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f3026m;
    }

    @Override // k0.f2
    public boolean m() {
        return this.f3018c.isConsumed();
    }

    @Override // k0.f2
    public void q(d0.c cVar) {
        this.f3026m = cVar;
    }
}
