package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s f543b;

    public final void a(u uVar, l lVar) {
        m mVarA = lVar.a();
        m mVar = this.f542a;
        g2.j.q(mVar, "state1");
        if (mVarA.compareTo(mVar) < 0) {
            mVar = mVarA;
        }
        this.f542a = mVar;
        this.f543b.a(uVar, lVar);
        this.f542a = mVarA;
    }
}
