package k3;

/* JADX INFO: loaded from: classes.dex */
public final class x extends n0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f3440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3441h;

    public x(int i4, Object obj) {
        this.f3440g = i4;
        this.f3441h = obj;
    }

    @Override // c3.l
    public final /* bridge */ /* synthetic */ Object c(Object obj) {
        s2.g gVar = s2.g.f4412a;
        switch (this.f3440g) {
            case 0:
                k((Throwable) obj);
                break;
            default:
                k((Throwable) obj);
                break;
        }
        return gVar;
    }

    @Override // k3.n0
    public final void k(Throwable th) {
        int i4 = this.f3440g;
        Object obj = this.f3441h;
        switch (i4) {
            case 0:
                ((w) obj).b();
                break;
            default:
                ((c3.l) obj).c(th);
                break;
        }
    }
}
