package f;

import android.view.MenuItem;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import k0.j1;

/* JADX INFO: loaded from: classes.dex */
public final class v implements i.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.b f1521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f1522b;

    public v(g0 g0Var, i.h hVar) {
        this.f1522b = g0Var;
        this.f1521a = hVar;
    }

    @Override // i.b
    public final boolean a(i.c cVar, MenuItem menuItem) {
        return this.f1521a.a(cVar, menuItem);
    }

    @Override // i.b
    public final boolean b(i.c cVar, j.o oVar) {
        ViewGroup viewGroup = this.f1522b.A;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        k0.j0.c(viewGroup);
        return this.f1521a.b(cVar, oVar);
    }

    @Override // i.b
    public final void d(i.c cVar) {
        this.f1521a.d(cVar);
        g0 g0Var = this.f1522b;
        if (g0Var.f1437w != null) {
            g0Var.f1426l.getDecorView().removeCallbacks(g0Var.f1438x);
        }
        if (g0Var.f1436v != null) {
            j1 j1Var = g0Var.f1439y;
            if (j1Var != null) {
                j1Var.b();
            }
            j1 j1VarA = k0.w0.a(g0Var.f1436v);
            j1VarA.a(0.0f);
            g0Var.f1439y = j1VarA;
            j1VarA.d(new u(2, this));
        }
        n nVar = g0Var.f1428n;
        if (nVar != null) {
            nVar.c();
        }
        g0Var.f1435u = null;
        ViewGroup viewGroup = g0Var.A;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        k0.j0.c(viewGroup);
        g0Var.K();
    }

    @Override // i.b
    public final boolean e(i.c cVar, j.o oVar) {
        return this.f1521a.e(cVar, oVar);
    }
}
