package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class o extends x2.i implements c3.p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f528h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, v2.e eVar) {
        super(eVar);
        this.f528h = pVar;
    }

    @Override // x2.a
    public final v2.e a(Object obj, v2.e eVar) {
        o oVar = new o(this.f528h, eVar);
        oVar.f527g = obj;
        return oVar;
    }

    @Override // c3.p
    public final Object e(Object obj, Object obj2) {
        o oVar = (o) a((k3.n) obj, (v2.e) obj2);
        s2.g gVar = s2.g.f4412a;
        oVar.h(gVar);
        return gVar;
    }

    @Override // x2.a
    public final Object h(Object obj) {
        e2.a.m0(obj);
        k3.n nVar = (k3.n) this.f527g;
        p pVar = this.f528h;
        if (((w) pVar.f533c).f546d.compareTo(m.f516d) >= 0) {
            pVar.f533c.a(pVar);
        } else {
            e2.a.i(nVar.e(), null);
        }
        return s2.g.f4412a;
    }
}
