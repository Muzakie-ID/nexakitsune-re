package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.lifecycle.x;
import f1.a0;
import f1.b0;
import f1.b1;
import f1.c0;
import f1.d0;
import f1.e0;
import f1.f0;
import f1.g0;
import f1.g1;
import f1.h1;
import f1.l1;
import f1.q;
import f1.t0;
import f1.u0;
import f1.v0;
import g2.j;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends u0 implements g1 {
    public final a0 A;
    public final b0 B;
    public final int C;
    public final int[] D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f555p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c0 f556q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public f0 f557r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f558s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f559t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f560u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f561v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f562w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f563x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f564y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d0 f565z;

    public LinearLayoutManager(int i4) {
        this.f555p = 1;
        this.f559t = false;
        this.f560u = false;
        this.f561v = false;
        this.f562w = true;
        this.f563x = -1;
        this.f564y = Integer.MIN_VALUE;
        this.f565z = null;
        this.A = new a0();
        this.B = new b0();
        this.C = 2;
        this.D = new int[2];
        e1(i4);
        c(null);
        if (this.f559t) {
            this.f559t = false;
            p0();
        }
    }

    @Override // f1.u0
    public void B0(RecyclerView recyclerView, int i4) {
        e0 e0Var = new e0(recyclerView.getContext());
        e0Var.f1607a = i4;
        C0(e0Var);
    }

    @Override // f1.u0
    public boolean D0() {
        return this.f565z == null && this.f558s == this.f561v;
    }

    public void E0(h1 h1Var, int[] iArr) {
        int i4;
        int iG = h1Var.f1653a != -1 ? this.f557r.g() : 0;
        if (this.f556q.f1588f == -1) {
            i4 = 0;
        } else {
            i4 = iG;
            iG = 0;
        }
        iArr[0] = iG;
        iArr[1] = i4;
    }

    public void F0(h1 h1Var, c0 c0Var, q qVar) {
        int i4 = c0Var.f1586d;
        if (i4 < 0 || i4 >= h1Var.b()) {
            return;
        }
        qVar.a(i4, Math.max(0, c0Var.f1589g));
    }

    public final int G0(h1 h1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        f0 f0Var = this.f557r;
        boolean z3 = !this.f562w;
        return j.u(h1Var, f0Var, N0(z3), M0(z3), this, this.f562w);
    }

    public final int H0(h1 h1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        f0 f0Var = this.f557r;
        boolean z3 = !this.f562w;
        return j.v(h1Var, f0Var, N0(z3), M0(z3), this, this.f562w, this.f560u);
    }

    public final int I0(h1 h1Var) {
        if (v() == 0) {
            return 0;
        }
        K0();
        f0 f0Var = this.f557r;
        boolean z3 = !this.f562w;
        return j.w(h1Var, f0Var, N0(z3), M0(z3), this, this.f562w);
    }

    public final int J0(int i4) {
        if (i4 == 1) {
            return (this.f555p != 1 && W0()) ? 1 : -1;
        }
        if (i4 == 2) {
            return (this.f555p != 1 && W0()) ? -1 : 1;
        }
        if (i4 == 17) {
            return this.f555p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i4 == 33) {
            return this.f555p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i4 != 66) {
            return (i4 == 130 && this.f555p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f555p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void K0() {
        if (this.f556q == null) {
            c0 c0Var = new c0();
            c0Var.f1583a = true;
            c0Var.f1590h = 0;
            c0Var.f1591i = 0;
            c0Var.f1593k = null;
            this.f556q = c0Var;
        }
    }

    public final int L0(b1 b1Var, c0 c0Var, h1 h1Var, boolean z3) {
        int i4;
        int i5 = c0Var.f1585c;
        int i6 = c0Var.f1589g;
        if (i6 != Integer.MIN_VALUE) {
            if (i5 < 0) {
                c0Var.f1589g = i6 + i5;
            }
            Z0(b1Var, c0Var);
        }
        int i7 = c0Var.f1585c + c0Var.f1590h;
        while (true) {
            if ((!c0Var.f1594l && i7 <= 0) || (i4 = c0Var.f1586d) < 0 || i4 >= h1Var.b()) {
                break;
            }
            b0 b0Var = this.B;
            b0Var.f1569a = 0;
            b0Var.f1570b = false;
            b0Var.f1571c = false;
            b0Var.f1572d = false;
            X0(b1Var, h1Var, c0Var, b0Var);
            if (!b0Var.f1570b) {
                int i8 = c0Var.f1584b;
                int i9 = b0Var.f1569a;
                c0Var.f1584b = (c0Var.f1588f * i9) + i8;
                if (!b0Var.f1571c || c0Var.f1593k != null || !h1Var.f1659g) {
                    c0Var.f1585c -= i9;
                    i7 -= i9;
                }
                int i10 = c0Var.f1589g;
                if (i10 != Integer.MIN_VALUE) {
                    int i11 = i10 + i9;
                    c0Var.f1589g = i11;
                    int i12 = c0Var.f1585c;
                    if (i12 < 0) {
                        c0Var.f1589g = i11 + i12;
                    }
                    Z0(b1Var, c0Var);
                }
                if (z3 && b0Var.f1572d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i5 - c0Var.f1585c;
    }

    public final View M0(boolean z3) {
        return this.f560u ? Q0(0, v(), z3) : Q0(v() - 1, -1, z3);
    }

    @Override // f1.u0
    public final boolean N() {
        return true;
    }

    public final View N0(boolean z3) {
        return this.f560u ? Q0(v() - 1, -1, z3) : Q0(0, v(), z3);
    }

    public final int O0() {
        View viewQ0 = Q0(v() - 1, -1, false);
        if (viewQ0 == null) {
            return -1;
        }
        return u0.J(viewQ0);
    }

    public final View P0(int i4, int i5) {
        int i6;
        int i7;
        K0();
        if (i5 <= i4 && i5 >= i4) {
            return u(i4);
        }
        if (this.f557r.d(u(i4)) < this.f557r.f()) {
            i6 = 16644;
            i7 = 16388;
        } else {
            i6 = 4161;
            i7 = 4097;
        }
        return this.f555p == 0 ? this.f1832c.f(i4, i5, i6, i7) : this.f1833d.f(i4, i5, i6, i7);
    }

    public final View Q0(int i4, int i5, boolean z3) {
        K0();
        int i6 = z3 ? 24579 : 320;
        return this.f555p == 0 ? this.f1832c.f(i4, i5, i6, 320) : this.f1833d.f(i4, i5, i6, 320);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    public View R0(b1 b1Var, h1 h1Var, boolean z3, boolean z4) {
        int i4;
        int iV;
        int i5;
        K0();
        int iV2 = v();
        if (z4) {
            iV = v() - 1;
            i4 = -1;
            i5 = -1;
        } else {
            i4 = iV2;
            iV = 0;
            i5 = 1;
        }
        int iB = h1Var.b();
        int iF = this.f557r.f();
        int iE = this.f557r.e();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iV != i4) {
            View viewU = u(iV);
            int iJ = u0.J(viewU);
            int iD = this.f557r.d(viewU);
            int iB2 = this.f557r.b(viewU);
            if (iJ >= 0 && iJ < iB) {
                if (!((v0) viewU.getLayoutParams()).f1866a.k()) {
                    boolean z5 = iB2 <= iF && iD < iF;
                    boolean z6 = iD >= iE && iB2 > iE;
                    if (!z5 && !z6) {
                        return viewU;
                    }
                    if (z3) {
                        if (z6) {
                            view2 = viewU;
                        } else if (view == null) {
                            view = viewU;
                        }
                    } else if (z5) {
                        view2 = viewU;
                    } else if (view == null) {
                        view = viewU;
                    }
                } else if (view3 == null) {
                    view3 = viewU;
                }
            }
            iV += i5;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    public final int S0(int i4, b1 b1Var, h1 h1Var, boolean z3) {
        int iE;
        int iE2 = this.f557r.e() - i4;
        if (iE2 <= 0) {
            return 0;
        }
        int i5 = -c1(-iE2, b1Var, h1Var);
        int i6 = i4 + i5;
        if (!z3 || (iE = this.f557r.e() - i6) <= 0) {
            return i5;
        }
        this.f557r.k(iE);
        return iE + i5;
    }

    public final int T0(int i4, b1 b1Var, h1 h1Var, boolean z3) {
        int iF;
        int iF2 = i4 - this.f557r.f();
        if (iF2 <= 0) {
            return 0;
        }
        int i5 = -c1(iF2, b1Var, h1Var);
        int i6 = i4 + i5;
        if (!z3 || (iF = i6 - this.f557r.f()) <= 0) {
            return i5;
        }
        this.f557r.k(-iF);
        return i5 - iF;
    }

    @Override // f1.u0
    public final void U(RecyclerView recyclerView) {
    }

    public final View U0() {
        return u(this.f560u ? 0 : v() - 1);
    }

    @Override // f1.u0
    public View V(View view, int i4, b1 b1Var, h1 h1Var) {
        int iJ0;
        View viewP0;
        b1();
        if (v() == 0 || (iJ0 = J0(i4)) == Integer.MIN_VALUE) {
            return null;
        }
        K0();
        g1(iJ0, (int) (this.f557r.g() * 0.33333334f), false, h1Var);
        c0 c0Var = this.f556q;
        c0Var.f1589g = Integer.MIN_VALUE;
        c0Var.f1583a = false;
        L0(b1Var, c0Var, h1Var, true);
        if (iJ0 == -1) {
            viewP0 = this.f560u ? P0(v() - 1, -1) : P0(0, v());
        } else {
            viewP0 = this.f560u ? P0(0, v()) : P0(v() - 1, -1);
        }
        View viewV0 = iJ0 == -1 ? V0() : U0();
        if (!viewV0.hasFocusable()) {
            return viewP0;
        }
        if (viewP0 == null) {
            return null;
        }
        return viewV0;
    }

    public final View V0() {
        return u(this.f560u ? v() - 1 : 0);
    }

    @Override // f1.u0
    public final void W(AccessibilityEvent accessibilityEvent) {
        super.W(accessibilityEvent);
        if (v() > 0) {
            View viewQ0 = Q0(0, v(), false);
            accessibilityEvent.setFromIndex(viewQ0 == null ? -1 : u0.J(viewQ0));
            accessibilityEvent.setToIndex(O0());
        }
    }

    public final boolean W0() {
        return E() == 1;
    }

    public void X0(b1 b1Var, h1 h1Var, c0 c0Var, b0 b0Var) {
        int iG;
        int i4;
        int i5;
        int iL;
        View viewB = c0Var.b(b1Var);
        if (viewB == null) {
            b0Var.f1570b = true;
            return;
        }
        v0 v0Var = (v0) viewB.getLayoutParams();
        if (c0Var.f1593k == null) {
            if (this.f560u == (c0Var.f1588f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.f560u == (c0Var.f1588f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        v0 v0Var2 = (v0) viewB.getLayoutParams();
        Rect rectN = this.f1831b.N(viewB);
        int i6 = rectN.left + rectN.right;
        int i7 = rectN.top + rectN.bottom;
        int iW = u0.w(this.f1843n, this.f1841l, H() + G() + ((ViewGroup.MarginLayoutParams) v0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) v0Var2).rightMargin + i6, ((ViewGroup.MarginLayoutParams) v0Var2).width, d());
        int iW2 = u0.w(this.f1844o, this.f1842m, F() + I() + ((ViewGroup.MarginLayoutParams) v0Var2).topMargin + ((ViewGroup.MarginLayoutParams) v0Var2).bottomMargin + i7, ((ViewGroup.MarginLayoutParams) v0Var2).height, e());
        if (y0(viewB, iW, iW2, v0Var2)) {
            viewB.measure(iW, iW2);
        }
        b0Var.f1569a = this.f557r.c(viewB);
        if (this.f555p == 1) {
            if (W0()) {
                iL = this.f1843n - H();
                iG = iL - this.f557r.l(viewB);
            } else {
                iG = G();
                iL = this.f557r.l(viewB) + iG;
            }
            if (c0Var.f1588f == -1) {
                i4 = c0Var.f1584b;
                i5 = i4 - b0Var.f1569a;
            } else {
                i5 = c0Var.f1584b;
                i4 = b0Var.f1569a + i5;
            }
        } else {
            int I = I();
            int iL2 = this.f557r.l(viewB) + I;
            if (c0Var.f1588f == -1) {
                int i8 = c0Var.f1584b;
                int i9 = i8 - b0Var.f1569a;
                iL = i8;
                i4 = iL2;
                iG = i9;
                i5 = I;
            } else {
                int i10 = c0Var.f1584b;
                int i11 = b0Var.f1569a + i10;
                iG = i10;
                i4 = iL2;
                i5 = I;
                iL = i11;
            }
        }
        u0.P(viewB, iG, i5, iL, i4);
        if (v0Var.f1866a.k() || v0Var.f1866a.n()) {
            b0Var.f1571c = true;
        }
        b0Var.f1572d = viewB.hasFocusable();
    }

    public void Y0(b1 b1Var, h1 h1Var, a0 a0Var, int i4) {
    }

    public final void Z0(b1 b1Var, c0 c0Var) {
        int i4;
        if (!c0Var.f1583a || c0Var.f1594l) {
            return;
        }
        int i5 = c0Var.f1589g;
        int i6 = c0Var.f1591i;
        if (c0Var.f1588f != -1) {
            if (i5 < 0) {
                return;
            }
            int i7 = i5 - i6;
            int iV = v();
            if (!this.f560u) {
                for (int i8 = 0; i8 < iV; i8++) {
                    View viewU = u(i8);
                    if (this.f557r.b(viewU) > i7 || this.f557r.i(viewU) > i7) {
                        a1(b1Var, 0, i8);
                        return;
                    }
                }
                return;
            }
            int i9 = iV - 1;
            for (int i10 = i9; i10 >= 0; i10--) {
                View viewU2 = u(i10);
                if (this.f557r.b(viewU2) > i7 || this.f557r.i(viewU2) > i7) {
                    a1(b1Var, i9, i10);
                    return;
                }
            }
            return;
        }
        int iV2 = v();
        if (i5 < 0) {
            return;
        }
        f0 f0Var = this.f557r;
        int i11 = f0Var.f1629d;
        u0 u0Var = f0Var.f1643a;
        switch (i11) {
            case 0:
                i4 = u0Var.f1843n;
                break;
            default:
                i4 = u0Var.f1844o;
                break;
        }
        int i12 = (i4 - i5) + i6;
        if (this.f560u) {
            for (int i13 = 0; i13 < iV2; i13++) {
                View viewU3 = u(i13);
                if (this.f557r.d(viewU3) < i12 || this.f557r.j(viewU3) < i12) {
                    a1(b1Var, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iV2 - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewU4 = u(i15);
            if (this.f557r.d(viewU4) < i12 || this.f557r.j(viewU4) < i12) {
                a1(b1Var, i14, i15);
                return;
            }
        }
    }

    @Override // f1.g1
    public final PointF a(int i4) {
        if (v() == 0) {
            return null;
        }
        int i5 = (i4 < u0.J(u(0))) != this.f560u ? -1 : 1;
        return this.f555p == 0 ? new PointF(i5, 0.0f) : new PointF(0.0f, i5);
    }

    public final void a1(b1 b1Var, int i4, int i5) {
        if (i4 == i5) {
            return;
        }
        if (i5 <= i4) {
            while (i4 > i5) {
                View viewU = u(i4);
                n0(i4);
                b1Var.i(viewU);
                i4--;
            }
            return;
        }
        for (int i6 = i5 - 1; i6 >= i4; i6--) {
            View viewU2 = u(i6);
            n0(i6);
            b1Var.i(viewU2);
        }
    }

    public final void b1() {
        if (this.f555p == 1 || !W0()) {
            this.f560u = this.f559t;
        } else {
            this.f560u = !this.f559t;
        }
    }

    @Override // f1.u0
    public final void c(String str) {
        if (this.f565z == null) {
            super.c(str);
        }
    }

    public final int c1(int i4, b1 b1Var, h1 h1Var) {
        if (v() == 0 || i4 == 0) {
            return 0;
        }
        K0();
        this.f556q.f1583a = true;
        int i5 = i4 > 0 ? 1 : -1;
        int iAbs = Math.abs(i4);
        g1(i5, iAbs, true, h1Var);
        c0 c0Var = this.f556q;
        int iL0 = L0(b1Var, c0Var, h1Var, false) + c0Var.f1589g;
        if (iL0 < 0) {
            return 0;
        }
        if (iAbs > iL0) {
            i4 = i5 * iL0;
        }
        this.f557r.k(-i4);
        this.f556q.f1592j = i4;
        return i4;
    }

    @Override // f1.u0
    public final boolean d() {
        return this.f555p == 0;
    }

    public final void d1(int i4, int i5) {
        this.f563x = i4;
        this.f564y = i5;
        d0 d0Var = this.f565z;
        if (d0Var != null) {
            d0Var.f1600c = -1;
        }
        p0();
    }

    @Override // f1.u0
    public final boolean e() {
        return this.f555p == 1;
    }

    public final void e1(int i4) {
        if (i4 != 0 && i4 != 1) {
            throw new IllegalArgumentException(x.f("invalid orientation:", i4));
        }
        c(null);
        if (i4 != this.f555p || this.f557r == null) {
            f0 f0VarA = g0.a(this, i4);
            this.f557r = f0VarA;
            this.A.f1555a = f0VarA;
            this.f555p = i4;
            p0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019f  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:118:0x0204 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x0208  */
    /* JADX WARN: Code duplicated, block: B:122:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x020f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0212 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0214  */
    /* JADX WARN: Code duplicated, block: B:129:0x0218  */
    /* JADX WARN: Code duplicated, block: B:131:0x021c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0223  */
    /* JADX WARN: Code duplicated, block: B:134:0x0229  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:91:0x0188  */
    /* JADX WARN: Code duplicated, block: B:93:0x018c  */
    @Override // f1.u0
    public void f0(b1 b1Var, h1 h1Var) {
        View focusedChild;
        int iB;
        RecyclerView recyclerView;
        View focusedChild2;
        boolean z3;
        boolean z4;
        View viewR0;
        int iD;
        int iB2;
        int iF;
        int iE;
        boolean z5;
        boolean z6;
        v0 v0Var;
        int i4;
        int iH;
        int i5;
        boolean z7;
        int i6;
        int i7;
        List list;
        int i8;
        int i9;
        int iS0;
        int i10;
        int i11;
        View viewQ;
        int iD2;
        int iE2;
        int i12;
        int i13 = -1;
        if (!(this.f565z == null && this.f563x == -1) && h1Var.b() == 0) {
            k0(b1Var);
            return;
        }
        d0 d0Var = this.f565z;
        if (d0Var != null && (i12 = d0Var.f1600c) >= 0) {
            this.f563x = i12;
        }
        K0();
        this.f556q.f1583a = false;
        b1();
        RecyclerView recyclerView2 = this.f1831b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || this.f1830a.j(focusedChild)) {
            focusedChild = null;
        }
        a0 a0Var = this.A;
        if (!a0Var.f1559e || this.f563x != -1 || this.f565z != null) {
            a0Var.d();
            a0Var.f1558d = this.f560u ^ this.f561v;
            if (h1Var.f1659g || (i4 = this.f563x) == -1) {
                if (v() != 0) {
                    recyclerView = this.f1831b;
                    if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || this.f1830a.j(focusedChild2)) {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        v0Var = (v0) focusedChild2.getLayoutParams();
                        if (!v0Var.f1866a.k() || v0Var.f1866a.d() < 0 || v0Var.f1866a.d() >= h1Var.b()) {
                            z3 = this.f558s;
                            z4 = this.f561v;
                            if (z3 == z4 || (viewR0 = R0(b1Var, h1Var, a0Var.f1558d, z4)) == null) {
                                a0Var.a();
                                if (this.f561v) {
                                    iB = h1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                a0Var.f1556b = iB;
                            } else {
                                a0Var.b(viewR0, u0.J(viewR0));
                                if (!h1Var.f1659g && D0()) {
                                    iD = this.f557r.d(viewR0);
                                    iB2 = this.f557r.b(viewR0);
                                    iF = this.f557r.f();
                                    iE = this.f557r.e();
                                    if (iB2 <= iF || iD >= iF) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (iD >= iE || iB2 <= iE) {
                                        z6 = false;
                                    } else {
                                        z6 = true;
                                    }
                                    if (z5 || z6) {
                                        if (a0Var.f1558d) {
                                            iF = iE;
                                        }
                                        a0Var.f1557c = iF;
                                    }
                                }
                            }
                        } else {
                            a0Var.c(focusedChild2, u0.J(focusedChild2));
                        }
                    } else {
                        z3 = this.f558s;
                        z4 = this.f561v;
                        if (z3 == z4) {
                            a0Var.a();
                            if (this.f561v) {
                                iB = h1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            a0Var.f1556b = iB;
                        } else {
                            a0Var.b(viewR0, u0.J(viewR0));
                            if (!h1Var.f1659g) {
                                iD = this.f557r.d(viewR0);
                                iB2 = this.f557r.b(viewR0);
                                iF = this.f557r.f();
                                iE = this.f557r.e();
                                if (iB2 <= iF) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (iD >= iE) {
                                    z6 = false;
                                } else {
                                    z6 = false;
                                }
                                if (z5) {
                                    if (a0Var.f1558d) {
                                        iF = iE;
                                    }
                                    a0Var.f1557c = iF;
                                } else {
                                    if (a0Var.f1558d) {
                                        iF = iE;
                                    }
                                    a0Var.f1557c = iF;
                                }
                            }
                        }
                    }
                } else {
                    a0Var.a();
                    if (this.f561v) {
                        iB = h1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    a0Var.f1556b = iB;
                }
            } else if (i4 < 0 || i4 >= h1Var.b()) {
                this.f563x = -1;
                this.f564y = Integer.MIN_VALUE;
                if (v() != 0) {
                    recyclerView = this.f1831b;
                    if (recyclerView != null) {
                        focusedChild2 = null;
                    } else {
                        focusedChild2 = null;
                    }
                    if (focusedChild2 != null) {
                        v0Var = (v0) focusedChild2.getLayoutParams();
                        if (v0Var.f1866a.k()) {
                            z3 = this.f558s;
                            z4 = this.f561v;
                            if (z3 == z4) {
                                a0Var.a();
                                if (this.f561v) {
                                    iB = h1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                a0Var.f1556b = iB;
                            } else {
                                a0Var.b(viewR0, u0.J(viewR0));
                                if (!h1Var.f1659g) {
                                    iD = this.f557r.d(viewR0);
                                    iB2 = this.f557r.b(viewR0);
                                    iF = this.f557r.f();
                                    iE = this.f557r.e();
                                    if (iB2 <= iF) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (iD >= iE) {
                                        z6 = false;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z5) {
                                        if (a0Var.f1558d) {
                                            iF = iE;
                                        }
                                        a0Var.f1557c = iF;
                                    } else {
                                        if (a0Var.f1558d) {
                                            iF = iE;
                                        }
                                        a0Var.f1557c = iF;
                                    }
                                }
                            }
                        } else {
                            z3 = this.f558s;
                            z4 = this.f561v;
                            if (z3 == z4) {
                                a0Var.a();
                                if (this.f561v) {
                                    iB = h1Var.b() - 1;
                                } else {
                                    iB = 0;
                                }
                                a0Var.f1556b = iB;
                            } else {
                                a0Var.b(viewR0, u0.J(viewR0));
                                if (!h1Var.f1659g) {
                                    iD = this.f557r.d(viewR0);
                                    iB2 = this.f557r.b(viewR0);
                                    iF = this.f557r.f();
                                    iE = this.f557r.e();
                                    if (iB2 <= iF) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    if (iD >= iE) {
                                        z6 = false;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z5) {
                                        if (a0Var.f1558d) {
                                            iF = iE;
                                        }
                                        a0Var.f1557c = iF;
                                    } else {
                                        if (a0Var.f1558d) {
                                            iF = iE;
                                        }
                                        a0Var.f1557c = iF;
                                    }
                                }
                            }
                        }
                    } else {
                        z3 = this.f558s;
                        z4 = this.f561v;
                        if (z3 == z4) {
                            a0Var.a();
                            if (this.f561v) {
                                iB = h1Var.b() - 1;
                            } else {
                                iB = 0;
                            }
                            a0Var.f1556b = iB;
                        } else {
                            a0Var.b(viewR0, u0.J(viewR0));
                            if (!h1Var.f1659g) {
                                iD = this.f557r.d(viewR0);
                                iB2 = this.f557r.b(viewR0);
                                iF = this.f557r.f();
                                iE = this.f557r.e();
                                if (iB2 <= iF) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                if (iD >= iE) {
                                    z6 = false;
                                } else {
                                    z6 = false;
                                }
                                if (z5) {
                                    if (a0Var.f1558d) {
                                        iF = iE;
                                    }
                                    a0Var.f1557c = iF;
                                } else {
                                    if (a0Var.f1558d) {
                                        iF = iE;
                                    }
                                    a0Var.f1557c = iF;
                                }
                            }
                        }
                    }
                } else {
                    a0Var.a();
                    if (this.f561v) {
                        iB = h1Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    a0Var.f1556b = iB;
                }
            } else {
                int i14 = this.f563x;
                a0Var.f1556b = i14;
                d0 d0Var2 = this.f565z;
                if (d0Var2 != null && d0Var2.f1600c >= 0) {
                    boolean z8 = d0Var2.f1602e;
                    a0Var.f1558d = z8;
                    if (z8) {
                        a0Var.f1557c = this.f557r.e() - this.f565z.f1601d;
                    } else {
                        a0Var.f1557c = this.f557r.f() + this.f565z.f1601d;
                    }
                } else if (this.f564y == Integer.MIN_VALUE) {
                    View viewQ2 = q(i14);
                    if (viewQ2 == null) {
                        if (v() > 0) {
                            a0Var.f1558d = (this.f563x < u0.J(u(0))) == this.f560u;
                        }
                        a0Var.a();
                    } else if (this.f557r.c(viewQ2) > this.f557r.g()) {
                        a0Var.a();
                    } else if (this.f557r.d(viewQ2) - this.f557r.f() < 0) {
                        a0Var.f1557c = this.f557r.f();
                        a0Var.f1558d = false;
                    } else if (this.f557r.e() - this.f557r.b(viewQ2) < 0) {
                        a0Var.f1557c = this.f557r.e();
                        a0Var.f1558d = true;
                    } else {
                        a0Var.f1557c = a0Var.f1558d ? this.f557r.h() + this.f557r.b(viewQ2) : this.f557r.d(viewQ2);
                    }
                } else {
                    boolean z9 = this.f560u;
                    a0Var.f1558d = z9;
                    if (z9) {
                        a0Var.f1557c = this.f557r.e() - this.f564y;
                    } else {
                        a0Var.f1557c = this.f557r.f() + this.f564y;
                    }
                }
            }
            a0Var.f1559e = true;
        } else if (focusedChild != null && (this.f557r.d(focusedChild) >= this.f557r.e() || this.f557r.b(focusedChild) <= this.f557r.f())) {
            a0Var.c(focusedChild, u0.J(focusedChild));
        }
        c0 c0Var = this.f556q;
        c0Var.f1588f = c0Var.f1592j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        E0(h1Var, iArr);
        int iF2 = this.f557r.f() + Math.max(0, iArr[0]);
        int iMax = Math.max(0, iArr[1]);
        f0 f0Var = this.f557r;
        int i15 = f0Var.f1629d;
        u0 u0Var = f0Var.f1643a;
        switch (i15) {
            case 0:
                iH = u0Var.H();
                break;
            default:
                iH = u0Var.F();
                break;
        }
        int i16 = iH + iMax;
        if (h1Var.f1659g && (i11 = this.f563x) != -1 && this.f564y != Integer.MIN_VALUE && (viewQ = q(i11)) != null) {
            if (this.f560u) {
                iE2 = this.f557r.e() - this.f557r.b(viewQ);
                iD2 = this.f564y;
            } else {
                iD2 = this.f557r.d(viewQ) - this.f557r.f();
                iE2 = this.f564y;
            }
            int i17 = iE2 - iD2;
            if (i17 > 0) {
                iF2 += i17;
            } else {
                i16 -= i17;
            }
        }
        if (!a0Var.f1558d ? !this.f560u : this.f560u) {
            i13 = 1;
        }
        Y0(b1Var, h1Var, a0Var, i13);
        p(b1Var);
        c0 c0Var2 = this.f556q;
        f0 f0Var2 = this.f557r;
        int i18 = f0Var2.f1629d;
        u0 u0Var2 = f0Var2.f1643a;
        switch (i18) {
            case 0:
                i5 = u0Var2.f1841l;
                break;
            default:
                i5 = u0Var2.f1842m;
                break;
        }
        if (i5 == 0) {
            switch (i18) {
                case 0:
                    i10 = u0Var2.f1843n;
                    break;
                default:
                    i10 = u0Var2.f1844o;
                    break;
            }
            if (i10 == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            z7 = false;
        }
        c0Var2.f1594l = z7;
        c0Var2.getClass();
        this.f556q.f1591i = 0;
        if (a0Var.f1558d) {
            i1(a0Var.f1556b, a0Var.f1557c);
            c0 c0Var3 = this.f556q;
            c0Var3.f1590h = iF2;
            L0(b1Var, c0Var3, h1Var, false);
            c0 c0Var4 = this.f556q;
            i7 = c0Var4.f1584b;
            int i19 = c0Var4.f1586d;
            int i20 = c0Var4.f1585c;
            if (i20 > 0) {
                i16 += i20;
            }
            h1(a0Var.f1556b, a0Var.f1557c);
            c0 c0Var5 = this.f556q;
            c0Var5.f1590h = i16;
            c0Var5.f1586d += c0Var5.f1587e;
            L0(b1Var, c0Var5, h1Var, false);
            c0 c0Var6 = this.f556q;
            i6 = c0Var6.f1584b;
            int i21 = c0Var6.f1585c;
            if (i21 > 0) {
                i1(i19, i7);
                c0 c0Var7 = this.f556q;
                c0Var7.f1590h = i21;
                L0(b1Var, c0Var7, h1Var, false);
                i7 = this.f556q.f1584b;
            }
        } else {
            h1(a0Var.f1556b, a0Var.f1557c);
            c0 c0Var8 = this.f556q;
            c0Var8.f1590h = i16;
            L0(b1Var, c0Var8, h1Var, false);
            c0 c0Var9 = this.f556q;
            i6 = c0Var9.f1584b;
            int i22 = c0Var9.f1586d;
            int i23 = c0Var9.f1585c;
            if (i23 > 0) {
                iF2 += i23;
            }
            i1(a0Var.f1556b, a0Var.f1557c);
            c0 c0Var10 = this.f556q;
            c0Var10.f1590h = iF2;
            c0Var10.f1586d += c0Var10.f1587e;
            L0(b1Var, c0Var10, h1Var, false);
            c0 c0Var11 = this.f556q;
            int i24 = c0Var11.f1584b;
            int i25 = c0Var11.f1585c;
            if (i25 > 0) {
                h1(i22, i6);
                c0 c0Var12 = this.f556q;
                c0Var12.f1590h = i25;
                L0(b1Var, c0Var12, h1Var, false);
                i6 = this.f556q.f1584b;
            }
            i7 = i24;
        }
        if (v() > 0) {
            if (this.f560u ^ this.f561v) {
                int iS1 = S0(i6, b1Var, h1Var, true);
                i8 = i7 + iS1;
                i9 = i6 + iS1;
                iS0 = T0(i8, b1Var, h1Var, false);
            } else {
                int iT0 = T0(i7, b1Var, h1Var, true);
                i8 = i7 + iT0;
                i9 = i6 + iT0;
                iS0 = S0(i9, b1Var, h1Var, false);
            }
            i7 = i8 + iS0;
            i6 = i9 + iS0;
        }
        if (h1Var.f1663k && v() != 0 && !h1Var.f1659g && D0()) {
            List list2 = b1Var.f1576d;
            int size = list2.size();
            int iJ = u0.J(u(0));
            int iC = 0;
            int iC2 = 0;
            for (int i26 = 0; i26 < size; i26++) {
                l1 l1Var = (l1) list2.get(i26);
                if (!l1Var.k()) {
                    boolean z10 = l1Var.d() < iJ;
                    boolean z11 = this.f560u;
                    View view = l1Var.f1711a;
                    if (z10 != z11) {
                        iC += this.f557r.c(view);
                    } else {
                        iC2 += this.f557r.c(view);
                    }
                }
            }
            this.f556q.f1593k = list2;
            if (iC > 0) {
                i1(u0.J(V0()), i7);
                c0 c0Var13 = this.f556q;
                c0Var13.f1590h = iC;
                c0Var13.f1585c = 0;
                c0Var13.a(null);
                L0(b1Var, this.f556q, h1Var, false);
            }
            if (iC2 > 0) {
                h1(u0.J(U0()), i6);
                c0 c0Var14 = this.f556q;
                c0Var14.f1590h = iC2;
                c0Var14.f1585c = 0;
                list = null;
                c0Var14.a(null);
                L0(b1Var, this.f556q, h1Var, false);
            } else {
                list = null;
            }
            this.f556q.f1593k = list;
        }
        if (h1Var.f1659g) {
            a0Var.d();
        } else {
            f0 f0Var3 = this.f557r;
            f0Var3.f1644b = f0Var3.g();
        }
        this.f558s = this.f561v;
    }

    public void f1(boolean z3) {
        c(null);
        if (this.f561v == z3) {
            return;
        }
        this.f561v = z3;
        p0();
    }

    @Override // f1.u0
    public void g0(h1 h1Var) {
        this.f565z = null;
        this.f563x = -1;
        this.f564y = Integer.MIN_VALUE;
        this.A.d();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    public final void g1(int i4, int i5, boolean z3, h1 h1Var) {
        int i6;
        boolean z4;
        int iF;
        int iH;
        int i7;
        c0 c0Var = this.f556q;
        f0 f0Var = this.f557r;
        int i8 = f0Var.f1629d;
        u0 u0Var = f0Var.f1643a;
        switch (i8) {
            case 0:
                i6 = u0Var.f1841l;
                break;
            default:
                i6 = u0Var.f1842m;
                break;
        }
        if (i6 == 0) {
            switch (i8) {
                case 0:
                    i7 = u0Var.f1843n;
                    break;
                default:
                    i7 = u0Var.f1844o;
                    break;
            }
            if (i7 == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        c0Var.f1594l = z4;
        c0Var.f1588f = i4;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        E0(h1Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z5 = i4 == 1;
        c0 c0Var2 = this.f556q;
        int i9 = z5 ? iMax2 : iMax;
        c0Var2.f1590h = i9;
        if (!z5) {
            iMax = iMax2;
        }
        c0Var2.f1591i = iMax;
        if (z5) {
            f0 f0Var2 = this.f557r;
            int i10 = f0Var2.f1629d;
            u0 u0Var2 = f0Var2.f1643a;
            switch (i10) {
                case 0:
                    iH = u0Var2.H();
                    break;
                default:
                    iH = u0Var2.F();
                    break;
            }
            c0Var2.f1590h = iH + i9;
            View viewU0 = U0();
            c0 c0Var3 = this.f556q;
            c0Var3.f1587e = this.f560u ? -1 : 1;
            int iJ = u0.J(viewU0);
            c0 c0Var4 = this.f556q;
            c0Var3.f1586d = iJ + c0Var4.f1587e;
            c0Var4.f1584b = this.f557r.b(viewU0);
            iF = this.f557r.b(viewU0) - this.f557r.e();
        } else {
            View viewV0 = V0();
            c0 c0Var5 = this.f556q;
            c0Var5.f1590h = this.f557r.f() + c0Var5.f1590h;
            c0 c0Var6 = this.f556q;
            c0Var6.f1587e = this.f560u ? 1 : -1;
            int iJ2 = u0.J(viewV0);
            c0 c0Var7 = this.f556q;
            c0Var6.f1586d = iJ2 + c0Var7.f1587e;
            c0Var7.f1584b = this.f557r.d(viewV0);
            iF = (-this.f557r.d(viewV0)) + this.f557r.f();
        }
        c0 c0Var8 = this.f556q;
        c0Var8.f1585c = i5;
        if (z3) {
            c0Var8.f1585c = i5 - iF;
        }
        c0Var8.f1589g = iF;
    }

    @Override // f1.u0
    public final void h(int i4, int i5, h1 h1Var, q qVar) {
        if (this.f555p != 0) {
            i4 = i5;
        }
        if (v() == 0 || i4 == 0) {
            return;
        }
        K0();
        g1(i4 > 0 ? 1 : -1, Math.abs(i4), true, h1Var);
        F0(h1Var, this.f556q, qVar);
    }

    @Override // f1.u0
    public final void h0(Parcelable parcelable) {
        if (parcelable instanceof d0) {
            d0 d0Var = (d0) parcelable;
            this.f565z = d0Var;
            if (this.f563x != -1) {
                d0Var.f1600c = -1;
            }
            p0();
        }
    }

    public final void h1(int i4, int i5) {
        this.f556q.f1585c = this.f557r.e() - i5;
        c0 c0Var = this.f556q;
        c0Var.f1587e = this.f560u ? -1 : 1;
        c0Var.f1586d = i4;
        c0Var.f1588f = 1;
        c0Var.f1584b = i5;
        c0Var.f1589g = Integer.MIN_VALUE;
    }

    @Override // f1.u0
    public final void i(int i4, q qVar) {
        boolean z3;
        int i5;
        d0 d0Var = this.f565z;
        if (d0Var == null || (i5 = d0Var.f1600c) < 0) {
            b1();
            z3 = this.f560u;
            i5 = this.f563x;
            if (i5 == -1) {
                i5 = z3 ? i4 - 1 : 0;
            }
        } else {
            z3 = d0Var.f1602e;
        }
        int i6 = z3 ? -1 : 1;
        for (int i7 = 0; i7 < this.C && i5 >= 0 && i5 < i4; i7++) {
            qVar.a(i5, 0);
            i5 += i6;
        }
    }

    @Override // f1.u0
    public final Parcelable i0() {
        d0 d0Var = this.f565z;
        if (d0Var != null) {
            d0 d0Var2 = new d0();
            d0Var2.f1600c = d0Var.f1600c;
            d0Var2.f1601d = d0Var.f1601d;
            d0Var2.f1602e = d0Var.f1602e;
            return d0Var2;
        }
        d0 d0Var3 = new d0();
        if (v() > 0) {
            K0();
            boolean z3 = this.f558s ^ this.f560u;
            d0Var3.f1602e = z3;
            if (z3) {
                View viewU0 = U0();
                d0Var3.f1601d = this.f557r.e() - this.f557r.b(viewU0);
                d0Var3.f1600c = u0.J(viewU0);
            } else {
                View viewV0 = V0();
                d0Var3.f1600c = u0.J(viewV0);
                d0Var3.f1601d = this.f557r.d(viewV0) - this.f557r.f();
            }
        } else {
            d0Var3.f1600c = -1;
        }
        return d0Var3;
    }

    public final void i1(int i4, int i5) {
        this.f556q.f1585c = i5 - this.f557r.f();
        c0 c0Var = this.f556q;
        c0Var.f1586d = i4;
        c0Var.f1587e = this.f560u ? 1 : -1;
        c0Var.f1588f = -1;
        c0Var.f1584b = i5;
        c0Var.f1589g = Integer.MIN_VALUE;
    }

    @Override // f1.u0
    public final int j(h1 h1Var) {
        return G0(h1Var);
    }

    @Override // f1.u0
    public int k(h1 h1Var) {
        return H0(h1Var);
    }

    @Override // f1.u0
    public int l(h1 h1Var) {
        return I0(h1Var);
    }

    @Override // f1.u0
    public final int m(h1 h1Var) {
        return G0(h1Var);
    }

    @Override // f1.u0
    public int n(h1 h1Var) {
        return H0(h1Var);
    }

    @Override // f1.u0
    public int o(h1 h1Var) {
        return I0(h1Var);
    }

    @Override // f1.u0
    public final View q(int i4) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iJ = i4 - u0.J(u(0));
        if (iJ >= 0 && iJ < iV) {
            View viewU = u(iJ);
            if (u0.J(viewU) == i4) {
                return viewU;
            }
        }
        return super.q(i4);
    }

    @Override // f1.u0
    public int q0(int i4, b1 b1Var, h1 h1Var) {
        if (this.f555p == 1) {
            return 0;
        }
        return c1(i4, b1Var, h1Var);
    }

    @Override // f1.u0
    public v0 r() {
        return new v0(-2, -2);
    }

    @Override // f1.u0
    public final void r0(int i4) {
        this.f563x = i4;
        this.f564y = Integer.MIN_VALUE;
        d0 d0Var = this.f565z;
        if (d0Var != null) {
            d0Var.f1600c = -1;
        }
        p0();
    }

    @Override // f1.u0
    public int s0(int i4, b1 b1Var, h1 h1Var) {
        if (this.f555p == 0) {
            return 0;
        }
        return c1(i4, b1Var, h1Var);
    }

    @Override // f1.u0
    public final boolean z0() {
        if (this.f1842m == 1073741824 || this.f1841l == 1073741824) {
            return false;
        }
        int iV = v();
        for (int i4 = 0; i4 < iV; i4++) {
            ViewGroup.LayoutParams layoutParams = u(i4).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f555p = 1;
        this.f559t = false;
        this.f560u = false;
        this.f561v = false;
        this.f562w = true;
        this.f563x = -1;
        this.f564y = Integer.MIN_VALUE;
        this.f565z = null;
        this.A = new a0();
        this.B = new b0();
        this.C = 2;
        this.D = new int[2];
        t0 t0VarK = u0.K(context, attributeSet, i4, i5);
        e1(t0VarK.f1819a);
        boolean z3 = t0VarK.f1821c;
        c(null);
        if (z3 != this.f559t) {
            this.f559t = z3;
            p0();
        }
        f1(t0VarK.f1822d);
    }
}
