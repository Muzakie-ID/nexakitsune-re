package i;

import android.view.View;
import k.b4;
import k0.k1;

/* JADX INFO: loaded from: classes.dex */
public final class m extends e2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2243g;

    public m(n nVar) {
        this.f2240d = 0;
        this.f2243g = nVar;
        this.f2241e = false;
        this.f2242f = 0;
    }

    @Override // k0.k1
    public final void a() {
        int i4 = this.f2240d;
        Object obj = this.f2243g;
        switch (i4) {
            case 0:
                int i5 = this.f2242f + 1;
                this.f2242f = i5;
                n nVar = (n) obj;
                if (i5 == nVar.f2244a.size()) {
                    k1 k1Var = nVar.f2247d;
                    if (k1Var != null) {
                        k1Var.a();
                    }
                    this.f2242f = 0;
                    this.f2241e = false;
                    nVar.f2248e = false;
                }
                break;
            default:
                if (!this.f2241e) {
                    ((b4) obj).f2640a.setVisibility(this.f2242f);
                }
                break;
        }
    }

    @Override // e2.a, k0.k1
    public final void b(View view) {
        switch (this.f2240d) {
            case 1:
                this.f2241e = true;
                break;
        }
    }

    @Override // e2.a, k0.k1
    public final void c() {
        int i4 = this.f2240d;
        Object obj = this.f2243g;
        switch (i4) {
            case 0:
                if (!this.f2241e) {
                    this.f2241e = true;
                    k1 k1Var = ((n) obj).f2247d;
                    if (k1Var != null) {
                        k1Var.c();
                    }
                    break;
                }
                break;
            default:
                ((b4) obj).f2640a.setVisibility(0);
                break;
        }
    }

    public m(b4 b4Var, int i4) {
        this.f2240d = 1;
        this.f2243g = b4Var;
        this.f2242f = i4;
        this.f2241e = false;
    }
}
