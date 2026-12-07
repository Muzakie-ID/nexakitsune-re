package f1;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k0 f1783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f1788f;

    public static void b(l1 l1Var) {
        RecyclerView recyclerView;
        int i4 = l1Var.f1720j;
        if (l1Var.i() || (i4 & 4) != 0 || (recyclerView = l1Var.f1728r) == null) {
            return;
        }
        recyclerView.J(l1Var);
    }

    public abstract boolean a(l1 l1Var, l1 l1Var2, p0 p0Var, p0 p0Var2);

    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0078, please report this as an issue */
    public final void c(l1 l1Var) {
        k0 k0Var = this.f1783a;
        if (k0Var != null) {
            boolean z3 = true;
            l1Var.q(true);
            if (l1Var.f1718h != null && l1Var.f1719i == null) {
                l1Var.f1718h = null;
            }
            l1Var.f1719i = null;
            if ((l1Var.f1720j & 16) != 0) {
                return;
            }
            RecyclerView recyclerView = k0Var.f1697a;
            recyclerView.k0();
            d dVar = recyclerView.f576f;
            c cVar = dVar.f1596b;
            k0 k0Var2 = dVar.f1595a;
            int i4 = dVar.f1598d;
            View view = l1Var.f1711a;
            if (i4 != 1) {
                if (i4 == 2) {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                try {
                    dVar.f1598d = 2;
                    int iIndexOfChild = k0Var2.f1697a.indexOfChild(view);
                    if (iIndexOfChild == -1) {
                        dVar.k(view);
                    } else if (cVar.d(iIndexOfChild)) {
                        cVar.f(iIndexOfChild);
                        dVar.k(view);
                        k0Var2.h(iIndexOfChild);
                    } else {
                        dVar.f1598d = 0;
                    }
                    dVar.f1598d = 0;
                    if (z3) {
                        l1 l1VarM = RecyclerView.M(view);
                        b1 b1Var = recyclerView.f570c;
                        b1Var.m(l1VarM);
                        b1Var.j(l1VarM);
                        if (RecyclerView.C0) {
                            Log.d("RecyclerView", "after removing animated view: " + view + ", " + recyclerView);
                        }
                    }
                    recyclerView.l0(!z3);
                    if (z3 && l1Var.m()) {
                        recyclerView.removeDetachedView(view, false);
                        return;
                    }
                } catch (Throwable th) {
                    dVar.f1598d = 0;
                    throw th;
                }
            }
            if (dVar.f1599e != view) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
            z3 = false;
            if (z3) {
                l1 l1VarM2 = RecyclerView.M(view);
                b1 b1Var2 = recyclerView.f570c;
                b1Var2.m(l1VarM2);
                b1Var2.j(l1VarM2);
                if (RecyclerView.C0) {
                    Log.d("RecyclerView", "after removing animated view: " + view + ", " + recyclerView);
                }
            }
            recyclerView.l0(!z3);
            if (z3) {
            }
        }
    }

    public abstract void d(l1 l1Var);

    public abstract void e();

    public abstract boolean f();
}
