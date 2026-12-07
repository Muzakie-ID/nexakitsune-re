package k;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u3 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Toolbar f2943d;

    public /* synthetic */ u3(Toolbar toolbar, int i4) {
        this.f2942c = i4;
        this.f2943d = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f2942c;
        Toolbar toolbar = this.f2943d;
        switch (i4) {
            case 0:
                toolbar.o();
                break;
            default:
                x3 x3Var = toolbar.L;
                j.q qVar = x3Var == null ? null : x3Var.f2985b;
                if (qVar != null) {
                    qVar.collapseActionView();
                }
                break;
        }
    }
}
