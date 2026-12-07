package k3;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends o3.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThreadLocal f3379g;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public f1(v2.e eVar, v2.j jVar) {
        g1 g1Var = g1.f3383c;
        super(eVar, jVar.h(g1Var) == null ? jVar.g(g1Var) : jVar);
        this.f3379g = new ThreadLocal();
        if (eVar.d().h(v2.f.f4771c) instanceof k) {
            return;
        }
        Object objC = o3.a.c(jVar, null);
        o3.a.a(jVar, objC);
        P(jVar, objC);
    }

    public final boolean O() {
        boolean z3 = this.threadLocalIsSet && this.f3379g.get() == null;
        this.f3379g.remove();
        return !z3;
    }

    public final void P(v2.j jVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f3379g.set(new s2.a(jVar, obj));
    }

    @Override // o3.q, k3.r0
    public final void l(Object obj) {
        if (this.threadLocalIsSet) {
            s2.a aVar = (s2.a) this.f3379g.get();
            if (aVar != null) {
                o3.a.a((v2.j) aVar.f4404c, aVar.f4405d);
            }
            this.f3379g.remove();
        }
        Object objA0 = e2.a.a0(obj);
        v2.e eVar = this.f3953f;
        v2.j jVarD = eVar.d();
        Object objC = o3.a.c(jVarD, null);
        f1 f1VarN0 = objC != o3.a.f3924e ? g2.j.N0(eVar, jVarD, objC) : null;
        try {
            this.f3953f.f(objA0);
        } finally {
            if (f1VarN0 == null || f1VarN0.O()) {
                o3.a.a(jVarD, objC);
            }
        }
    }
}
