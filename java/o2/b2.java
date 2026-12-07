package o2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b2 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f3653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3654e;

    public /* synthetic */ b2(e2 e2Var, int i4, int i5) {
        this.f3652c = i5;
        this.f3653d = e2Var;
        this.f3654e = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f3652c;
        int i5 = this.f3654e;
        e2 e2Var = this.f3653d;
        switch (i4) {
            case 0:
                g2.j.q(e2Var, "this$0");
                f1.m0 m0Var = e2Var.f1707a;
                m0Var.d(i5);
                m0Var.d(e2Var.f3696g);
                break;
            default:
                g2.j.q(e2Var, "this$0");
                f1.m0 m0Var2 = e2Var.f1707a;
                m0Var2.d(i5);
                m0Var2.d(e2Var.f3696g);
                break;
        }
    }
}
