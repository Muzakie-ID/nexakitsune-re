package f;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import java.util.WeakHashMap;
import k.b2;
import k.r1;
import k0.h2;
import k0.w1;
import k0.x1;
import k0.y1;
import k0.z1;

/* JADX INFO: loaded from: classes.dex */
public final class t implements k0.t, b2, r1, j.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f1512b;

    public /* synthetic */ t(g0 g0Var, int i4) {
        this.f1511a = i4;
        this.f1512b = g0Var;
    }

    @Override // j.b0
    public final void a(j.o oVar, boolean z3) {
        f0 f0Var;
        int i4 = this.f1511a;
        g0 g0Var = this.f1512b;
        switch (i4) {
            case 3:
                g0Var.s(oVar);
                break;
            default:
                j.o oVarK = oVar.k();
                int i5 = 0;
                boolean z4 = oVarK != oVar;
                if (z4) {
                    oVar = oVarK;
                }
                f0[] f0VarArr = g0Var.L;
                int length = f0VarArr != null ? f0VarArr.length : 0;
                while (true) {
                    if (i5 >= length) {
                        f0Var = null;
                    } else {
                        f0Var = f0VarArr[i5];
                        if (f0Var == null || f0Var.f1404h != oVar) {
                            i5++;
                        }
                    }
                }
                if (f0Var != null) {
                    if (!z4) {
                        g0Var.t(f0Var, z3);
                    } else {
                        g0Var.r(f0Var.f1397a, f0Var, oVarK);
                        g0Var.t(f0Var, true);
                    }
                }
                break;
        }
    }

    @Override // j.b0
    public final boolean f(j.o oVar) {
        Window.Callback callback;
        int i4 = this.f1511a;
        g0 g0Var = this.f1512b;
        switch (i4) {
            case 3:
                Window.Callback callback2 = g0Var.f1426l.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, oVar);
                }
                break;
            default:
                if (oVar == oVar.k() && g0Var.F && (callback = g0Var.f1426l.getCallback()) != null && !g0Var.Q) {
                    callback.onMenuOpened(108, oVar);
                }
                break;
        }
        return true;
    }

    @Override // k0.t
    public final h2 m(View view, h2 h2Var) {
        z1 x1Var;
        int iD = h2Var.d();
        int iL = this.f1512b.L(h2Var, null);
        if (iD != iL) {
            int iB = h2Var.b();
            int iC = h2Var.c();
            int iA = h2Var.a();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                x1Var = new y1(h2Var);
            } else {
                x1Var = i4 >= 29 ? new x1(h2Var) : new w1(h2Var);
            }
            x1Var.g(d0.c.b(iB, iL, iC, iA));
            h2Var = x1Var.b();
        }
        WeakHashMap weakHashMap = k0.w0.f3122a;
        WindowInsets windowInsetsF = h2Var.f();
        if (windowInsetsF == null) {
            return h2Var;
        }
        WindowInsets windowInsetsB = k0.j0.b(view, windowInsetsF);
        return !windowInsetsB.equals(windowInsetsF) ? h2.g(view, windowInsetsB) : h2Var;
    }
}
