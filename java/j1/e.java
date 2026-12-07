package j1;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class e extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2503a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f2504b;

    public e(ViewGroup viewGroup) {
        this.f2504b = viewGroup;
    }

    @Override // j1.q
    public final void b(r rVar) {
        if (!this.f2503a) {
            e2.a.k0(this.f2504b, false);
        }
        rVar.v(this);
    }

    @Override // j1.s, j1.q
    public final void c() {
        e2.a.k0(this.f2504b, false);
    }

    @Override // j1.s, j1.q
    public final void d() {
        e2.a.k0(this.f2504b, true);
    }

    @Override // j1.s, j1.q
    public final void e() {
        e2.a.k0(this.f2504b, false);
        this.f2503a = true;
    }
}
