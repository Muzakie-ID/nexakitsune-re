package j1;

/* JADX INFO: loaded from: classes.dex */
public final class v extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f2580a;

    @Override // j1.s, j1.q
    public final void a() {
        w wVar = this.f2580a;
        if (wVar.C) {
            return;
        }
        wVar.F();
        wVar.C = true;
    }

    @Override // j1.q
    public final void b(r rVar) {
        w wVar = this.f2580a;
        int i4 = wVar.B - 1;
        wVar.B = i4;
        if (i4 == 0) {
            wVar.C = false;
            wVar.m();
        }
        rVar.v(this);
    }
}
