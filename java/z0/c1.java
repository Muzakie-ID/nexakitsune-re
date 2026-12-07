package z0;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f5081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f5082e;

    public /* synthetic */ c1(e1 e1Var, d1 d1Var, int i4) {
        this.f5080c = i4;
        this.f5082e = e1Var;
        this.f5081d = d1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f5080c;
        d1 d1Var = this.f5081d;
        e1 e1Var = this.f5082e;
        switch (i4) {
            case 0:
                if (e1Var.f5104b.contains(d1Var)) {
                    androidx.lifecycle.x.a(d1Var.f5090a, d1Var.f5092c.E);
                }
                break;
            default:
                e1Var.f5104b.remove(d1Var);
                e1Var.f5105c.remove(d1Var);
                break;
        }
    }
}
