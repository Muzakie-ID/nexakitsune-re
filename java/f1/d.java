package f1;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k0 f1595a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f1599e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1598d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f1596b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1597c = new ArrayList();

    public d(k0 k0Var) {
        this.f1595a = k0Var;
    }

    public final void a(View view, int i4, boolean z3) {
        k0 k0Var = this.f1595a;
        int childCount = i4 < 0 ? k0Var.f1697a.getChildCount() : f(i4);
        this.f1596b.e(childCount, z3);
        if (z3) {
            i(view);
        }
        RecyclerView recyclerView = k0Var.f1697a;
        recyclerView.addView(view, childCount);
        RecyclerView.M(view);
        ArrayList arrayList = recyclerView.C;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((y) recyclerView.C.get(size)).getClass();
            }
        }
    }

    public final void b(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z3) {
        k0 k0Var = this.f1595a;
        int childCount = i4 < 0 ? k0Var.f1697a.getChildCount() : f(i4);
        this.f1596b.e(childCount, z3);
        if (z3) {
            i(view);
        }
        k0Var.getClass();
        l1 l1VarM = RecyclerView.M(view);
        RecyclerView recyclerView = k0Var.f1697a;
        if (l1VarM != null) {
            if (!l1VarM.m() && !l1VarM.r()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(l1VarM);
                throw new IllegalArgumentException(androidx.lifecycle.x.e(recyclerView, sb));
            }
            if (RecyclerView.C0) {
                Log.d("RecyclerView", "reAttach " + l1VarM);
            }
            l1VarM.f1720j &= -257;
        } else if (RecyclerView.B0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(childCount);
            throw new IllegalArgumentException(androidx.lifecycle.x.e(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i4) {
        int iF = f(i4);
        this.f1596b.f(iF);
        RecyclerView recyclerView = this.f1595a.f1697a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null) {
            l1 l1VarM = RecyclerView.M(childAt);
            if (l1VarM != null) {
                if (l1VarM.m() && !l1VarM.r()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(l1VarM);
                    throw new IllegalArgumentException(androidx.lifecycle.x.e(recyclerView, sb));
                }
                if (RecyclerView.C0) {
                    Log.d("RecyclerView", "tmpDetach " + l1VarM);
                }
                l1VarM.b(256);
            }
        } else if (RecyclerView.B0) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(iF);
            throw new IllegalArgumentException(androidx.lifecycle.x.e(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i4) {
        return this.f1595a.f1697a.getChildAt(f(i4));
    }

    public final int e() {
        return this.f1595a.f1697a.getChildCount() - this.f1597c.size();
    }

    public final int f(int i4) {
        if (i4 < 0) {
            return -1;
        }
        int childCount = this.f1595a.f1697a.getChildCount();
        int i5 = i4;
        while (i5 < childCount) {
            c cVar = this.f1596b;
            int iB = i4 - (i5 - cVar.b(i5));
            if (iB == 0) {
                while (cVar.d(i5)) {
                    i5++;
                }
                return i5;
            }
            i5 += iB;
        }
        return -1;
    }

    public final View g(int i4) {
        return this.f1595a.f1697a.getChildAt(i4);
    }

    public final int h() {
        return this.f1595a.f1697a.getChildCount();
    }

    public final void i(View view) {
        this.f1597c.add(view);
        k0 k0Var = this.f1595a;
        k0Var.getClass();
        l1 l1VarM = RecyclerView.M(view);
        if (l1VarM != null) {
            int i4 = l1VarM.f1727q;
            View view2 = l1VarM.f1711a;
            if (i4 != -1) {
                l1VarM.f1726p = i4;
            } else {
                WeakHashMap weakHashMap = k0.w0.f3122a;
                l1VarM.f1726p = k0.f0.c(view2);
            }
            RecyclerView recyclerView = k0Var.f1697a;
            if (recyclerView.P()) {
                l1VarM.f1727q = 4;
                recyclerView.f609v0.add(l1VarM);
            } else {
                WeakHashMap weakHashMap2 = k0.w0.f3122a;
                k0.f0.s(view2, 4);
            }
        }
    }

    public final boolean j(View view) {
        return this.f1597c.contains(view);
    }

    public final void k(View view) {
        if (this.f1597c.remove(view)) {
            k0 k0Var = this.f1595a;
            k0Var.getClass();
            l1 l1VarM = RecyclerView.M(view);
            if (l1VarM != null) {
                int i4 = l1VarM.f1726p;
                RecyclerView recyclerView = k0Var.f1697a;
                if (recyclerView.P()) {
                    l1VarM.f1727q = i4;
                    recyclerView.f609v0.add(l1VarM);
                } else {
                    WeakHashMap weakHashMap = k0.w0.f3122a;
                    k0.f0.s(l1VarM.f1711a, i4);
                }
                l1VarM.f1726p = 0;
            }
        }
    }

    public final String toString() {
        return this.f1596b.toString() + ", hidden list:" + this.f1597c.size();
    }
}
