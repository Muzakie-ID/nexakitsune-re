package f1;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1823a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1824b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1825c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1826d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f1828f;

    public t1(StaggeredGridLayoutManager staggeredGridLayoutManager, int i4) {
        this.f1828f = staggeredGridLayoutManager;
        this.f1827e = i4;
    }

    public final void a() {
        ArrayList arrayList = this.f1823a;
        View view = (View) arrayList.get(arrayList.size() - 1);
        q1 q1Var = (q1) view.getLayoutParams();
        this.f1825c = this.f1828f.f620r.b(view);
        q1Var.getClass();
    }

    public final void b() {
        this.f1823a.clear();
        this.f1824b = Integer.MIN_VALUE;
        this.f1825c = Integer.MIN_VALUE;
        this.f1826d = 0;
    }

    public final int c() {
        boolean z3 = this.f1828f.f625w;
        ArrayList arrayList = this.f1823a;
        return z3 ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
    }

    public final int d() {
        boolean z3 = this.f1828f.f625w;
        ArrayList arrayList = this.f1823a;
        return z3 ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
    }

    public final int e(int i4, int i5) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f1828f;
        int iF = staggeredGridLayoutManager.f620r.f();
        int iE = staggeredGridLayoutManager.f620r.e();
        int i6 = i5 > i4 ? 1 : -1;
        while (i4 != i5) {
            View view = (View) this.f1823a.get(i4);
            int iD = staggeredGridLayoutManager.f620r.d(view);
            int iB = staggeredGridLayoutManager.f620r.b(view);
            boolean z3 = iD <= iE;
            boolean z4 = iB >= iF;
            if (z3 && z4 && (iD < iF || iB > iE)) {
                return u0.J(view);
            }
            i4 += i6;
        }
        return -1;
    }

    public final int f(int i4) {
        int i5 = this.f1825c;
        if (i5 != Integer.MIN_VALUE) {
            return i5;
        }
        if (this.f1823a.size() == 0) {
            return i4;
        }
        a();
        return this.f1825c;
    }

    public final View g(int i4, int i5) {
        ArrayList arrayList = this.f1823a;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f1828f;
        View view = null;
        if (i5 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f625w && u0.J(view2) >= i4) || ((!staggeredGridLayoutManager.f625w && u0.J(view2) <= i4) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i6 = 0;
            while (i6 < size2) {
                View view3 = (View) arrayList.get(i6);
                if ((staggeredGridLayoutManager.f625w && u0.J(view3) <= i4) || ((!staggeredGridLayoutManager.f625w && u0.J(view3) >= i4) || !view3.hasFocusable())) {
                    break;
                }
                i6++;
                view = view3;
            }
        }
        return view;
    }

    public final int h(int i4) {
        int i5 = this.f1824b;
        if (i5 != Integer.MIN_VALUE) {
            return i5;
        }
        if (this.f1823a.size() == 0) {
            return i4;
        }
        View view = (View) this.f1823a.get(0);
        q1 q1Var = (q1) view.getLayoutParams();
        this.f1824b = this.f1828f.f620r.d(view);
        q1Var.getClass();
        return this.f1824b;
    }
}
