package p2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l extends d3.f implements c3.l {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c3.l f4089k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f fVar) {
        super(d3.g.class, "lapor", "unduh$lapor(Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V");
        this.f4089k = fVar;
    }

    @Override // c3.l
    public final Object c(Object obj) {
        String str = (String) obj;
        g2.j.q(str, "p0");
        c3.l lVar = this.f4089k;
        if (lVar != null) {
            try {
                lVar.c(str);
            } catch (Exception unused) {
            }
        }
        return s2.g.f4412a;
    }
}
