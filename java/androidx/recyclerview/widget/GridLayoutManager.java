package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.GridView;
import androidx.lifecycle.x;
import f1.a0;
import f1.b0;
import f1.b1;
import f1.c0;
import f1.f0;
import f1.h1;
import f1.q;
import f1.t;
import f1.u0;
import f1.v0;
import java.util.Arrays;
import java.util.WeakHashMap;
import k.s3;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final s3 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i4, int i5) {
        super(context, attributeSet, i4, i5);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new s3(1);
        this.L = new Rect();
        q1(u0.K(context, attributeSet, i4, i5).f1820b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final boolean D0() {
        return this.f565z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void F0(h1 h1Var, c0 c0Var, q qVar) {
        int i4;
        int i5 = this.F;
        for (int i6 = 0; i6 < this.F && (i4 = c0Var.f1586d) >= 0 && i4 < h1Var.b() && i5 > 0; i6++) {
            qVar.a(c0Var.f1586d, Math.max(0, c0Var.f1589g));
            this.K.getClass();
            i5--;
            c0Var.f1586d += c0Var.f1587e;
        }
    }

    @Override // f1.u0
    public final int L(b1 b1Var, h1 h1Var) {
        if (this.f555p == 0) {
            return this.F;
        }
        if (h1Var.b() < 1) {
            return 0;
        }
        return m1(h1Var.b() - 1, b1Var, h1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View R0(b1 b1Var, h1 h1Var, boolean z3, boolean z4) {
        int i4;
        int iV;
        int iV2 = v();
        int i5 = 1;
        if (z4) {
            iV = v() - 1;
            i4 = -1;
            i5 = -1;
        } else {
            i4 = iV2;
            iV = 0;
        }
        int iB = h1Var.b();
        K0();
        int iF = this.f557r.f();
        int iE = this.f557r.e();
        View view = null;
        View view2 = null;
        while (iV != i4) {
            View viewU = u(iV);
            int iJ = u0.J(viewU);
            if (iJ >= 0 && iJ < iB && n1(iJ, b1Var, h1Var) == 0) {
                if (((v0) viewU.getLayoutParams()).f1866a.k()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f557r.d(viewU) < iE && this.f557r.b(viewU) >= iF) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            iV += i5;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:85:0x0126  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00df, code lost:
    
        if (r13 == (r2 > r15)) goto L55;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View V(android.view.View r23, int r24, f1.b1 r25, f1.h1 r26) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.V(android.view.View, int, f1.b1, f1.h1):android.view.View");
    }

    @Override // f1.u0
    public final void X(b1 b1Var, h1 h1Var, l0.q qVar) {
        super.X(b1Var, h1Var, qVar);
        qVar.i(GridView.class.getName());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:106:0x0203  */
    /* JADX WARN: Code duplicated, block: B:108:0x0212  */
    /* JADX WARN: Code duplicated, block: B:110:0x0218  */
    /* JADX WARN: Code duplicated, block: B:111:0x0234  */
    /* JADX WARN: Code duplicated, block: B:112:0x0247  */
    /* JADX WARN: Code duplicated, block: B:117:0x026c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7 A[LOOP:1: B:49:0x00b5->B:50:0x00b7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x0100  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x012f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:76:0x0148  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0161  */
    /* JADX WARN: Code duplicated, block: B:84:0x016d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0198  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01db  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v37 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void X0(b1 b1Var, h1 h1Var, c0 c0Var, b0 b0Var) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f4;
        int i9;
        int i10;
        int i11;
        int iL;
        int iG;
        int I;
        int iL2;
        int i12;
        View view;
        t tVar;
        View view2;
        t tVar2;
        int i13;
        int i14;
        int iL1;
        int iW;
        int iW2;
        int i15;
        int iC;
        View view3;
        ?? r8;
        RecyclerView recyclerView;
        Rect rect;
        int iC2;
        float fL;
        int i16;
        View viewB;
        f0 f0Var = this.f557r;
        int i17 = f0Var.f1629d;
        u0 u0Var = f0Var.f1643a;
        switch (i17) {
            case 0:
                i4 = u0Var.f1842m;
                break;
            default:
                i4 = u0Var.f1841l;
                break;
        }
        boolean z3 = i4 != 1073741824;
        int i18 = v() > 0 ? this.G[this.F] : 0;
        if (z3) {
            r1();
        }
        boolean z4 = c0Var.f1587e == 1;
        int iN1 = this.F;
        if (!z4) {
            iN1 = n1(c0Var.f1586d, b1Var, h1Var) + o1(c0Var.f1586d, b1Var, h1Var);
        }
        for (int i19 = 0; i19 < this.F && (i16 = c0Var.f1586d) >= 0 && i16 < h1Var.b() && iN1 > 0; i19++) {
            int i20 = c0Var.f1586d;
            int iO1 = o1(i20, b1Var, h1Var);
            if (iO1 > this.F) {
                throw new IllegalArgumentException("Item at position " + i20 + " requires " + iO1 + " spans but GridLayoutManager has only " + this.F + " spans.");
            }
            iN1 -= iO1;
            if (iN1 < 0 || (viewB = c0Var.b(b1Var)) == null) {
                if (i19 == 0) {
                    b0Var.f1570b = true;
                    return;
                }
                if (z4) {
                    i7 = 1;
                    i6 = i19;
                    i5 = 0;
                } else {
                    i5 = i19 - 1;
                    i6 = -1;
                    i7 = -1;
                }
                i8 = 0;
                while (i5 != i6) {
                    View view4 = this.H[i5];
                    t tVar3 = (t) view4.getLayoutParams();
                    int iO2 = o1(u0.J(view4), b1Var, h1Var);
                    tVar3.f1818f = iO2;
                    tVar3.f1817e = i8;
                    i8 += iO2;
                    i5 += i7;
                }
                f4 = 0.0f;
                i10 = 0;
                for (i9 = 0; i9 < i19; i9++) {
                    view3 = this.H[i9];
                    if (c0Var.f1593k == null) {
                        r8 = 0;
                        r8 = 0;
                        if (z4) {
                            b(view3, -1, true);
                        } else {
                            b(view3, 0, true);
                        }
                    } else if (z4) {
                        r8 = 0;
                        b(view3, -1, false);
                    } else {
                        r8 = 0;
                        b(view3, 0, false);
                    }
                    recyclerView = this.f1831b;
                    rect = this.L;
                    if (recyclerView == null) {
                        rect.set(r8, r8, r8, r8);
                    } else {
                        rect.set(recyclerView.N(view3));
                    }
                    p1(view3, i4, r8);
                    iC2 = this.f557r.c(view3);
                    if (iC2 > i10) {
                        i10 = iC2;
                    }
                    fL = (this.f557r.l(view3) * 1.0f) / ((t) view3.getLayoutParams()).f1818f;
                    if (fL > f4) {
                        f4 = fL;
                    }
                }
                if (z3) {
                    j1(Math.max(Math.round(f4 * this.F), i18));
                    i10 = 0;
                    for (i15 = 0; i15 < i19; i15++) {
                        View view5 = this.H[i15];
                        p1(view5, 1073741824, true);
                        iC = this.f557r.c(view5);
                        if (iC > i10) {
                            i10 = iC;
                        }
                    }
                }
                for (i11 = 0; i11 < i19; i11++) {
                    view2 = this.H[i11];
                    if (this.f557r.c(view2) != i10) {
                        tVar2 = (t) view2.getLayoutParams();
                        Rect rect2 = tVar2.f1867b;
                        i13 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) tVar2).topMargin + ((ViewGroup.MarginLayoutParams) tVar2).bottomMargin;
                        i14 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) tVar2).leftMargin + ((ViewGroup.MarginLayoutParams) tVar2).rightMargin;
                        iL1 = l1(tVar2.f1817e, tVar2.f1818f);
                        if (this.f555p == 1) {
                            iW2 = u0.w(iL1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) tVar2).width, false);
                            iW = View.MeasureSpec.makeMeasureSpec(i10 - i13, 1073741824);
                        } else {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10 - i14, 1073741824);
                            iW = u0.w(iL1, 1073741824, i13, ((ViewGroup.MarginLayoutParams) tVar2).height, false);
                            iW2 = iMakeMeasureSpec;
                        }
                        if (A0(view2, iW2, iW, (v0) view2.getLayoutParams())) {
                            view2.measure(iW2, iW);
                        }
                    }
                }
                b0Var.f1569a = i10;
                if (this.f555p == 1) {
                    if (c0Var.f1588f == -1) {
                        int i21 = c0Var.f1584b;
                        iG = i21 - i10;
                        iL = i21;
                    } else {
                        int i22 = c0Var.f1584b;
                        iL = i22 + i10;
                        iG = i22;
                    }
                    I = 0;
                    iL2 = 0;
                } else if (c0Var.f1588f == -1) {
                    iL2 = c0Var.f1584b;
                    I = iL2 - i10;
                    iG = 0;
                    iL = 0;
                } else {
                    int i23 = c0Var.f1584b;
                    I = i23;
                    iL = 0;
                    iL2 = i23 + i10;
                    iG = 0;
                }
                for (i12 = 0; i12 < i19; i12++) {
                    view = this.H[i12];
                    tVar = (t) view.getLayoutParams();
                    if (this.f555p == 1) {
                        I = I() + this.G[tVar.f1817e];
                        iL2 = this.f557r.l(view) + I;
                    } else if (W0()) {
                        int iG2 = G() + this.G[this.F - tVar.f1817e];
                        iL = iG2;
                        iG = iG2 - this.f557r.l(view);
                    } else {
                        iG = G() + this.G[tVar.f1817e];
                        iL = this.f557r.l(view) + iG;
                    }
                    u0.P(view, iG, I, iL, iL2);
                    if (tVar.f1866a.k() || tVar.f1866a.n()) {
                        b0Var.f1571c = true;
                    }
                    b0Var.f1572d = view.hasFocusable() | b0Var.f1572d;
                }
                Arrays.fill(this.H, (Object) null);
            }
            this.H[i19] = viewB;
        }
        if (i19 == 0) {
            b0Var.f1570b = true;
            return;
        }
        if (z4) {
            i7 = 1;
            i6 = i19;
            i5 = 0;
        } else {
            i5 = i19 - 1;
            i6 = -1;
            i7 = -1;
        }
        i8 = 0;
        while (i5 != i6) {
            View view6 = this.H[i5];
            t tVar4 = (t) view6.getLayoutParams();
            int iO3 = o1(u0.J(view6), b1Var, h1Var);
            tVar4.f1818f = iO3;
            tVar4.f1817e = i8;
            i8 += iO3;
            i5 += i7;
        }
        f4 = 0.0f;
        i10 = 0;
        while (i9 < i19) {
            view3 = this.H[i9];
            if (c0Var.f1593k == null) {
                r8 = 0;
                r8 = 0;
                if (z4) {
                    b(view3, -1, true);
                } else {
                    b(view3, 0, true);
                }
            } else if (z4) {
                r8 = 0;
                b(view3, -1, false);
            } else {
                r8 = 0;
                b(view3, 0, false);
            }
            recyclerView = this.f1831b;
            rect = this.L;
            if (recyclerView == null) {
                rect.set(r8, r8, r8, r8);
            } else {
                rect.set(recyclerView.N(view3));
            }
            p1(view3, i4, r8);
            iC2 = this.f557r.c(view3);
            if (iC2 > i10) {
                i10 = iC2;
            }
            fL = (this.f557r.l(view3) * 1.0f) / ((t) view3.getLayoutParams()).f1818f;
            if (fL > f4) {
                f4 = fL;
            }
        }
        if (z3) {
            j1(Math.max(Math.round(f4 * this.F), i18));
            i10 = 0;
            while (i15 < i19) {
                View view7 = this.H[i15];
                p1(view7, 1073741824, true);
                iC = this.f557r.c(view7);
                if (iC > i10) {
                    i10 = iC;
                }
            }
        }
        while (i11 < i19) {
            view2 = this.H[i11];
            if (this.f557r.c(view2) != i10) {
                tVar2 = (t) view2.getLayoutParams();
                Rect rect3 = tVar2.f1867b;
                i13 = rect3.top + rect3.bottom + ((ViewGroup.MarginLayoutParams) tVar2).topMargin + ((ViewGroup.MarginLayoutParams) tVar2).bottomMargin;
                i14 = rect3.left + rect3.right + ((ViewGroup.MarginLayoutParams) tVar2).leftMargin + ((ViewGroup.MarginLayoutParams) tVar2).rightMargin;
                iL1 = l1(tVar2.f1817e, tVar2.f1818f);
                if (this.f555p == 1) {
                    iW2 = u0.w(iL1, 1073741824, i14, ((ViewGroup.MarginLayoutParams) tVar2).width, false);
                    iW = View.MeasureSpec.makeMeasureSpec(i10 - i13, 1073741824);
                } else {
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10 - i14, 1073741824);
                    iW = u0.w(iL1, 1073741824, i13, ((ViewGroup.MarginLayoutParams) tVar2).height, false);
                    iW2 = iMakeMeasureSpec2;
                }
                if (A0(view2, iW2, iW, (v0) view2.getLayoutParams())) {
                    view2.measure(iW2, iW);
                }
            }
        }
        b0Var.f1569a = i10;
        if (this.f555p == 1) {
            if (c0Var.f1588f == -1) {
                int i24 = c0Var.f1584b;
                iG = i24 - i10;
                iL = i24;
            } else {
                int i25 = c0Var.f1584b;
                iL = i25 + i10;
                iG = i25;
            }
            I = 0;
            iL2 = 0;
        } else if (c0Var.f1588f == -1) {
            iL2 = c0Var.f1584b;
            I = iL2 - i10;
            iG = 0;
            iL = 0;
        } else {
            int i26 = c0Var.f1584b;
            I = i26;
            iL = 0;
            iL2 = i26 + i10;
            iG = 0;
        }
        while (i12 < i19) {
            view = this.H[i12];
            tVar = (t) view.getLayoutParams();
            if (this.f555p == 1) {
                I = I() + this.G[tVar.f1817e];
                iL2 = this.f557r.l(view) + I;
            } else if (W0()) {
                int iG3 = G() + this.G[this.F - tVar.f1817e];
                iL = iG3;
                iG = iG3 - this.f557r.l(view);
            } else {
                iG = G() + this.G[tVar.f1817e];
                iL = this.f557r.l(view) + iG;
            }
            u0.P(view, iG, I, iL, iL2);
            if (tVar.f1866a.k()) {
                b0Var.f1571c = true;
            } else {
                b0Var.f1571c = true;
            }
            b0Var.f1572d = view.hasFocusable() | b0Var.f1572d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Y0(b1 b1Var, h1 h1Var, a0 a0Var, int i4) {
        r1();
        if (h1Var.b() > 0 && !h1Var.f1659g) {
            boolean z3 = i4 == 1;
            int iN1 = n1(a0Var.f1556b, b1Var, h1Var);
            if (z3) {
                while (iN1 > 0) {
                    int i5 = a0Var.f1556b;
                    if (i5 <= 0) {
                        break;
                    }
                    int i6 = i5 - 1;
                    a0Var.f1556b = i6;
                    iN1 = n1(i6, b1Var, h1Var);
                }
            } else {
                int iB = h1Var.b() - 1;
                int i7 = a0Var.f1556b;
                while (i7 < iB) {
                    int i8 = i7 + 1;
                    int iN2 = n1(i8, b1Var, h1Var);
                    if (iN2 <= iN1) {
                        break;
                    }
                    i7 = i8;
                    iN1 = iN2;
                }
                a0Var.f1556b = i7;
            }
        }
        k1();
    }

    @Override // f1.u0
    public final void Z(b1 b1Var, h1 h1Var, View view, l0.q qVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof t)) {
            Y(view, qVar);
            return;
        }
        t tVar = (t) layoutParams;
        int iM1 = m1(tVar.f1866a.d(), b1Var, h1Var);
        int i4 = this.f555p;
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        if (i4 == 0) {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(tVar.f1817e, tVar.f1818f, iM1, 1, false, false));
        } else {
            accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(iM1, 1, tVar.f1817e, tVar.f1818f, false, false));
        }
    }

    @Override // f1.u0
    public final void a0(int i4, int i5) {
        s3 s3Var = this.K;
        s3Var.d();
        ((SparseIntArray) s3Var.f2929d).clear();
    }

    @Override // f1.u0
    public final void b0() {
        s3 s3Var = this.K;
        s3Var.d();
        ((SparseIntArray) s3Var.f2929d).clear();
    }

    @Override // f1.u0
    public final void c0(int i4, int i5) {
        s3 s3Var = this.K;
        s3Var.d();
        ((SparseIntArray) s3Var.f2929d).clear();
    }

    @Override // f1.u0
    public final void d0(int i4, int i5) {
        s3 s3Var = this.K;
        s3Var.d();
        ((SparseIntArray) s3Var.f2929d).clear();
    }

    @Override // f1.u0
    public final void e0(int i4, int i5) {
        s3 s3Var = this.K;
        s3Var.d();
        ((SparseIntArray) s3Var.f2929d).clear();
    }

    @Override // f1.u0
    public final boolean f(v0 v0Var) {
        return v0Var instanceof t;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final void f0(b1 b1Var, h1 h1Var) {
        boolean z3 = h1Var.f1659g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z3) {
            int iV = v();
            for (int i4 = 0; i4 < iV; i4++) {
                t tVar = (t) u(i4).getLayoutParams();
                int iD = tVar.f1866a.d();
                sparseIntArray2.put(iD, tVar.f1818f);
                sparseIntArray.put(iD, tVar.f1817e);
            }
        }
        super.f0(b1Var, h1Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void f1(boolean z3) {
        if (z3) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.f1(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final void g0(h1 h1Var) {
        super.g0(h1Var);
        this.E = false;
    }

    public final void j1(int i4) {
        int i5;
        int[] iArr = this.G;
        int i6 = this.F;
        if (iArr == null || iArr.length != i6 + 1 || iArr[iArr.length - 1] != i4) {
            iArr = new int[i6 + 1];
        }
        int i7 = 0;
        iArr[0] = 0;
        int i8 = i4 / i6;
        int i9 = i4 % i6;
        int i10 = 0;
        for (int i11 = 1; i11 <= i6; i11++) {
            i7 += i9;
            if (i7 <= 0 || i6 - i7 >= i9) {
                i5 = i8;
            } else {
                i5 = i8 + 1;
                i7 -= i6;
            }
            i10 += i5;
            iArr[i11] = i10;
        }
        this.G = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final int k(h1 h1Var) {
        return H0(h1Var);
    }

    public final void k1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final int l(h1 h1Var) {
        return I0(h1Var);
    }

    public final int l1(int i4, int i5) {
        if (this.f555p != 1 || !W0()) {
            int[] iArr = this.G;
            return iArr[i5 + i4] - iArr[i4];
        }
        int[] iArr2 = this.G;
        int i6 = this.F;
        return iArr2[i6 - i4] - iArr2[(i6 - i4) - i5];
    }

    public final int m1(int i4, b1 b1Var, h1 h1Var) {
        boolean z3 = h1Var.f1659g;
        s3 s3Var = this.K;
        if (!z3) {
            return s3Var.a(i4, this.F);
        }
        int iB = b1Var.b(i4);
        if (iB != -1) {
            return s3Var.a(iB, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i4);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final int n(h1 h1Var) {
        return H0(h1Var);
    }

    public final int n1(int i4, b1 b1Var, h1 h1Var) {
        boolean z3 = h1Var.f1659g;
        s3 s3Var = this.K;
        if (!z3) {
            return s3Var.b(i4, this.F);
        }
        int i5 = this.J.get(i4, -1);
        if (i5 != -1) {
            return i5;
        }
        int iB = b1Var.b(i4);
        if (iB != -1) {
            return s3Var.b(iB, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i4);
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final int o(h1 h1Var) {
        return I0(h1Var);
    }

    public final int o1(int i4, b1 b1Var, h1 h1Var) {
        boolean z3 = h1Var.f1659g;
        s3 s3Var = this.K;
        if (!z3) {
            s3Var.getClass();
            return 1;
        }
        int i5 = this.I.get(i4, -1);
        if (i5 != -1) {
            return i5;
        }
        if (b1Var.b(i4) != -1) {
            s3Var.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i4);
        return 1;
    }

    public final void p1(View view, int i4, boolean z3) {
        int iW;
        int iW2;
        t tVar = (t) view.getLayoutParams();
        Rect rect = tVar.f1867b;
        int i5 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) tVar).topMargin + ((ViewGroup.MarginLayoutParams) tVar).bottomMargin;
        int i6 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) tVar).leftMargin + ((ViewGroup.MarginLayoutParams) tVar).rightMargin;
        int iL1 = l1(tVar.f1817e, tVar.f1818f);
        if (this.f555p == 1) {
            iW2 = u0.w(iL1, i4, i6, ((ViewGroup.MarginLayoutParams) tVar).width, false);
            iW = u0.w(this.f557r.g(), this.f1842m, i5, ((ViewGroup.MarginLayoutParams) tVar).height, true);
        } else {
            int iW3 = u0.w(iL1, i4, i5, ((ViewGroup.MarginLayoutParams) tVar).height, false);
            int iW4 = u0.w(this.f557r.g(), this.f1841l, i6, ((ViewGroup.MarginLayoutParams) tVar).width, true);
            iW = iW3;
            iW2 = iW4;
        }
        v0 v0Var = (v0) view.getLayoutParams();
        if (z3 ? A0(view, iW2, iW, v0Var) : y0(view, iW2, iW, v0Var)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final int q0(int i4, b1 b1Var, h1 h1Var) {
        r1();
        k1();
        return super.q0(i4, b1Var, h1Var);
    }

    public final void q1(int i4) {
        if (i4 == this.F) {
            return;
        }
        this.E = true;
        if (i4 < 1) {
            throw new IllegalArgumentException(x.f("Span count should be at least 1. Provided ", i4));
        }
        this.F = i4;
        this.K.d();
        p0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final v0 r() {
        return this.f555p == 0 ? new t(-2, -1) : new t(-1, -2);
    }

    public final void r1() {
        int iF;
        int I;
        if (this.f555p == 1) {
            iF = this.f1843n - H();
            I = G();
        } else {
            iF = this.f1844o - F();
            I = I();
        }
        j1(iF - I);
    }

    @Override // f1.u0
    public final v0 s(Context context, AttributeSet attributeSet) {
        t tVar = new t(context, attributeSet);
        tVar.f1817e = -1;
        tVar.f1818f = 0;
        return tVar;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, f1.u0
    public final int s0(int i4, b1 b1Var, h1 h1Var) {
        r1();
        k1();
        return super.s0(i4, b1Var, h1Var);
    }

    @Override // f1.u0
    public final v0 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            t tVar = new t((ViewGroup.MarginLayoutParams) layoutParams);
            tVar.f1817e = -1;
            tVar.f1818f = 0;
            return tVar;
        }
        t tVar2 = new t(layoutParams);
        tVar2.f1817e = -1;
        tVar2.f1818f = 0;
        return tVar2;
    }

    @Override // f1.u0
    public final void v0(Rect rect, int i4, int i5) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.v0(rect, i4, i5);
        }
        int iH = H() + G();
        int iF = F() + I();
        if (this.f555p == 1) {
            int iHeight = rect.height() + iF;
            RecyclerView recyclerView = this.f1831b;
            WeakHashMap weakHashMap = w0.f3122a;
            iG2 = u0.g(i5, iHeight, k0.f0.d(recyclerView));
            int[] iArr = this.G;
            iG = u0.g(i4, iArr[iArr.length - 1] + iH, k0.f0.e(this.f1831b));
        } else {
            int iWidth = rect.width() + iH;
            RecyclerView recyclerView2 = this.f1831b;
            WeakHashMap weakHashMap2 = w0.f3122a;
            iG = u0.g(i4, iWidth, k0.f0.e(recyclerView2));
            int[] iArr2 = this.G;
            iG2 = u0.g(i5, iArr2[iArr2.length - 1] + iF, k0.f0.d(this.f1831b));
        }
        this.f1831b.setMeasuredDimension(iG, iG2);
    }

    @Override // f1.u0
    public final int x(b1 b1Var, h1 h1Var) {
        if (this.f555p == 1) {
            return this.F;
        }
        if (h1Var.b() < 1) {
            return 0;
        }
        return m1(h1Var.b() - 1, b1Var, h1Var) + 1;
    }

    public GridLayoutManager(int i4) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new s3(1);
        this.L = new Rect();
        q1(i4);
    }

    public GridLayoutManager() {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new s3(1);
        this.L = new Rect();
        q1(4);
    }
}
