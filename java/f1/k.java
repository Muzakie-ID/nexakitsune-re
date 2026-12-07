package f1;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k extends q0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f1684s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f1686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f1687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f1688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f1689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f1690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f1691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f1692n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f1693o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f1694p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f1695q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f1696r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((l1) arrayList.get(size)).f1711a.animate().cancel();
        }
    }

    @Override // f1.q0
    public final boolean a(l1 l1Var, l1 l1Var2, p0 p0Var, p0 p0Var2) {
        int i4;
        int i5;
        int i6 = p0Var.f1768a;
        int i7 = p0Var.f1769b;
        if (l1Var2.r()) {
            int i8 = p0Var.f1768a;
            i5 = p0Var.f1769b;
            i4 = i8;
        } else {
            i4 = p0Var2.f1768a;
            i5 = p0Var2.f1769b;
        }
        if (l1Var == l1Var2) {
            return g(l1Var, i6, i7, i4, i5);
        }
        View view = l1Var.f1711a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(l1Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        l(l1Var2);
        float f4 = -((int) ((i4 - i6) - translationX));
        View view2 = l1Var2.f1711a;
        view2.setTranslationX(f4);
        view2.setTranslationY(-((int) ((i5 - i7) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f1689k;
        i iVar = new i();
        iVar.f1667a = l1Var;
        iVar.f1668b = l1Var2;
        iVar.f1669c = i6;
        iVar.f1670d = i7;
        iVar.f1671e = i4;
        iVar.f1672f = i5;
        arrayList.add(iVar);
        return true;
    }

    @Override // f1.q0
    public final void d(l1 l1Var) {
        View view = l1Var.f1711a;
        view.animate().cancel();
        ArrayList arrayList = this.f1688j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) arrayList.get(size)).f1677a == l1Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(l1Var);
                arrayList.remove(size);
            }
        }
        j(l1Var, this.f1689k);
        if (this.f1686h.remove(l1Var)) {
            view.setAlpha(1.0f);
            c(l1Var);
        }
        if (this.f1687i.remove(l1Var)) {
            view.setAlpha(1.0f);
            c(l1Var);
        }
        ArrayList arrayList2 = this.f1692n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(l1Var, arrayList3);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f1691m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                if (((j) arrayList5.get(size4)).f1677a == l1Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(l1Var);
                    arrayList5.remove(size4);
                    if (!arrayList5.isEmpty()) {
                        break;
                    }
                    arrayList4.remove(size3);
                    break;
                }
            }
        }
        ArrayList arrayList6 = this.f1690l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(l1Var)) {
                view.setAlpha(1.0f);
                c(l1Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f1695q.remove(l1Var);
        this.f1693o.remove(l1Var);
        this.f1696r.remove(l1Var);
        this.f1694p.remove(l1Var);
        i();
    }

    @Override // f1.q0
    public final void e() {
        ArrayList arrayList = this.f1688j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) arrayList.get(size);
            View view = jVar.f1677a.f1711a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(jVar.f1677a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f1686h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((l1) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f1687i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            l1 l1Var = (l1) arrayList3.get(size3);
            l1Var.f1711a.setAlpha(1.0f);
            c(l1Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f1689k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            i iVar = (i) arrayList4.get(size4);
            l1 l1Var2 = iVar.f1667a;
            if (l1Var2 != null) {
                k(iVar, l1Var2);
            }
            l1 l1Var3 = iVar.f1668b;
            if (l1Var3 != null) {
                k(iVar, l1Var3);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.f1691m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = (j) arrayList6.get(size6);
                    View view2 = jVar2.f1677a.f1711a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(jVar2.f1677a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f1690l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    l1 l1Var4 = (l1) arrayList8.get(size8);
                    l1Var4.f1711a.setAlpha(1.0f);
                    c(l1Var4);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f1692n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    i iVar2 = (i) arrayList10.get(size10);
                    l1 l1Var5 = iVar2.f1667a;
                    if (l1Var5 != null) {
                        k(iVar2, l1Var5);
                    }
                    l1 l1Var6 = iVar2.f1668b;
                    if (l1Var6 != null) {
                        k(iVar2, l1Var6);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.f1695q);
            h(this.f1694p);
            h(this.f1693o);
            h(this.f1696r);
            ArrayList arrayList11 = this.f1784b;
            if (arrayList11.size() > 0) {
                androidx.lifecycle.x.q(arrayList11.get(0));
                throw null;
            }
            arrayList11.clear();
        }
    }

    @Override // f1.q0
    public final boolean f() {
        return (this.f1687i.isEmpty() && this.f1689k.isEmpty() && this.f1688j.isEmpty() && this.f1686h.isEmpty() && this.f1694p.isEmpty() && this.f1695q.isEmpty() && this.f1693o.isEmpty() && this.f1696r.isEmpty() && this.f1691m.isEmpty() && this.f1690l.isEmpty() && this.f1692n.isEmpty()) ? false : true;
    }

    public final boolean g(l1 l1Var, int i4, int i5, int i6, int i7) {
        View view = l1Var.f1711a;
        int translationX = i4 + ((int) view.getTranslationX());
        int translationY = i5 + ((int) l1Var.f1711a.getTranslationY());
        l(l1Var);
        int i8 = i6 - translationX;
        int i9 = i7 - translationY;
        if (i8 == 0 && i9 == 0) {
            c(l1Var);
            return false;
        }
        if (i8 != 0) {
            view.setTranslationX(-i8);
        }
        if (i9 != 0) {
            view.setTranslationY(-i9);
        }
        ArrayList arrayList = this.f1688j;
        j jVar = new j();
        jVar.f1677a = l1Var;
        jVar.f1678b = translationX;
        jVar.f1679c = translationY;
        jVar.f1680d = i6;
        jVar.f1681e = i7;
        arrayList.add(jVar);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f1784b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            androidx.lifecycle.x.q(arrayList.get(0));
            throw null;
        }
    }

    public final void j(l1 l1Var, ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            i iVar = (i) arrayList.get(size);
            if (k(iVar, l1Var) && iVar.f1667a == null && iVar.f1668b == null) {
                arrayList.remove(iVar);
            }
        }
    }

    public final boolean k(i iVar, l1 l1Var) {
        if (iVar.f1668b == l1Var) {
            iVar.f1668b = null;
        } else {
            if (iVar.f1667a != l1Var) {
                return false;
            }
            iVar.f1667a = null;
        }
        l1Var.f1711a.setAlpha(1.0f);
        View view = l1Var.f1711a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(l1Var);
        return true;
    }

    public final void l(l1 l1Var) {
        if (f1684s == null) {
            f1684s = new ValueAnimator().getInterpolator();
        }
        l1Var.f1711a.animate().setInterpolator(f1684s);
        d(l1Var);
    }
}
