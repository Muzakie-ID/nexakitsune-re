package k3;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends o3.q implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3367g;

    /* JADX WARN: Illegal instructions before constructor call */
    public c1(long j4, d1 d1Var) {
        v2.j jVar = d1Var.f4994d;
        g2.j.n(jVar);
        super(d1Var, jVar);
        this.f3367g = j4;
    }

    @Override // k3.a, k3.r0
    public final String G() {
        return super.G() + "(timeMillis=" + this.f3367g + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        v2.h hVarH = this.f3357e.h(v2.f.f4771c);
        if ((hVarH instanceof s ? (s) hVarH : null) == null) {
            s sVar = r.f3431a;
        }
        m(new b1("Timed out waiting for " + this.f3367g + " ms", this));
    }
}
