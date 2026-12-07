package f1;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0 f1555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1559e;

    public a0() {
        d();
    }

    public final void a() {
        this.f1557c = this.f1558d ? this.f1555a.e() : this.f1555a.f();
    }

    public final void b(View view, int i4) {
        if (this.f1558d) {
            this.f1557c = this.f1555a.h() + this.f1555a.b(view);
        } else {
            this.f1557c = this.f1555a.d(view);
        }
        this.f1556b = i4;
    }

    public final void c(View view, int i4) {
        int iH = this.f1555a.h();
        if (iH >= 0) {
            b(view, i4);
            return;
        }
        this.f1556b = i4;
        if (!this.f1558d) {
            int iD = this.f1555a.d(view);
            int iF = iD - this.f1555a.f();
            this.f1557c = iD;
            if (iF > 0) {
                int iE = (this.f1555a.e() - Math.min(0, (this.f1555a.e() - iH) - this.f1555a.b(view))) - (this.f1555a.c(view) + iD);
                if (iE < 0) {
                    this.f1557c -= Math.min(iF, -iE);
                    return;
                }
                return;
            }
            return;
        }
        int iE2 = (this.f1555a.e() - iH) - this.f1555a.b(view);
        this.f1557c = this.f1555a.e() - iE2;
        if (iE2 > 0) {
            int iC = this.f1557c - this.f1555a.c(view);
            int iF2 = this.f1555a.f();
            int iMin = iC - (Math.min(this.f1555a.d(view) - iF2, 0) + iF2);
            if (iMin < 0) {
                this.f1557c = Math.min(iE2, -iMin) + this.f1557c;
            }
        }
    }

    public final void d() {
        this.f1556b = -1;
        this.f1557c = Integer.MIN_VALUE;
        this.f1558d = false;
        this.f1559e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f1556b + ", mCoordinate=" + this.f1557c + ", mLayoutFromEnd=" + this.f1558d + ", mValid=" + this.f1559e + '}';
    }
}
