package f1;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1589g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1590h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1591i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1592j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f1593k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1594l;

    public final void a(View view) {
        int iD;
        int size = this.f1593k.size();
        View view2 = null;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < size; i5++) {
            View view3 = ((l1) this.f1593k.get(i5)).f1711a;
            v0 v0Var = (v0) view3.getLayoutParams();
            if (view3 != view && !v0Var.f1866a.k() && (iD = (v0Var.f1866a.d() - this.f1586d) * this.f1587e) >= 0 && iD < i4) {
                view2 = view3;
                if (iD == 0) {
                    break;
                } else {
                    i4 = iD;
                }
            }
        }
        if (view2 == null) {
            this.f1586d = -1;
        } else {
            this.f1586d = ((v0) view2.getLayoutParams()).f1866a.d();
        }
    }

    public final View b(b1 b1Var) {
        List list = this.f1593k;
        if (list == null) {
            View viewD = b1Var.d(this.f1586d);
            this.f1586d += this.f1587e;
            return viewD;
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            View view = ((l1) this.f1593k.get(i4)).f1711a;
            v0 v0Var = (v0) view.getLayoutParams();
            if (!v0Var.f1866a.k() && this.f1586d == v0Var.f1866a.d()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}
