package z0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d1 f5098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f5099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f5100e;

    public e(d1 d1Var, d1 d1Var2, boolean z3, p.b bVar) {
        this.f5098c = d1Var;
        this.f5099d = d1Var2;
        this.f5100e = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0.a(this.f5098c.f5092c, this.f5099d.f5092c, this.f5100e);
    }
}
