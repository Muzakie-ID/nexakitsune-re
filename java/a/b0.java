package a;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f9c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f10d;

    public b0(d0 d0Var, t tVar) {
        this.f10d = d0Var;
        this.f9c = tVar;
    }

    @Override // a.c
    public final void cancel() {
        d0 d0Var = this.f10d;
        t2.g gVar = d0Var.f15b;
        t tVar = this.f9c;
        gVar.remove(tVar);
        if (g2.j.d(d0Var.f16c, tVar)) {
            tVar.getClass();
            d0Var.f16c = null;
        }
        tVar.getClass();
        tVar.f65b.remove(this);
        c3.a aVar = tVar.f66c;
        if (aVar != null) {
            aVar.a();
        }
        tVar.f66c = null;
    }
}
