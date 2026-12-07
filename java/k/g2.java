package k;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g2 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f2742d;

    public /* synthetic */ g2(n2 n2Var, int i4) {
        this.f2741c = i4;
        this.f2742d = n2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f2741c;
        n2 n2Var = this.f2742d;
        switch (i4) {
            case 1:
                a2 a2Var = n2Var.f2818c;
                if (a2Var != null) {
                    a2Var.setListSelectionHidden(true);
                    a2Var.requestLayout();
                }
                break;
            default:
                a2 a2Var2 = n2Var.f2818c;
                if (a2Var2 != null) {
                    WeakHashMap weakHashMap = k0.w0.f3122a;
                    if (k0.i0.b(a2Var2) && n2Var.f2818c.getCount() > n2Var.f2818c.getChildCount() && n2Var.f2818c.getChildCount() <= n2Var.f2828m) {
                        n2Var.f2841z.setInputMethodMode(2);
                        n2Var.c();
                        break;
                    }
                }
                break;
        }
    }
}
