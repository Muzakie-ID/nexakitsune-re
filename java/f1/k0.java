package f1;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1697a;

    public /* synthetic */ k0(RecyclerView recyclerView) {
        this.f1697a = recyclerView;
    }

    public final void a(a aVar) {
        int i4 = aVar.f1551a;
        RecyclerView recyclerView = this.f1697a;
        if (i4 == 1) {
            recyclerView.f592n.a0(aVar.f1552b, aVar.f1554d);
            return;
        }
        if (i4 == 2) {
            recyclerView.f592n.d0(aVar.f1552b, aVar.f1554d);
        } else if (i4 == 4) {
            recyclerView.f592n.e0(aVar.f1552b, aVar.f1554d);
        } else {
            if (i4 != 8) {
                return;
            }
            recyclerView.f592n.c0(aVar.f1552b, aVar.f1554d);
        }
    }

    public final l1 b(int i4) {
        RecyclerView recyclerView = this.f1697a;
        int iH = recyclerView.f576f.h();
        l1 l1Var = null;
        for (int i5 = 0; i5 < iH; i5++) {
            l1 l1VarM = RecyclerView.M(recyclerView.f576f.g(i5));
            if (l1VarM != null && !l1VarM.k() && l1VarM.f1713c == i4) {
                if (!recyclerView.f576f.j(l1VarM.f1711a)) {
                    l1Var = l1VarM;
                    break;
                }
                l1Var = l1VarM;
            }
        }
        if (l1Var == null) {
            return null;
        }
        if (!recyclerView.f576f.j(l1Var.f1711a)) {
            return l1Var;
        }
        if (RecyclerView.C0) {
            Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
        }
        return null;
    }

    public final void c(int i4, int i5, Object obj) {
        int i6;
        int i7;
        RecyclerView recyclerView = this.f1697a;
        int iH = recyclerView.f576f.h();
        int i8 = i5 + i4;
        for (int i9 = 0; i9 < iH; i9++) {
            View viewG = recyclerView.f576f.g(i9);
            l1 l1VarM = RecyclerView.M(viewG);
            if (l1VarM != null && !l1VarM.r() && (i7 = l1VarM.f1713c) >= i4 && i7 < i8) {
                l1VarM.b(2);
                l1VarM.a(obj);
                ((v0) viewG.getLayoutParams()).f1868c = true;
            }
        }
        b1 b1Var = recyclerView.f570c;
        ArrayList arrayList = b1Var.f1575c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l1 l1Var = (l1) arrayList.get(size);
            if (l1Var != null && (i6 = l1Var.f1713c) >= i4 && i6 < i8) {
                l1Var.b(2);
                b1Var.h(size);
            }
        }
        recyclerView.f589l0 = true;
    }

    public final void d(int i4, int i5) {
        RecyclerView recyclerView = this.f1697a;
        int iH = recyclerView.f576f.h();
        for (int i6 = 0; i6 < iH; i6++) {
            l1 l1VarM = RecyclerView.M(recyclerView.f576f.g(i6));
            if (l1VarM != null && !l1VarM.r() && l1VarM.f1713c >= i4) {
                if (RecyclerView.C0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i6 + " holder " + l1VarM + " now at position " + (l1VarM.f1713c + i5));
                }
                l1VarM.o(i5, false);
                recyclerView.f581h0.f1658f = true;
            }
        }
        ArrayList arrayList = recyclerView.f570c.f1575c;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            l1 l1Var = (l1) arrayList.get(i7);
            if (l1Var != null && l1Var.f1713c >= i4) {
                if (RecyclerView.C0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i7 + " holder " + l1Var + " now at position " + (l1Var.f1713c + i5));
                }
                l1Var.o(i5, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f587k0 = true;
    }

    public final void e(int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        RecyclerView recyclerView = this.f1697a;
        int iH = recyclerView.f576f.h();
        if (i4 < i5) {
            i7 = i4;
            i6 = i5;
            i8 = -1;
        } else {
            i6 = i4;
            i7 = i5;
            i8 = 1;
        }
        boolean z3 = false;
        for (int i14 = 0; i14 < iH; i14++) {
            l1 l1VarM = RecyclerView.M(recyclerView.f576f.g(i14));
            if (l1VarM != null && (i13 = l1VarM.f1713c) >= i7 && i13 <= i6) {
                if (RecyclerView.C0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i14 + " holder " + l1VarM);
                }
                if (l1VarM.f1713c == i4) {
                    l1VarM.o(i5 - i4, false);
                } else {
                    l1VarM.o(i8, false);
                }
                recyclerView.f581h0.f1658f = true;
            }
        }
        b1 b1Var = recyclerView.f570c;
        b1Var.getClass();
        if (i4 < i5) {
            i10 = i4;
            i9 = i5;
            i11 = -1;
        } else {
            i9 = i4;
            i10 = i5;
            i11 = 1;
        }
        ArrayList arrayList = b1Var.f1575c;
        int size = arrayList.size();
        int i15 = 0;
        while (i15 < size) {
            l1 l1Var = (l1) arrayList.get(i15);
            if (l1Var != null && (i12 = l1Var.f1713c) >= i10 && i12 <= i9) {
                if (i12 == i4) {
                    l1Var.o(i5 - i4, z3);
                } else {
                    l1Var.o(i11, z3);
                }
                if (RecyclerView.C0) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i15 + " holder " + l1Var);
                }
            }
            i15++;
            z3 = false;
        }
        recyclerView.requestLayout();
        recyclerView.f587k0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    public final void f(l1 l1Var, p0 p0Var, p0 p0Var2) {
        RecyclerView recyclerView = this.f1697a;
        recyclerView.getClass();
        l1Var.q(false);
        k kVar = (k) recyclerView.M;
        if (p0Var != null) {
            kVar.getClass();
            int i4 = p0Var.f1768a;
            int i5 = p0Var2.f1768a;
            if (i4 == i5 && p0Var.f1769b == p0Var2.f1769b) {
                kVar.l(l1Var);
                l1Var.f1711a.setAlpha(0.0f);
                kVar.f1687i.add(l1Var);
            } else if (!kVar.g(l1Var, i4, p0Var.f1769b, i5, p0Var2.f1769b)) {
                return;
            }
        } else {
            kVar.l(l1Var);
            l1Var.f1711a.setAlpha(0.0f);
            kVar.f1687i.add(l1Var);
        }
        recyclerView.W();
    }

    public final void g(l1 l1Var, p0 p0Var, p0 p0Var2) {
        RecyclerView recyclerView = this.f1697a;
        recyclerView.f570c.m(l1Var);
        recyclerView.h(l1Var);
        l1Var.q(false);
        k kVar = (k) recyclerView.M;
        kVar.getClass();
        int i4 = p0Var.f1768a;
        int i5 = p0Var.f1769b;
        View view = l1Var.f1711a;
        int left = p0Var2 == null ? view.getLeft() : p0Var2.f1768a;
        int top2 = p0Var2 == null ? view.getTop() : p0Var2.f1769b;
        if (l1Var.k() || (i4 == left && i5 == top2)) {
            kVar.l(l1Var);
            kVar.f1686h.add(l1Var);
        } else {
            view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
            if (!kVar.g(l1Var, i4, i5, left, top2)) {
                return;
            }
        }
        recyclerView.W();
    }

    public final void h(int i4) {
        RecyclerView recyclerView = this.f1697a;
        View childAt = recyclerView.getChildAt(i4);
        if (childAt != null) {
            recyclerView.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i4);
    }
}
