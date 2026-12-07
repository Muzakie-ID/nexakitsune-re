package f1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f1673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o1 f1674b = new o1(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f0 f1675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f0 f1676d;

    public static int b(View view, g0 g0Var) {
        return ((g0Var.c(view) / 2) + g0Var.d(view)) - ((g0Var.g() / 2) + g0Var.f());
    }

    public static View c(u0 u0Var, g0 g0Var) {
        int iV = u0Var.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iG = (g0Var.g() / 2) + g0Var.f();
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < iV; i5++) {
            View viewU = u0Var.u(i5);
            int iAbs = Math.abs(((g0Var.c(viewU) / 2) + g0Var.d(viewU)) - iG);
            if (iAbs < i4) {
                view = viewU;
                i4 = iAbs;
            }
        }
        return view;
    }

    public final int[] a(u0 u0Var, View view) {
        int[] iArr = new int[2];
        if (u0Var.d()) {
            iArr[0] = b(view, d(u0Var));
        } else {
            iArr[0] = 0;
        }
        if (u0Var.e()) {
            iArr[1] = b(view, e(u0Var));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final g0 d(u0 u0Var) {
        f0 f0Var = this.f1676d;
        if (f0Var == null || f0Var.f1643a != u0Var) {
            this.f1676d = new f0(u0Var, 0);
        }
        return this.f1676d;
    }

    public final g0 e(u0 u0Var) {
        f0 f0Var = this.f1675c;
        if (f0Var == null || f0Var.f1643a != u0Var) {
            this.f1675c = new f0(u0Var, 1);
        }
        return this.f1675c;
    }

    public final void f() {
        u0 layoutManager;
        View viewC;
        RecyclerView recyclerView = this.f1673a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        if (layoutManager.e()) {
            viewC = c(layoutManager, e(layoutManager));
        } else {
            viewC = layoutManager.d() ? c(layoutManager, d(layoutManager)) : null;
        }
        if (viewC == null) {
            return;
        }
        int[] iArrA = a(layoutManager, viewC);
        int i4 = iArrA[0];
        if (i4 == 0 && iArrA[1] == 0) {
            return;
        }
        this.f1673a.j0(i4, iArrA[1], false);
    }
}
