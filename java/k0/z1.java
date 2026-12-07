package k0;

/* JADX INFO: loaded from: classes.dex */
public abstract class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h2 f3139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d0.c[] f3140b;

    public z1() {
        this(new h2());
    }

    public final void a() {
        d0.c[] cVarArr = this.f3140b;
        if (cVarArr != null) {
            d0.c cVarF = cVarArr[g2.j.V(1)];
            d0.c cVarF2 = this.f3140b[g2.j.V(2)];
            h2 h2Var = this.f3139a;
            if (cVarF2 == null) {
                cVarF2 = h2Var.f3068a.f(2);
            }
            if (cVarF == null) {
                cVarF = h2Var.f3068a.f(1);
            }
            g(d0.c.a(cVarF, cVarF2));
            d0.c cVar = this.f3140b[g2.j.V(16)];
            if (cVar != null) {
                f(cVar);
            }
            d0.c cVar2 = this.f3140b[g2.j.V(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            d0.c cVar3 = this.f3140b[g2.j.V(64)];
            if (cVar3 != null) {
                h(cVar3);
            }
        }
    }

    public abstract h2 b();

    public void c(int i4, d0.c cVar) {
        if (this.f3140b == null) {
            this.f3140b = new d0.c[9];
        }
        for (int i5 = 1; i5 <= 256; i5 <<= 1) {
            if ((i4 & i5) != 0) {
                this.f3140b[g2.j.V(i5)] = cVar;
            }
        }
    }

    public void d(d0.c cVar) {
    }

    public abstract void e(d0.c cVar);

    public void f(d0.c cVar) {
    }

    public abstract void g(d0.c cVar);

    public void h(d0.c cVar) {
    }

    public z1(h2 h2Var) {
        this.f3139a = h2Var;
    }
}
