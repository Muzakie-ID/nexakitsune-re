package k0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class d2 extends c2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d0.c f3046n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d0.c f3047o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d0.c f3048p;

    public d2(h2 h2Var, WindowInsets windowInsets) {
        super(h2Var, windowInsets);
        this.f3046n = null;
        this.f3047o = null;
        this.f3048p = null;
    }

    @Override // k0.f2
    public d0.c g() {
        if (this.f3047o == null) {
            this.f3047o = d0.c.c(this.f3018c.getMandatorySystemGestureInsets());
        }
        return this.f3047o;
    }

    @Override // k0.f2
    public d0.c i() {
        if (this.f3046n == null) {
            this.f3046n = d0.c.c(this.f3018c.getSystemGestureInsets());
        }
        return this.f3046n;
    }

    @Override // k0.f2
    public d0.c k() {
        if (this.f3048p == null) {
            this.f3048p = d0.c.c(this.f3018c.getTappableElementInsets());
        }
        return this.f3048p;
    }

    @Override // k0.a2, k0.f2
    public h2 l(int i4, int i5, int i6, int i7) {
        return h2.g(null, this.f3018c.inset(i4, i5, i6, i7));
    }

    @Override // k0.b2, k0.f2
    public void q(d0.c cVar) {
    }
}
