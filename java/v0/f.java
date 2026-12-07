package v0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f4702d;

    public f(g gVar) {
        this.f4702d = gVar;
    }

    @Override // e2.a
    public final void R(Throwable th) {
        ((l) this.f4702d.f1508b).d(th);
    }

    @Override // e2.a
    public final void S(i.h hVar) {
        g gVar = this.f4702d;
        gVar.f4704d = hVar;
        i.h hVar2 = gVar.f4704d;
        g2.e eVar = new g2.e(12);
        Object obj = gVar.f1508b;
        e eVar2 = ((l) obj).f4717h;
        ((l) obj).getClass();
        gVar.f4703c = new s(hVar2, eVar, eVar2);
        ((l) gVar.f1508b).e();
    }
}
