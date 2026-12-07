package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements u {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h0 f503i = new h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f505b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f508e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f506c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f507d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w f509f = new w(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a.d f510g = new a.d(6, this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g0 f511h = new g0(this);

    public final void b() {
        int i4 = this.f505b + 1;
        this.f505b = i4;
        if (i4 == 1) {
            if (this.f506c) {
                this.f509f.e(l.ON_RESUME);
                this.f506c = false;
            } else {
                Handler handler = this.f508e;
                g2.j.n(handler);
                handler.removeCallbacks(this.f510g);
            }
        }
    }

    @Override // androidx.lifecycle.u
    public final w h() {
        return this.f509f;
    }
}
