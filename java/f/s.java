package f;

import android.view.ViewGroup;
import java.util.WeakHashMap;
import k0.j1;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f1510d;

    public /* synthetic */ s(g0 g0Var, int i4) {
        this.f1509c = i4;
        this.f1510d = g0Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        ViewGroup viewGroup;
        int i4 = this.f1509c;
        g0 g0Var = this.f1510d;
        switch (i4) {
            case 0:
                if ((1 & g0Var.Z) != 0) {
                    g0Var.w(0);
                }
                if ((g0Var.Z & 4096) != 0) {
                    g0Var.w(108);
                }
                g0Var.Y = false;
                g0Var.Z = 0;
                break;
            default:
                g0Var.f1437w.showAtLocation(g0Var.f1436v, 55, 0, 0);
                j1 j1Var = g0Var.f1439y;
                if (j1Var != null) {
                    j1Var.b();
                }
                if (g0Var.f1440z && (viewGroup = g0Var.A) != null) {
                    WeakHashMap weakHashMap = k0.w0.f3122a;
                    z3 = k0.i0.c(viewGroup);
                }
                if (!z3) {
                    g0Var.f1436v.setAlpha(1.0f);
                    g0Var.f1436v.setVisibility(0);
                } else {
                    g0Var.f1436v.setAlpha(0.0f);
                    j1 j1VarA = k0.w0.a(g0Var.f1436v);
                    j1VarA.a(1.0f);
                    g0Var.f1439y = j1VarA;
                    j1VarA.d(new u(0, this));
                }
                break;
        }
    }
}
