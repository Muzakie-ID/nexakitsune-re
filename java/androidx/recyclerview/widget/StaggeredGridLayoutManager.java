package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import f1.b1;
import f1.e0;
import f1.f0;
import f1.g0;
import f1.g1;
import f1.h1;
import f1.l;
import f1.p1;
import f1.q;
import f1.q1;
import f1.s1;
import f1.t0;
import f1.t1;
import f1.u0;
import f1.v0;
import f1.x1;
import f1.z;
import g2.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.WeakHashMap;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends u0 implements g1 {
    public final x1 B;
    public final int C;
    public boolean D;
    public boolean E;
    public s1 F;
    public final Rect G;
    public final p1 H;
    public final boolean I;
    public int[] J;
    public final l K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f618p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final t1[] f619q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g0 f620r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final g0 f621s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f622t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f623u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final z f624v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f625w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final BitSet f627y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f626x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f628z = -1;
    public int A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        this.f618p = -1;
        this.f625w = false;
        x1 x1Var = new x1(1);
        this.B = x1Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new p1(this);
        this.I = true;
        this.K = new l(2, this);
        t0 t0VarK = u0.K(context, attributeSet, i4, i5);
        int i6 = t0VarK.f1819a;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i6 != this.f622t) {
            this.f622t = i6;
            g0 g0Var = this.f620r;
            this.f620r = this.f621s;
            this.f621s = g0Var;
            p0();
        }
        int i7 = t0VarK.f1820b;
        c(null);
        if (i7 != this.f618p) {
            x1Var.d();
            p0();
            this.f618p = i7;
            this.f627y = new BitSet(this.f618p);
            this.f619q = new t1[this.f618p];
            for (int i8 = 0; i8 < this.f618p; i8++) {
                this.f619q[i8] = new t1(this, i8);
            }
            p0();
        }
        boolean z3 = t0VarK.f1821c;
        c(null);
        s1 s1Var = this.F;
        if (s1Var != null && s1Var.f1814j != z3) {
            s1Var.f1814j = z3;
        }
        this.f625w = z3;
        p0();
        z zVar = new z();
        zVar.f1910a = true;
        zVar.f1915f = 0;
        zVar.f1916g = 0;
        this.f624v = zVar;
        this.f620r = g0.a(this, this.f622t);
        this.f621s = g0.a(this, 1 - this.f622t);
    }

    public static int h1(int i4, int i5, int i6) {
        if (i5 == 0 && i6 == 0) {
            return i4;
        }
        int mode = View.MeasureSpec.getMode(i4);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i4) - i5) - i6), mode) : i4;
    }

    @Override // f1.u0
    public final void B0(RecyclerView recyclerView, int i4) {
        e0 e0Var = new e0(recyclerView.getContext());
        e0Var.f1607a = i4;
        C0(e0Var);
    }

    @Override // f1.u0
    public final boolean D0() {
        return this.F == null;
    }

    public final int E0(int i4) {
        if (v() == 0) {
            return this.f626x ? 1 : -1;
        }
        return (i4 < O0()) != this.f626x ? -1 : 1;
    }

    public final boolean F0() {
        int iO0;
        if (v() != 0 && this.C != 0 && this.f1836g) {
            if (this.f626x) {
                iO0 = P0();
                O0();
            } else {
                iO0 = O0();
                P0();
            }
            x1 x1Var = this.B;
            if (iO0 == 0 && T0() != null) {
                x1Var.d();
                this.f1835f = true;
                p0();
                return true;
            }
        }
        return false;
    }

    public final int G0(h1 h1Var) {
        if (v() == 0) {
            return 0;
        }
        g0 g0Var = this.f620r;
        boolean z3 = this.I;
        return j.u(h1Var, g0Var, L0(!z3), K0(!z3), this, this.I);
    }

    public final int H0(h1 h1Var) {
        if (v() == 0) {
            return 0;
        }
        g0 g0Var = this.f620r;
        boolean z3 = this.I;
        return j.v(h1Var, g0Var, L0(!z3), K0(!z3), this, this.I, this.f626x);
    }

    public final int I0(h1 h1Var) {
        if (v() == 0) {
            return 0;
        }
        g0 g0Var = this.f620r;
        boolean z3 = this.I;
        return j.w(h1Var, g0Var, L0(!z3), K0(!z3), this, this.I);
    }

    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public final int J0(b1 b1Var, z zVar, h1 h1Var) {
        t1 t1Var;
        ?? r6;
        int i4;
        int iH;
        int iC;
        int iF;
        int iC2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        int i10 = 1;
        this.f627y.set(0, this.f618p, true);
        z zVar2 = this.f624v;
        int i11 = zVar2.f1918i ? zVar.f1914e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : zVar.f1914e == 1 ? zVar.f1916g + zVar.f1911b : zVar.f1915f - zVar.f1911b;
        int i12 = zVar.f1914e;
        for (int i13 = 0; i13 < this.f618p; i13++) {
            if (!this.f619q[i13].f1823a.isEmpty()) {
                g1(this.f619q[i13], i12, i11);
            }
        }
        int iE = this.f626x ? this.f620r.e() : this.f620r.f();
        boolean z3 = false;
        while (true) {
            int i14 = zVar.f1912c;
            if (((i14 < 0 || i14 >= h1Var.b()) ? i9 : i10) == 0 || (!zVar2.f1918i && this.f627y.isEmpty())) {
                break;
            }
            View viewD = b1Var.d(zVar.f1912c);
            zVar.f1912c += zVar.f1913d;
            q1 q1Var = (q1) viewD.getLayoutParams();
            int iD = q1Var.f1866a.d();
            x1 x1Var = this.B;
            int[] iArr = (int[]) x1Var.f1882b;
            int i15 = (iArr == null || iD >= iArr.length) ? -1 : iArr[iD];
            if (i15 == -1) {
                if (X0(zVar.f1914e)) {
                    i8 = this.f618p - i10;
                    i7 = -1;
                    i6 = -1;
                } else {
                    i6 = i10;
                    i7 = this.f618p;
                    i8 = i9;
                }
                t1 t1Var2 = null;
                if (zVar.f1914e == i10) {
                    int iF2 = this.f620r.f();
                    int i16 = Integer.MAX_VALUE;
                    while (i8 != i7) {
                        t1 t1Var3 = this.f619q[i8];
                        int iF3 = t1Var3.f(iF2);
                        if (iF3 < i16) {
                            i16 = iF3;
                            t1Var2 = t1Var3;
                        }
                        i8 += i6;
                    }
                } else {
                    int iE2 = this.f620r.e();
                    int i17 = Integer.MIN_VALUE;
                    while (i8 != i7) {
                        t1 t1Var4 = this.f619q[i8];
                        int iH2 = t1Var4.h(iE2);
                        if (iH2 > i17) {
                            t1Var2 = t1Var4;
                            i17 = iH2;
                        }
                        i8 += i6;
                    }
                }
                t1Var = t1Var2;
                x1Var.e(iD);
                ((int[]) x1Var.f1882b)[iD] = t1Var.f1827e;
            } else {
                t1Var = this.f619q[i15];
            }
            q1Var.f1789e = t1Var;
            if (zVar.f1914e == 1) {
                r6 = 0;
                b(viewD, -1, false);
            } else {
                r6 = 0;
                b(viewD, 0, false);
            }
            if (this.f622t == 1) {
                i4 = 1;
                V0(viewD, u0.w(this.f623u, this.f1841l, r6, ((ViewGroup.MarginLayoutParams) q1Var).width, r6), u0.w(this.f1844o, this.f1842m, F() + I(), ((ViewGroup.MarginLayoutParams) q1Var).height, true));
            } else {
                i4 = 1;
                V0(viewD, u0.w(this.f1843n, this.f1841l, H() + G(), ((ViewGroup.MarginLayoutParams) q1Var).width, true), u0.w(this.f623u, this.f1842m, 0, ((ViewGroup.MarginLayoutParams) q1Var).height, false));
            }
            if (zVar.f1914e == i4) {
                iC = t1Var.f(iE);
                iH = this.f620r.c(viewD) + iC;
            } else {
                iH = t1Var.h(iE);
                iC = iH - this.f620r.c(viewD);
            }
            if (zVar.f1914e == 1) {
                t1 t1Var5 = q1Var.f1789e;
                t1Var5.getClass();
                q1 q1Var2 = (q1) viewD.getLayoutParams();
                q1Var2.f1789e = t1Var5;
                ArrayList arrayList = t1Var5.f1823a;
                arrayList.add(viewD);
                t1Var5.f1825c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    t1Var5.f1824b = Integer.MIN_VALUE;
                }
                if (q1Var2.f1866a.k() || q1Var2.f1866a.n()) {
                    t1Var5.f1826d = t1Var5.f1828f.f620r.c(viewD) + t1Var5.f1826d;
                }
            } else {
                t1 t1Var6 = q1Var.f1789e;
                t1Var6.getClass();
                q1 q1Var3 = (q1) viewD.getLayoutParams();
                q1Var3.f1789e = t1Var6;
                ArrayList arrayList2 = t1Var6.f1823a;
                arrayList2.add(0, viewD);
                t1Var6.f1824b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    t1Var6.f1825c = Integer.MIN_VALUE;
                }
                if (q1Var3.f1866a.k() || q1Var3.f1866a.n()) {
                    t1Var6.f1826d = t1Var6.f1828f.f620r.c(viewD) + t1Var6.f1826d;
                }
            }
            if (U0() && this.f622t == 1) {
                iC2 = this.f621s.e() - (((this.f618p - 1) - t1Var.f1827e) * this.f623u);
                iF = iC2 - this.f621s.c(viewD);
            } else {
                iF = this.f621s.f() + (t1Var.f1827e * this.f623u);
                iC2 = this.f621s.c(viewD) + iF;
            }
            if (this.f622t == 1) {
                u0.P(viewD, iF, iC, iC2, iH);
            } else {
                u0.P(viewD, iC, iF, iH, iC2);
            }
            g1(t1Var, zVar2.f1914e, i11);
            Z0(b1Var, zVar2);
            if (zVar2.f1917h && viewD.hasFocusable()) {
                i5 = 0;
                this.f627y.set(t1Var.f1827e, false);
            } else {
                i5 = 0;
            }
            i9 = i5;
            i10 = 1;
            z3 = true;
        }
        int i18 = i9;
        if (!z3) {
            Z0(b1Var, zVar2);
        }
        int iF4 = zVar2.f1914e == -1 ? this.f620r.f() - R0(this.f620r.f()) : Q0(this.f620r.e()) - this.f620r.e();
        return iF4 > 0 ? Math.min(zVar.f1911b, iF4) : i18;
    }

    public final View K0(boolean z3) {
        int iF = this.f620r.f();
        int iE = this.f620r.e();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iD = this.f620r.d(viewU);
            int iB = this.f620r.b(viewU);
            if (iB > iF && iD < iE) {
                if (iB <= iE || !z3) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View L0(boolean z3) {
        int iF = this.f620r.f();
        int iE = this.f620r.e();
        int iV = v();
        View view = null;
        for (int i4 = 0; i4 < iV; i4++) {
            View viewU = u(i4);
            int iD = this.f620r.d(viewU);
            if (this.f620r.b(viewU) > iF && iD < iE) {
                if (iD >= iF || !z3) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void M0(b1 b1Var, h1 h1Var, boolean z3) {
        int iE;
        int iQ0 = Q0(Integer.MIN_VALUE);
        if (iQ0 != Integer.MIN_VALUE && (iE = this.f620r.e() - iQ0) > 0) {
            int i4 = iE - (-d1(-iE, b1Var, h1Var));
            if (!z3 || i4 <= 0) {
                return;
            }
            this.f620r.k(i4);
        }
    }

    @Override // f1.u0
    public final boolean N() {
        return this.C != 0;
    }

    public final void N0(b1 b1Var, h1 h1Var, boolean z3) {
        int iF;
        int iR0 = R0(Integer.MAX_VALUE);
        if (iR0 != Integer.MAX_VALUE && (iF = iR0 - this.f620r.f()) > 0) {
            int iD1 = iF - d1(iF, b1Var, h1Var);
            if (!z3 || iD1 <= 0) {
                return;
            }
            this.f620r.k(-iD1);
        }
    }

    public final int O0() {
        if (v() == 0) {
            return 0;
        }
        return u0.J(u(0));
    }

    public final int P0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return u0.J(u(iV - 1));
    }

    @Override // f1.u0
    public final void Q(int i4) {
        super.Q(i4);
        for (int i5 = 0; i5 < this.f618p; i5++) {
            t1 t1Var = this.f619q[i5];
            int i6 = t1Var.f1824b;
            if (i6 != Integer.MIN_VALUE) {
                t1Var.f1824b = i6 + i4;
            }
            int i7 = t1Var.f1825c;
            if (i7 != Integer.MIN_VALUE) {
                t1Var.f1825c = i7 + i4;
            }
        }
    }

    public final int Q0(int i4) {
        int iF = this.f619q[0].f(i4);
        for (int i5 = 1; i5 < this.f618p; i5++) {
            int iF2 = this.f619q[i5].f(i4);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    @Override // f1.u0
    public final void R(int i4) {
        super.R(i4);
        for (int i5 = 0; i5 < this.f618p; i5++) {
            t1 t1Var = this.f619q[i5];
            int i6 = t1Var.f1824b;
            if (i6 != Integer.MIN_VALUE) {
                t1Var.f1824b = i6 + i4;
            }
            int i7 = t1Var.f1825c;
            if (i7 != Integer.MIN_VALUE) {
                t1Var.f1825c = i7 + i4;
            }
        }
    }

    public final int R0(int i4) {
        int iH = this.f619q[0].h(i4);
        for (int i5 = 1; i5 < this.f618p; i5++) {
            int iH2 = this.f619q[i5].h(i4);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    @Override // f1.u0
    public final void S() {
        this.B.d();
        for (int i4 = 0; i4 < this.f618p; i4++) {
            this.f619q[i4].b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void S0(int i4, int i5, int i6) {
        int i7;
        int i8;
        x1 x1Var;
        int iP0;
        int iP1 = this.f626x ? P0() : O0();
        if (i6 == 8) {
            if (i4 < i5) {
                i7 = i5 + 1;
            } else {
                i7 = i4 + 1;
                i8 = i5;
            }
            x1Var = this.B;
            x1Var.g(i8);
            if (i6 != 1) {
                x1Var.i(i4, i5);
            } else if (i6 != 2) {
                x1Var.j(i4, i5);
            } else if (i6 == 8) {
                x1Var.j(i4, 1);
                x1Var.i(i5, 1);
            }
            if (i7 <= iP1) {
                return;
            }
            if (this.f626x) {
                iP0 = O0();
            } else {
                iP0 = P0();
            }
            if (i8 <= iP0) {
                p0();
            }
        }
        i7 = i4 + i5;
        i8 = i4;
        x1Var = this.B;
        x1Var.g(i8);
        if (i6 != 1) {
            x1Var.i(i4, i5);
        } else if (i6 != 2) {
            x1Var.j(i4, i5);
        } else if (i6 == 8) {
            x1Var.j(i4, 1);
            x1Var.i(i5, 1);
        }
        if (i7 <= iP1) {
            return;
        }
        if (this.f626x) {
            iP0 = O0();
        } else {
            iP0 = P0();
        }
        if (i8 <= iP0) {
            p0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x002c A[SYNTHETIC] */
    public final View T0() {
        boolean z3;
        boolean z4;
        int iV = v();
        int i4 = iV - 1;
        BitSet bitSet = new BitSet(this.f618p);
        bitSet.set(0, this.f618p, true);
        byte b4 = (this.f622t == 1 && U0()) ? (byte) 1 : (byte) -1;
        if (this.f626x) {
            iV = -1;
        } else {
            i4 = 0;
        }
        int i5 = i4 < iV ? 1 : -1;
        while (i4 != iV) {
            View viewU = u(i4);
            q1 q1Var = (q1) viewU.getLayoutParams();
            if (bitSet.get(q1Var.f1789e.f1827e)) {
                t1 t1Var = q1Var.f1789e;
                if (this.f626x) {
                    int i6 = t1Var.f1825c;
                    if (i6 == Integer.MIN_VALUE) {
                        t1Var.a();
                        i6 = t1Var.f1825c;
                    }
                    if (i6 < this.f620r.e()) {
                        ArrayList arrayList = t1Var.f1823a;
                        ((q1) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(q1Var.f1789e.f1827e);
                } else {
                    int i7 = t1Var.f1824b;
                    if (i7 == Integer.MIN_VALUE) {
                        View view = (View) t1Var.f1823a.get(0);
                        q1 q1Var2 = (q1) view.getLayoutParams();
                        t1Var.f1824b = t1Var.f1828f.f620r.d(view);
                        q1Var2.getClass();
                        i7 = t1Var.f1824b;
                    }
                    if (i7 > this.f620r.f()) {
                        ((q1) ((View) t1Var.f1823a.get(0)).getLayoutParams()).getClass();
                        return viewU;
                    }
                    bitSet.clear(q1Var.f1789e.f1827e);
                }
            }
            i4 += i5;
            if (i4 != iV) {
                View viewU2 = u(i4);
                if (this.f626x) {
                    int iB = this.f620r.b(viewU);
                    int iB2 = this.f620r.b(viewU2);
                    if (iB < iB2) {
                        return viewU;
                    }
                    if (iB == iB2) {
                        if (q1Var.f1789e.f1827e - ((q1) viewU2.getLayoutParams()).f1789e.f1827e < 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (b4 < 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 != z4) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iD = this.f620r.d(viewU);
                    int iD2 = this.f620r.d(viewU2);
                    if (iD > iD2) {
                        return viewU;
                    }
                    if (iD == iD2) {
                        if (q1Var.f1789e.f1827e - ((q1) viewU2.getLayoutParams()).f1789e.f1827e < 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (b4 < 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 != z4) {
                            return viewU;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    @Override // f1.u0
    public final void U(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f1831b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i4 = 0; i4 < this.f618p; i4++) {
            this.f619q[i4].b();
        }
        recyclerView.requestLayout();
    }

    public final boolean U0() {
        return E() == 1;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0057  */
    /* JADX WARN: Code duplicated, block: B:46:0x005f  */
    @Override // f1.u0
    public final View V(View view, int i4, b1 b1Var, h1 h1Var) {
        View viewE;
        int i5;
        if (v() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView == null || (viewE = recyclerView.E(view)) == null || this.f1830a.j(viewE)) {
            viewE = null;
        }
        if (viewE == null) {
            return null;
        }
        c1();
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 17) {
                    if (i4 != 33) {
                        if (i4 == 66 ? this.f622t == 0 : !(i4 != 130 || this.f622t != 1)) {
                            i5 = 1;
                        }
                    } else if (this.f622t == 1) {
                        i5 = -1;
                    }
                    i5 = Integer.MIN_VALUE;
                } else if (this.f622t == 0) {
                    i5 = -1;
                } else {
                    i5 = Integer.MIN_VALUE;
                }
            } else if (this.f622t != 1 && U0()) {
                i5 = -1;
            } else {
                i5 = 1;
            }
        } else if (this.f622t != 1 && U0()) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        if (i5 == Integer.MIN_VALUE) {
            return null;
        }
        q1 q1Var = (q1) viewE.getLayoutParams();
        q1Var.getClass();
        t1 t1Var = q1Var.f1789e;
        int iP0 = i5 == 1 ? P0() : O0();
        f1(iP0, h1Var);
        e1(i5);
        z zVar = this.f624v;
        zVar.f1912c = zVar.f1913d + iP0;
        zVar.f1911b = (int) (this.f620r.g() * 0.33333334f);
        zVar.f1917h = true;
        zVar.f1910a = false;
        J0(b1Var, zVar, h1Var);
        this.D = this.f626x;
        View viewG = t1Var.g(iP0, i5);
        if (viewG != null && viewG != viewE) {
            return viewG;
        }
        if (X0(i5)) {
            for (int i6 = this.f618p - 1; i6 >= 0; i6--) {
                View viewG2 = this.f619q[i6].g(iP0, i5);
                if (viewG2 != null && viewG2 != viewE) {
                    return viewG2;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f618p; i7++) {
                View viewG3 = this.f619q[i7].g(iP0, i5);
                if (viewG3 != null && viewG3 != viewE) {
                    return viewG3;
                }
            }
        }
        boolean z3 = (this.f625w ^ true) == (i5 == -1);
        View viewQ = q(z3 ? t1Var.c() : t1Var.d());
        if (viewQ != null && viewQ != viewE) {
            return viewQ;
        }
        if (X0(i5)) {
            for (int i8 = this.f618p - 1; i8 >= 0; i8--) {
                if (i8 != t1Var.f1827e) {
                    View viewQ2 = q(z3 ? this.f619q[i8].c() : this.f619q[i8].d());
                    if (viewQ2 != null && viewQ2 != viewE) {
                        return viewQ2;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f618p; i9++) {
                View viewQ3 = q(z3 ? this.f619q[i9].c() : this.f619q[i9].d());
                if (viewQ3 != null && viewQ3 != viewE) {
                    return viewQ3;
                }
            }
        }
        return null;
    }

    public final void V0(View view, int i4, int i5) {
        RecyclerView recyclerView = this.f1831b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.N(view));
        }
        q1 q1Var = (q1) view.getLayoutParams();
        int iH1 = h1(i4, ((ViewGroup.MarginLayoutParams) q1Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) q1Var).rightMargin + rect.right);
        int iH2 = h1(i5, ((ViewGroup.MarginLayoutParams) q1Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) q1Var).bottomMargin + rect.bottom);
        if (y0(view, iH1, iH2, q1Var)) {
            view.measure(iH1, iH2);
        }
    }

    @Override // f1.u0
    public final void W(AccessibilityEvent accessibilityEvent) {
        super.W(accessibilityEvent);
        if (v() > 0) {
            View viewL0 = L0(false);
            View viewK0 = K0(false);
            if (viewL0 == null || viewK0 == null) {
                return;
            }
            int iJ = u0.J(viewL0);
            int iJ2 = u0.J(viewK0);
            if (iJ < iJ2) {
                accessibilityEvent.setFromIndex(iJ);
                accessibilityEvent.setToIndex(iJ2);
            } else {
                accessibilityEvent.setFromIndex(iJ2);
                accessibilityEvent.setToIndex(iJ);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:116:0x01da  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:261:0x042c  */
    /* JADX WARN: Code duplicated, block: B:272:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x01ea A[SYNTHETIC] */
    public final void W0(b1 b1Var, h1 h1Var, boolean z3) {
        int i4;
        int i5;
        boolean z4;
        int i6;
        int i7;
        s1 s1Var;
        int iV;
        int i8;
        int iJ;
        int iJ2;
        int iV2;
        int i9;
        s1 s1Var2 = this.F;
        p1 p1Var = this.H;
        if (!(s1Var2 == null && this.f628z == -1) && h1Var.b() == 0) {
            k0(b1Var);
            p1Var.a();
            return;
        }
        boolean z5 = (p1Var.f1776e && this.f628z == -1 && this.F == null) ? false : true;
        x1 x1Var = this.B;
        StaggeredGridLayoutManager staggeredGridLayoutManager = p1Var.f1778g;
        if (z5) {
            p1Var.a();
            s1 s1Var3 = this.F;
            if (s1Var3 != null) {
                int i10 = s1Var3.f1809e;
                if (i10 > 0) {
                    if (i10 == this.f618p) {
                        for (int i11 = 0; i11 < this.f618p; i11++) {
                            this.f619q[i11].b();
                            s1 s1Var4 = this.F;
                            int iE = s1Var4.f1810f[i11];
                            if (iE != Integer.MIN_VALUE) {
                                iE += s1Var4.f1815k ? this.f620r.e() : this.f620r.f();
                            }
                            t1 t1Var = this.f619q[i11];
                            t1Var.f1824b = iE;
                            t1Var.f1825c = iE;
                        }
                    } else {
                        s1Var3.f1810f = null;
                        s1Var3.f1809e = 0;
                        s1Var3.f1811g = 0;
                        s1Var3.f1812h = null;
                        s1Var3.f1813i = null;
                        s1Var3.f1807c = s1Var3.f1808d;
                    }
                }
                s1 s1Var5 = this.F;
                this.E = s1Var5.f1816l;
                boolean z6 = s1Var5.f1814j;
                c(null);
                s1 s1Var6 = this.F;
                if (s1Var6 != null && s1Var6.f1814j != z6) {
                    s1Var6.f1814j = z6;
                }
                this.f625w = z6;
                p0();
                c1();
                s1 s1Var7 = this.F;
                int i12 = s1Var7.f1807c;
                if (i12 != -1) {
                    this.f628z = i12;
                    p1Var.f1774c = s1Var7.f1815k;
                } else {
                    p1Var.f1774c = this.f626x;
                }
                if (s1Var7.f1811g > 1) {
                    x1Var.f1882b = s1Var7.f1812h;
                    x1Var.f1883c = s1Var7.f1813i;
                }
            } else {
                c1();
                p1Var.f1774c = this.f626x;
            }
            if (h1Var.f1659g || (i9 = this.f628z) == -1) {
                if (this.D) {
                    int iB = h1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iJ2 = 0;
                            break;
                        }
                        iJ2 = u0.J(u(iV2));
                        if (iJ2 < 0 && iJ2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = h1Var.b();
                    iV = v();
                    i8 = 0;
                    while (true) {
                        if (i8 >= iV) {
                            iJ2 = 0;
                            break;
                        }
                        iJ = u0.J(u(i8));
                        if (iJ < 0 && iJ < iB2) {
                            iJ2 = iJ;
                            break;
                        }
                        i8++;
                    }
                }
                p1Var.f1772a = iJ2;
                p1Var.f1773b = Integer.MIN_VALUE;
            } else if (i9 < 0 || i9 >= h1Var.b()) {
                this.f628z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = h1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iJ2 = 0;
                            break;
                        } else {
                            iJ2 = u0.J(u(iV2));
                            if (iJ2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = h1Var.b();
                    iV = v();
                    i8 = 0;
                    while (true) {
                        if (i8 >= iV) {
                            iJ2 = 0;
                            break;
                        } else {
                            iJ = u0.J(u(i8));
                            if (iJ < 0) {
                            }
                            i8++;
                        }
                    }
                }
                p1Var.f1772a = iJ2;
                p1Var.f1773b = Integer.MIN_VALUE;
            } else {
                s1 s1Var8 = this.F;
                if (s1Var8 == null || s1Var8.f1807c == -1 || s1Var8.f1809e < 1) {
                    View viewQ = q(this.f628z);
                    if (viewQ != null) {
                        p1Var.f1772a = this.f626x ? P0() : O0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (p1Var.f1774c) {
                                p1Var.f1773b = (this.f620r.e() - this.A) - this.f620r.b(viewQ);
                            } else {
                                p1Var.f1773b = (this.f620r.f() + this.A) - this.f620r.d(viewQ);
                            }
                        } else if (this.f620r.c(viewQ) > this.f620r.g()) {
                            p1Var.f1773b = p1Var.f1774c ? this.f620r.e() : this.f620r.f();
                        } else {
                            int iD = this.f620r.d(viewQ) - this.f620r.f();
                            if (iD < 0) {
                                p1Var.f1773b = -iD;
                            } else {
                                int iE2 = this.f620r.e() - this.f620r.b(viewQ);
                                if (iE2 < 0) {
                                    p1Var.f1773b = iE2;
                                } else {
                                    p1Var.f1773b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i13 = this.f628z;
                        p1Var.f1772a = i13;
                        int i14 = this.A;
                        if (i14 == Integer.MIN_VALUE) {
                            boolean z7 = E0(i13) == 1;
                            p1Var.f1774c = z7;
                            p1Var.f1773b = z7 ? staggeredGridLayoutManager.f620r.e() : staggeredGridLayoutManager.f620r.f();
                        } else if (p1Var.f1774c) {
                            p1Var.f1773b = staggeredGridLayoutManager.f620r.e() - i14;
                        } else {
                            p1Var.f1773b = staggeredGridLayoutManager.f620r.f() + i14;
                        }
                        p1Var.f1775d = true;
                    }
                } else {
                    p1Var.f1773b = Integer.MIN_VALUE;
                    p1Var.f1772a = this.f628z;
                }
            }
            p1Var.f1776e = true;
        }
        if (this.F == null && this.f628z == -1 && (p1Var.f1774c != this.D || U0() != this.E)) {
            x1Var.d();
            p1Var.f1775d = true;
        }
        if (v() > 0 && ((s1Var = this.F) == null || s1Var.f1809e < 1)) {
            if (p1Var.f1775d) {
                for (int i15 = 0; i15 < this.f618p; i15++) {
                    this.f619q[i15].b();
                    int i16 = p1Var.f1773b;
                    if (i16 != Integer.MIN_VALUE) {
                        t1 t1Var2 = this.f619q[i15];
                        t1Var2.f1824b = i16;
                        t1Var2.f1825c = i16;
                    }
                }
            } else if (z5 || p1Var.f1777f == null) {
                for (int i17 = 0; i17 < this.f618p; i17++) {
                    t1 t1Var3 = this.f619q[i17];
                    boolean z8 = this.f626x;
                    int i18 = p1Var.f1773b;
                    int iF = z8 ? t1Var3.f(Integer.MIN_VALUE) : t1Var3.h(Integer.MIN_VALUE);
                    t1Var3.b();
                    if (iF != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = t1Var3.f1828f;
                        if ((!z8 || iF >= staggeredGridLayoutManager2.f620r.e()) && (z8 || iF <= staggeredGridLayoutManager2.f620r.f())) {
                            if (i18 != Integer.MIN_VALUE) {
                                iF += i18;
                            }
                            t1Var3.f1825c = iF;
                            t1Var3.f1824b = iF;
                        }
                    }
                }
                t1[] t1VarArr = this.f619q;
                int length = t1VarArr.length;
                int[] iArr = p1Var.f1777f;
                if (iArr == null || iArr.length < length) {
                    p1Var.f1777f = new int[staggeredGridLayoutManager.f619q.length];
                }
                for (int i19 = 0; i19 < length; i19++) {
                    p1Var.f1777f[i19] = t1VarArr[i19].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i20 = 0; i20 < this.f618p; i20++) {
                    t1 t1Var4 = this.f619q[i20];
                    t1Var4.b();
                    int i21 = p1Var.f1777f[i20];
                    t1Var4.f1824b = i21;
                    t1Var4.f1825c = i21;
                }
            }
        }
        p(b1Var);
        z zVar = this.f624v;
        zVar.f1910a = false;
        int iG = this.f621s.g();
        this.f623u = iG / this.f618p;
        f0 f0Var = (f0) this.f621s;
        int i22 = f0Var.f1629d;
        u0 u0Var = f0Var.f1643a;
        switch (i22) {
            case 0:
                i4 = u0Var.f1841l;
                break;
            default:
                i4 = u0Var.f1842m;
                break;
        }
        View.MeasureSpec.makeMeasureSpec(iG, i4);
        f1(p1Var.f1772a, h1Var);
        if (p1Var.f1774c) {
            e1(-1);
            J0(b1Var, zVar, h1Var);
            e1(1);
            zVar.f1912c = p1Var.f1772a + zVar.f1913d;
            J0(b1Var, zVar, h1Var);
        } else {
            e1(1);
            J0(b1Var, zVar, h1Var);
            e1(-1);
            zVar.f1912c = p1Var.f1772a + zVar.f1913d;
            J0(b1Var, zVar, h1Var);
        }
        f0 f0Var2 = (f0) this.f621s;
        int i23 = f0Var2.f1629d;
        u0 u0Var2 = f0Var2.f1643a;
        switch (i23) {
            case 0:
                i5 = u0Var2.f1841l;
                break;
            default:
                i5 = u0Var2.f1842m;
                break;
        }
        if (i5 != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i24 = 0; i24 < iV3; i24++) {
                View viewU = u(i24);
                float fC = this.f621s.c(viewU);
                if (fC >= fMax) {
                    ((q1) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i25 = this.f623u;
            int iRound = Math.round(fMax * this.f618p);
            g0 g0Var = this.f621s;
            f0 f0Var3 = (f0) g0Var;
            int i26 = f0Var3.f1629d;
            u0 u0Var3 = f0Var3.f1643a;
            switch (i26) {
                case 0:
                    i6 = u0Var3.f1841l;
                    break;
                default:
                    i6 = u0Var3.f1842m;
                    break;
            }
            if (i6 == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, g0Var.g());
            }
            this.f623u = iRound / this.f618p;
            f0 f0Var4 = (f0) this.f621s;
            int i27 = f0Var4.f1629d;
            u0 u0Var4 = f0Var4.f1643a;
            switch (i27) {
                case 0:
                    i7 = u0Var4.f1841l;
                    break;
                default:
                    i7 = u0Var4.f1842m;
                    break;
            }
            View.MeasureSpec.makeMeasureSpec(iRound, i7);
            if (this.f623u != i25) {
                for (int i28 = 0; i28 < iV3; i28++) {
                    View viewU2 = u(i28);
                    q1 q1Var = (q1) viewU2.getLayoutParams();
                    q1Var.getClass();
                    if (U0() && this.f622t == 1) {
                        int i29 = -((this.f618p - 1) - q1Var.f1789e.f1827e);
                        viewU2.offsetLeftAndRight((this.f623u * i29) - (i29 * i25));
                    } else {
                        int i30 = q1Var.f1789e.f1827e;
                        int i31 = this.f623u * i30;
                        int i32 = i30 * i25;
                        if (this.f622t == 1) {
                            viewU2.offsetLeftAndRight(i31 - i32);
                        } else {
                            viewU2.offsetTopAndBottom(i31 - i32);
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.f626x) {
                M0(b1Var, h1Var, true);
                N0(b1Var, h1Var, false);
            } else {
                N0(b1Var, h1Var, true);
                M0(b1Var, h1Var, false);
            }
        }
        if (z3 && !h1Var.f1659g && this.C != 0 && v() > 0 && T0() != null) {
            RecyclerView recyclerView = this.f1831b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z4 = F0();
        }
        if (h1Var.f1659g) {
            p1Var.a();
        }
        this.D = p1Var.f1774c;
        this.E = U0();
        if (z4) {
            p1Var.a();
            W0(b1Var, h1Var, false);
        }
    }

    public final boolean X0(int i4) {
        if (this.f622t == 0) {
            return (i4 == -1) != this.f626x;
        }
        return ((i4 == -1) == this.f626x) == U0();
    }

    public final void Y0(int i4, h1 h1Var) {
        int iO0;
        int i5;
        if (i4 > 0) {
            iO0 = P0();
            i5 = 1;
        } else {
            iO0 = O0();
            i5 = -1;
        }
        z zVar = this.f624v;
        zVar.f1910a = true;
        f1(iO0, h1Var);
        e1(i5);
        zVar.f1912c = iO0 + zVar.f1913d;
        zVar.f1911b = Math.abs(i4);
    }

    public final void Z0(b1 b1Var, z zVar) {
        int iMin;
        if (!zVar.f1910a || zVar.f1918i) {
            return;
        }
        if (zVar.f1911b == 0) {
            if (zVar.f1914e == -1) {
                a1(zVar.f1916g, b1Var);
                return;
            } else {
                b1(zVar.f1915f, b1Var);
                return;
            }
        }
        int i4 = 1;
        if (zVar.f1914e == -1) {
            int i5 = zVar.f1915f;
            int iH = this.f619q[0].h(i5);
            while (i4 < this.f618p) {
                int iH2 = this.f619q[i4].h(i5);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i4++;
            }
            int i6 = i5 - iH;
            a1(i6 < 0 ? zVar.f1916g : zVar.f1916g - Math.min(i6, zVar.f1911b), b1Var);
            return;
        }
        int i7 = zVar.f1916g;
        int iF = this.f619q[0].f(i7);
        while (i4 < this.f618p) {
            int iF2 = this.f619q[i4].f(i7);
            if (iF2 < iF) {
                iF = iF2;
            }
            i4++;
        }
        int i8 = iF - zVar.f1916g;
        if (i8 < 0) {
            iMin = zVar.f1915f;
        } else {
            iMin = Math.min(i8, zVar.f1911b) + zVar.f1915f;
        }
        b1(iMin, b1Var);
    }

    @Override // f1.g1
    public final PointF a(int i4) {
        int iE0 = E0(i4);
        PointF pointF = new PointF();
        if (iE0 == 0) {
            return null;
        }
        if (this.f622t == 0) {
            pointF.x = iE0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iE0;
        }
        return pointF;
    }

    @Override // f1.u0
    public final void a0(int i4, int i5) {
        S0(i4, i5, 1);
    }

    public final void a1(int i4, b1 b1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.f620r.d(viewU) < i4 || this.f620r.j(viewU) < i4) {
                return;
            }
            q1 q1Var = (q1) viewU.getLayoutParams();
            q1Var.getClass();
            if (q1Var.f1789e.f1823a.size() == 1) {
                return;
            }
            t1 t1Var = q1Var.f1789e;
            ArrayList arrayList = t1Var.f1823a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            q1 q1Var2 = (q1) view.getLayoutParams();
            q1Var2.f1789e = null;
            if (q1Var2.f1866a.k() || q1Var2.f1866a.n()) {
                t1Var.f1826d -= t1Var.f1828f.f620r.c(view);
            }
            if (size == 1) {
                t1Var.f1824b = Integer.MIN_VALUE;
            }
            t1Var.f1825c = Integer.MIN_VALUE;
            m0(viewU, b1Var);
        }
    }

    @Override // f1.u0
    public final void b0() {
        this.B.d();
        p0();
    }

    public final void b1(int i4, b1 b1Var) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.f620r.b(viewU) > i4 || this.f620r.i(viewU) > i4) {
                return;
            }
            q1 q1Var = (q1) viewU.getLayoutParams();
            q1Var.getClass();
            if (q1Var.f1789e.f1823a.size() == 1) {
                return;
            }
            t1 t1Var = q1Var.f1789e;
            ArrayList arrayList = t1Var.f1823a;
            View view = (View) arrayList.remove(0);
            q1 q1Var2 = (q1) view.getLayoutParams();
            q1Var2.f1789e = null;
            if (arrayList.size() == 0) {
                t1Var.f1825c = Integer.MIN_VALUE;
            }
            if (q1Var2.f1866a.k() || q1Var2.f1866a.n()) {
                t1Var.f1826d -= t1Var.f1828f.f620r.c(view);
            }
            t1Var.f1824b = Integer.MIN_VALUE;
            m0(viewU, b1Var);
        }
    }

    @Override // f1.u0
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // f1.u0
    public final void c0(int i4, int i5) {
        S0(i4, i5, 8);
    }

    public final void c1() {
        if (this.f622t == 1 || !U0()) {
            this.f626x = this.f625w;
        } else {
            this.f626x = !this.f625w;
        }
    }

    @Override // f1.u0
    public final boolean d() {
        return this.f622t == 0;
    }

    @Override // f1.u0
    public final void d0(int i4, int i5) {
        S0(i4, i5, 2);
    }

    public final int d1(int i4, b1 b1Var, h1 h1Var) {
        if (v() == 0 || i4 == 0) {
            return 0;
        }
        Y0(i4, h1Var);
        z zVar = this.f624v;
        int iJ0 = J0(b1Var, zVar, h1Var);
        if (zVar.f1911b >= iJ0) {
            i4 = i4 < 0 ? -iJ0 : iJ0;
        }
        this.f620r.k(-i4);
        this.D = this.f626x;
        zVar.f1911b = 0;
        Z0(b1Var, zVar);
        return i4;
    }

    @Override // f1.u0
    public final boolean e() {
        return this.f622t == 1;
    }

    @Override // f1.u0
    public final void e0(int i4, int i5) {
        S0(i4, i5, 4);
    }

    public final void e1(int i4) {
        z zVar = this.f624v;
        zVar.f1914e = i4;
        zVar.f1913d = this.f626x != (i4 == -1) ? -1 : 1;
    }

    @Override // f1.u0
    public final boolean f(v0 v0Var) {
        return v0Var instanceof q1;
    }

    @Override // f1.u0
    public final void f0(b1 b1Var, h1 h1Var) {
        W0(b1Var, h1Var, true);
    }

    public final void f1(int i4, h1 h1Var) {
        int iG;
        int iG2;
        int i5;
        int i6;
        int i7;
        int i8;
        z zVar = this.f624v;
        boolean z3 = false;
        zVar.f1911b = 0;
        zVar.f1912c = i4;
        e0 e0Var = this.f1834e;
        if (!(e0Var != null && e0Var.f1611e) || (i8 = h1Var.f1653a) == -1) {
            iG = 0;
            iG2 = 0;
        } else {
            if (this.f626x == (i8 < i4)) {
                iG = this.f620r.g();
                iG2 = 0;
            } else {
                iG2 = this.f620r.g();
                iG = 0;
            }
        }
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView == null || !recyclerView.f580h) {
            f0 f0Var = (f0) this.f620r;
            int i9 = f0Var.f1629d;
            u0 u0Var = f0Var.f1643a;
            switch (i9) {
                case 0:
                    i5 = u0Var.f1843n;
                    break;
                default:
                    i5 = u0Var.f1844o;
                    break;
            }
            zVar.f1916g = i5 + iG;
            zVar.f1915f = -iG2;
        } else {
            zVar.f1915f = this.f620r.f() - iG2;
            zVar.f1916g = this.f620r.e() + iG;
        }
        zVar.f1917h = false;
        zVar.f1910a = true;
        g0 g0Var = this.f620r;
        f0 f0Var2 = (f0) g0Var;
        int i10 = f0Var2.f1629d;
        u0 u0Var2 = f0Var2.f1643a;
        switch (i10) {
            case 0:
                i6 = u0Var2.f1841l;
                break;
            default:
                i6 = u0Var2.f1842m;
                break;
        }
        if (i6 == 0) {
            f0 f0Var3 = (f0) g0Var;
            int i11 = f0Var3.f1629d;
            u0 u0Var3 = f0Var3.f1643a;
            switch (i11) {
                case 0:
                    i7 = u0Var3.f1843n;
                    break;
                default:
                    i7 = u0Var3.f1844o;
                    break;
            }
            if (i7 == 0) {
                z3 = true;
            }
        }
        zVar.f1918i = z3;
    }

    @Override // f1.u0
    public final void g0(h1 h1Var) {
        this.f628z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    public final void g1(t1 t1Var, int i4, int i5) {
        int i6 = t1Var.f1826d;
        int i7 = t1Var.f1827e;
        if (i4 != -1) {
            int i8 = t1Var.f1825c;
            if (i8 == Integer.MIN_VALUE) {
                t1Var.a();
                i8 = t1Var.f1825c;
            }
            if (i8 - i6 >= i5) {
                this.f627y.set(i7, false);
                return;
            }
            return;
        }
        int i9 = t1Var.f1824b;
        if (i9 == Integer.MIN_VALUE) {
            View view = (View) t1Var.f1823a.get(0);
            q1 q1Var = (q1) view.getLayoutParams();
            t1Var.f1824b = t1Var.f1828f.f620r.d(view);
            q1Var.getClass();
            i9 = t1Var.f1824b;
        }
        if (i9 + i6 <= i5) {
            this.f627y.set(i7, false);
        }
    }

    @Override // f1.u0
    public final void h(int i4, int i5, h1 h1Var, q qVar) {
        z zVar;
        int iF;
        int iH;
        if (this.f622t != 0) {
            i4 = i5;
        }
        if (v() == 0 || i4 == 0) {
            return;
        }
        Y0(i4, h1Var);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f618p) {
            this.J = new int[this.f618p];
        }
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = this.f618p;
            zVar = this.f624v;
            if (i6 >= i8) {
                break;
            }
            if (zVar.f1913d == -1) {
                iF = zVar.f1915f;
                iH = this.f619q[i6].h(iF);
            } else {
                iF = this.f619q[i6].f(zVar.f1916g);
                iH = zVar.f1916g;
            }
            int i9 = iF - iH;
            if (i9 >= 0) {
                this.J[i7] = i9;
                i7++;
            }
            i6++;
        }
        Arrays.sort(this.J, 0, i7);
        for (int i10 = 0; i10 < i7; i10++) {
            int i11 = zVar.f1912c;
            if (i11 < 0 || i11 >= h1Var.b()) {
                return;
            }
            qVar.a(zVar.f1912c, this.J[i10]);
            zVar.f1912c += zVar.f1913d;
        }
    }

    @Override // f1.u0
    public final void h0(Parcelable parcelable) {
        if (parcelable instanceof s1) {
            s1 s1Var = (s1) parcelable;
            this.F = s1Var;
            if (this.f628z != -1) {
                s1Var.f1810f = null;
                s1Var.f1809e = 0;
                s1Var.f1807c = -1;
                s1Var.f1808d = -1;
                s1Var.f1810f = null;
                s1Var.f1809e = 0;
                s1Var.f1811g = 0;
                s1Var.f1812h = null;
                s1Var.f1813i = null;
            }
            p0();
        }
    }

    @Override // f1.u0
    public final Parcelable i0() {
        int iH;
        int iF;
        int[] iArr;
        s1 s1Var = this.F;
        if (s1Var != null) {
            s1 s1Var2 = new s1();
            s1Var2.f1809e = s1Var.f1809e;
            s1Var2.f1807c = s1Var.f1807c;
            s1Var2.f1808d = s1Var.f1808d;
            s1Var2.f1810f = s1Var.f1810f;
            s1Var2.f1811g = s1Var.f1811g;
            s1Var2.f1812h = s1Var.f1812h;
            s1Var2.f1814j = s1Var.f1814j;
            s1Var2.f1815k = s1Var.f1815k;
            s1Var2.f1816l = s1Var.f1816l;
            s1Var2.f1813i = s1Var.f1813i;
            return s1Var2;
        }
        s1 s1Var3 = new s1();
        s1Var3.f1814j = this.f625w;
        s1Var3.f1815k = this.D;
        s1Var3.f1816l = this.E;
        x1 x1Var = this.B;
        if (x1Var == null || (iArr = (int[]) x1Var.f1882b) == null) {
            s1Var3.f1811g = 0;
        } else {
            s1Var3.f1812h = iArr;
            s1Var3.f1811g = iArr.length;
            s1Var3.f1813i = (List) x1Var.f1883c;
        }
        if (v() > 0) {
            s1Var3.f1807c = this.D ? P0() : O0();
            View viewK0 = this.f626x ? K0(true) : L0(true);
            s1Var3.f1808d = viewK0 != null ? u0.J(viewK0) : -1;
            int i4 = this.f618p;
            s1Var3.f1809e = i4;
            s1Var3.f1810f = new int[i4];
            for (int i5 = 0; i5 < this.f618p; i5++) {
                if (this.D) {
                    iH = this.f619q[i5].f(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iF = this.f620r.e();
                        iH -= iF;
                    }
                } else {
                    iH = this.f619q[i5].h(Integer.MIN_VALUE);
                    if (iH != Integer.MIN_VALUE) {
                        iF = this.f620r.f();
                        iH -= iF;
                    }
                }
                s1Var3.f1810f[i5] = iH;
            }
        } else {
            s1Var3.f1807c = -1;
            s1Var3.f1808d = -1;
            s1Var3.f1809e = 0;
        }
        return s1Var3;
    }

    @Override // f1.u0
    public final int j(h1 h1Var) {
        return G0(h1Var);
    }

    @Override // f1.u0
    public final void j0(int i4) {
        if (i4 == 0) {
            F0();
        }
    }

    @Override // f1.u0
    public final int k(h1 h1Var) {
        return H0(h1Var);
    }

    @Override // f1.u0
    public final int l(h1 h1Var) {
        return I0(h1Var);
    }

    @Override // f1.u0
    public final int m(h1 h1Var) {
        return G0(h1Var);
    }

    @Override // f1.u0
    public final int n(h1 h1Var) {
        return H0(h1Var);
    }

    @Override // f1.u0
    public final int o(h1 h1Var) {
        return I0(h1Var);
    }

    @Override // f1.u0
    public final int q0(int i4, b1 b1Var, h1 h1Var) {
        return d1(i4, b1Var, h1Var);
    }

    @Override // f1.u0
    public final v0 r() {
        return this.f622t == 0 ? new q1(-2, -1) : new q1(-1, -2);
    }

    @Override // f1.u0
    public final void r0(int i4) {
        s1 s1Var = this.F;
        if (s1Var != null && s1Var.f1807c != i4) {
            s1Var.f1810f = null;
            s1Var.f1809e = 0;
            s1Var.f1807c = -1;
            s1Var.f1808d = -1;
        }
        this.f628z = i4;
        this.A = Integer.MIN_VALUE;
        p0();
    }

    @Override // f1.u0
    public final v0 s(Context context, AttributeSet attributeSet) {
        return new q1(context, attributeSet);
    }

    @Override // f1.u0
    public final int s0(int i4, b1 b1Var, h1 h1Var) {
        return d1(i4, b1Var, h1Var);
    }

    @Override // f1.u0
    public final v0 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new q1((ViewGroup.MarginLayoutParams) layoutParams) : new q1(layoutParams);
    }

    @Override // f1.u0
    public final void v0(Rect rect, int i4, int i5) {
        int iG;
        int iG2;
        int iH = H() + G();
        int iF = F() + I();
        if (this.f622t == 1) {
            int iHeight = rect.height() + iF;
            RecyclerView recyclerView = this.f1831b;
            WeakHashMap weakHashMap = w0.f3122a;
            iG2 = u0.g(i5, iHeight, k0.f0.d(recyclerView));
            iG = u0.g(i4, (this.f623u * this.f618p) + iH, k0.f0.e(this.f1831b));
        } else {
            int iWidth = rect.width() + iH;
            RecyclerView recyclerView2 = this.f1831b;
            WeakHashMap weakHashMap2 = w0.f3122a;
            iG = u0.g(i4, iWidth, k0.f0.e(recyclerView2));
            iG2 = u0.g(i5, (this.f623u * this.f618p) + iF, k0.f0.d(this.f1831b));
        }
        this.f1831b.setMeasuredDimension(iG, iG2);
    }
}
