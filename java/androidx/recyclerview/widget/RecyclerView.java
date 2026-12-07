package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.lifecycle.x;
import f1.a;
import f1.a1;
import f1.b;
import f1.b1;
import f1.c1;
import f1.d1;
import f1.e0;
import f1.e1;
import f1.g1;
import f1.h0;
import f1.h1;
import f1.i0;
import f1.i1;
import f1.j0;
import f1.j1;
import f1.k0;
import f1.k1;
import f1.l0;
import f1.l1;
import f1.n0;
import f1.n1;
import f1.o0;
import f1.p0;
import f1.q;
import f1.q0;
import f1.r0;
import f1.s;
import f1.u0;
import f1.v0;
import f1.w0;
import f1.w1;
import f1.x0;
import f1.x1;
import f1.y;
import f1.y0;
import f1.z0;
import g0.k;
import g0.l;
import g2.j;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import k0.f0;
import k0.g0;
import k0.p;
import p.e;
import r.h;
import s0.d;
import top.niunaijun.blackbox.core.system.JarConfig;
import top.niunaijun.blackbox.utils.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static boolean B0 = false;
    public static boolean C0 = false;
    public static final int[] D0 = {R.attr.nestedScrollingEnabled};
    public static final float E0 = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final boolean F0 = true;
    public static final boolean G0 = true;
    public static final boolean H0 = true;
    public static final Class[] I0;
    public static final d J0;
    public static final i1 K0;
    public boolean A;
    public final k0 A0;
    public final AccessibilityManager B;
    public ArrayList C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public o0 H;
    public EdgeEffect I;
    public EdgeEffect J;
    public EdgeEffect K;
    public EdgeEffect L;
    public q0 M;
    public int N;
    public int O;
    public VelocityTracker P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public w0 V;
    public final int W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f566a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f567a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d1 f568b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f569b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b1 f570c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final float f571c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e1 f572d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f573d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f574e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final k1 f575e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f1.d f576f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public s f577f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x1 f578g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final q f579g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f580h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final h1 f581h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0 f582i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public y0 f583i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f584j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public ArrayList f585j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f586k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f587k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f588l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f589l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l0 f590m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final k0 f591m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u0 f592n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f593n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f594o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public n1 f595o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f596p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public n0 f597p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f598q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final int[] f599q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public x0 f600r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public p f601r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f602s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int[] f603s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f604t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final int[] f605t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f606u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final int[] f607u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f608v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final ArrayList f609v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f610w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final j0 f611w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f612x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f613x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f614y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f615y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f616z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f617z0;

    static {
        Class cls = Integer.TYPE;
        I0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        J0 = new d(3);
        K0 = new i1();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, top.niunaijun.blackbox.R.attr.recyclerViewStyle);
    }

    public static RecyclerView H(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            RecyclerView recyclerViewH = H(viewGroup.getChildAt(i4));
            if (recyclerViewH != null) {
                return recyclerViewH;
            }
        }
        return null;
    }

    public static l1 M(View view) {
        if (view == null) {
            return null;
        }
        return ((v0) view.getLayoutParams()).f1866a;
    }

    private p getScrollingChildHelper() {
        if (this.f601r0 == null) {
            this.f601r0 = new p(this);
        }
        return this.f601r0;
    }

    public static void l(l1 l1Var) {
        WeakReference weakReference = l1Var.f1712b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == l1Var.f1711a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            l1Var.f1712b = null;
        }
    }

    public static int o(int i4, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i5) {
        if (i4 > 0 && edgeEffect != null && j.M(edgeEffect) != 0.0f) {
            int iRound = Math.round(j.o0(edgeEffect, ((-i4) * 4.0f) / i5, 0.5f) * ((-i5) / 4.0f));
            if (iRound != i4) {
                edgeEffect.finish();
            }
            return i4 - iRound;
        }
        if (i4 >= 0 || edgeEffect2 == null || j.M(edgeEffect2) == 0.0f) {
            return i4;
        }
        float f4 = i5;
        int iRound2 = Math.round(j.o0(edgeEffect2, (i4 * 4.0f) / f4, 0.5f) * (f4 / 4.0f));
        if (iRound2 != i4) {
            edgeEffect2.finish();
        }
        return i4 - iRound2;
    }

    public static void setDebugAssertionsEnabled(boolean z3) {
        B0 = z3;
    }

    public static void setVerboseLoggingEnabled(boolean z3) {
        C0 = z3;
    }

    public final void A() {
        if (this.K != null) {
            return;
        }
        ((i1) this.H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.K = edgeEffect;
        if (this.f580h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void B() {
        if (this.J != null) {
            return;
        }
        ((i1) this.H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.J = edgeEffect;
        if (this.f580h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String C() {
        return " " + super.toString() + ", adapter:" + this.f590m + ", layout:" + this.f592n + ", context:" + getContext();
    }

    public final void D(h1 h1Var) {
        if (getScrollState() != 2) {
            h1Var.getClass();
            return;
        }
        OverScroller overScroller = this.f575e0.f1700e;
        overScroller.getFinalX();
        overScroller.getCurrX();
        h1Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View E(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean F(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f598q;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            x0 x0Var = (x0) arrayList.get(i4);
            if (x0Var.b(motionEvent) && action != 3) {
                this.f600r = x0Var;
                return true;
            }
        }
        return false;
    }

    public final void G(int[] iArr) {
        int iE = this.f576f.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        for (int i6 = 0; i6 < iE; i6++) {
            l1 l1VarM = M(this.f576f.d(i6));
            if (!l1VarM.r()) {
                int iD = l1VarM.d();
                if (iD < i4) {
                    i4 = iD;
                }
                if (iD > i5) {
                    i5 = iD;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
    }

    public final l1 I(int i4) {
        l1 l1Var = null;
        if (this.D) {
            return null;
        }
        int iH = this.f576f.h();
        for (int i5 = 0; i5 < iH; i5++) {
            l1 l1VarM = M(this.f576f.g(i5));
            if (l1VarM != null && !l1VarM.k() && J(l1VarM) == i4) {
                if (!this.f576f.j(l1VarM.f1711a)) {
                    return l1VarM;
                }
                l1Var = l1VarM;
            }
        }
        return l1Var;
    }

    public final int J(l1 l1Var) {
        if (l1Var.f(524) || !l1Var.h()) {
            return -1;
        }
        b bVar = this.f574e;
        int i4 = l1Var.f1713c;
        ArrayList arrayList = bVar.f1564b;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            a aVar = (a) arrayList.get(i5);
            int i6 = aVar.f1551a;
            if (i6 != 1) {
                if (i6 == 2) {
                    int i7 = aVar.f1552b;
                    if (i7 <= i4) {
                        int i8 = aVar.f1554d;
                        if (i7 + i8 > i4) {
                            return -1;
                        }
                        i4 -= i8;
                    } else {
                        continue;
                    }
                } else if (i6 == 8) {
                    int i9 = aVar.f1552b;
                    if (i9 == i4) {
                        i4 = aVar.f1554d;
                    } else {
                        if (i9 < i4) {
                            i4--;
                        }
                        if (aVar.f1554d <= i4) {
                            i4++;
                        }
                    }
                }
            } else if (aVar.f1552b <= i4) {
                i4 += aVar.f1554d;
            }
        }
        return i4;
    }

    public final long K(l1 l1Var) {
        return this.f590m.f1708b ? l1Var.f1715e : l1Var.f1713c;
    }

    public final l1 L(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return M(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect N(View view) {
        v0 v0Var = (v0) view.getLayoutParams();
        boolean z3 = v0Var.f1868c;
        Rect rect = v0Var.f1867b;
        if (!z3) {
            return rect;
        }
        if (this.f581h0.f1659g && (v0Var.f1866a.n() || v0Var.f1866a.i())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f596p;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Rect rect2 = this.f584j;
            rect2.set(0, 0, 0, 0);
            ((r0) arrayList.get(i4)).d(rect2, view);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        v0Var.f1868c = false;
        return rect;
    }

    public final boolean O() {
        return !this.f606u || this.D || this.f574e.g();
    }

    public final boolean P() {
        return this.F > 0;
    }

    public final void Q(int i4) {
        if (this.f592n == null) {
            return;
        }
        setScrollState(2);
        this.f592n.r0(i4);
        awakenScrollBars();
    }

    public final void R() {
        int iH = this.f576f.h();
        for (int i4 = 0; i4 < iH; i4++) {
            ((v0) this.f576f.g(i4).getLayoutParams()).f1868c = true;
        }
        ArrayList arrayList = this.f570c.f1575c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            v0 v0Var = (v0) ((l1) arrayList.get(i5)).f1711a.getLayoutParams();
            if (v0Var != null) {
                v0Var.f1868c = true;
            }
        }
    }

    public final void S(int i4, int i5, boolean z3) {
        int i6 = i4 + i5;
        int iH = this.f576f.h();
        for (int i7 = 0; i7 < iH; i7++) {
            l1 l1VarM = M(this.f576f.g(i7));
            if (l1VarM != null && !l1VarM.r()) {
                int i8 = l1VarM.f1713c;
                h1 h1Var = this.f581h0;
                if (i8 >= i6) {
                    if (C0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i7 + " holder " + l1VarM + " now at position " + (l1VarM.f1713c - i5));
                    }
                    l1VarM.o(-i5, z3);
                    h1Var.f1658f = true;
                } else if (i8 >= i4) {
                    if (C0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove attached child " + i7 + " holder " + l1VarM + " now REMOVED");
                    }
                    l1VarM.b(8);
                    l1VarM.o(-i5, z3);
                    l1VarM.f1713c = i4 - 1;
                    h1Var.f1658f = true;
                }
            }
        }
        b1 b1Var = this.f570c;
        ArrayList arrayList = b1Var.f1575c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            l1 l1Var = (l1) arrayList.get(size);
            if (l1Var != null) {
                int i9 = l1Var.f1713c;
                if (i9 >= i6) {
                    if (C0) {
                        Log.d("RecyclerView", "offsetPositionRecordsForRemove cached " + size + " holder " + l1Var + " now at position " + (l1Var.f1713c - i5));
                    }
                    l1Var.o(-i5, z3);
                } else if (i9 >= i4) {
                    l1Var.b(8);
                    b1Var.h(size);
                }
            }
        }
        requestLayout();
    }

    public final void T() {
        this.F++;
    }

    public final void U(boolean z3) {
        int i4;
        AccessibilityManager accessibilityManager;
        int i5 = this.F - 1;
        this.F = i5;
        if (i5 < 1) {
            if (B0 && i5 < 0) {
                throw new IllegalStateException(x.e(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.F = 0;
            if (z3) {
                int i6 = this.f616z;
                this.f616z = 0;
                if (i6 != 0 && (accessibilityManager = this.B) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(FileUtils.FileMode.MODE_ISUID);
                    l0.b.b(accessibilityEventObtain, i6);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.f609v0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    l1 l1Var = (l1) arrayList.get(size);
                    if (l1Var.f1711a.getParent() == this && !l1Var.r() && (i4 = l1Var.f1727q) != -1) {
                        WeakHashMap weakHashMap = k0.w0.f3122a;
                        f0.s(l1Var.f1711a, i4);
                        l1Var.f1727q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void V(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.O) {
            int i4 = actionIndex == 0 ? 1 : 0;
            this.O = motionEvent.getPointerId(i4);
            int x3 = (int) (motionEvent.getX(i4) + 0.5f);
            this.S = x3;
            this.Q = x3;
            int y3 = (int) (motionEvent.getY(i4) + 0.5f);
            this.T = y3;
            this.R = y3;
        }
    }

    public final void W() {
        if (this.f593n0 || !this.f602s) {
            return;
        }
        WeakHashMap weakHashMap = k0.w0.f3122a;
        f0.m(this, this.f611w0);
        this.f593n0 = true;
    }

    public final void X() {
        boolean z3;
        boolean z4 = false;
        if (this.D) {
            b bVar = this.f574e;
            bVar.l(bVar.f1564b);
            bVar.l(bVar.f1565c);
            bVar.f1568f = 0;
            if (this.E) {
                this.f592n.b0();
            }
        }
        if (this.M == null || !this.f592n.D0()) {
            this.f574e.c();
        } else {
            this.f574e.j();
        }
        boolean z5 = this.f587k0 || this.f589l0;
        boolean z6 = this.f606u && this.M != null && ((z3 = this.D) || z5 || this.f592n.f1835f) && (!z3 || this.f590m.f1708b);
        h1 h1Var = this.f581h0;
        h1Var.f1662j = z6;
        if (z6 && z5 && !this.D && this.M != null && this.f592n.D0()) {
            z4 = true;
        }
        h1Var.f1663k = z4;
    }

    public final void Y(boolean z3) {
        this.E = z3 | this.E;
        this.D = true;
        int iH = this.f576f.h();
        for (int i4 = 0; i4 < iH; i4++) {
            l1 l1VarM = M(this.f576f.g(i4));
            if (l1VarM != null && !l1VarM.r()) {
                l1VarM.b(6);
            }
        }
        R();
        b1 b1Var = this.f570c;
        ArrayList arrayList = b1Var.f1575c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            l1 l1Var = (l1) arrayList.get(i5);
            if (l1Var != null) {
                l1Var.b(6);
                l1Var.a(null);
            }
        }
        l0 l0Var = b1Var.f1580h.f590m;
        if (l0Var == null || !l0Var.f1708b) {
            b1Var.g();
        }
    }

    public final void Z(l1 l1Var, p0 p0Var) {
        l1Var.f1720j &= -8193;
        boolean z3 = this.f581h0.f1660h;
        x1 x1Var = this.f578g;
        if (z3 && l1Var.n() && !l1Var.k() && !l1Var.r()) {
            ((e) x1Var.f1883c).f(K(l1Var), l1Var);
        }
        x1Var.c(l1Var, p0Var);
    }

    public final int a0(int i4, float f4) {
        float height = f4 / getHeight();
        float width = i4 / getWidth();
        EdgeEffect edgeEffect = this.I;
        float f5 = 0.0f;
        if (edgeEffect == null || j.M(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.K;
            if (edgeEffect2 != null && j.M(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.K.onRelease();
                } else {
                    float fO0 = j.o0(this.K, width, height);
                    if (j.M(this.K) == 0.0f) {
                        this.K.onRelease();
                    }
                    f5 = fO0;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.I.onRelease();
            } else {
                float f6 = -j.o0(this.I, -width, 1.0f - height);
                if (j.M(this.I) == 0.0f) {
                    this.I.onRelease();
                }
                f5 = f6;
            }
            invalidate();
        }
        return Math.round(f5 * getWidth());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i4, int i5) {
        u0 u0Var = this.f592n;
        if (u0Var != null) {
            u0Var.getClass();
        }
        super.addFocusables(arrayList, i4, i5);
    }

    public final int b0(int i4, float f4) {
        float width = f4 / getWidth();
        float height = i4 / getHeight();
        EdgeEffect edgeEffect = this.J;
        float f5 = 0.0f;
        if (edgeEffect == null || j.M(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.L;
            if (edgeEffect2 != null && j.M(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.L.onRelease();
                } else {
                    float fO0 = j.o0(this.L, height, 1.0f - width);
                    if (j.M(this.L) == 0.0f) {
                        this.L.onRelease();
                    }
                    f5 = fO0;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.J.onRelease();
            } else {
                float f6 = -j.o0(this.J, -height, width);
                if (j.M(this.J) == 0.0f) {
                    this.J.onRelease();
                }
                f5 = f6;
            }
            invalidate();
        }
        return Math.round(f5 * getHeight());
    }

    public final void c0(r0 r0Var) {
        u0 u0Var = this.f592n;
        if (u0Var != null) {
            u0Var.c("Cannot remove item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f596p;
        arrayList.remove(r0Var);
        if (arrayList.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        R();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof v0) && this.f592n.f((v0) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        u0 u0Var = this.f592n;
        if (u0Var != null && u0Var.d()) {
            return this.f592n.j(this.f581h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        u0 u0Var = this.f592n;
        if (u0Var != null && u0Var.d()) {
            return this.f592n.k(this.f581h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        u0 u0Var = this.f592n;
        if (u0Var != null && u0Var.d()) {
            return this.f592n.l(this.f581h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        u0 u0Var = this.f592n;
        if (u0Var != null && u0Var.e()) {
            return this.f592n.m(this.f581h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        u0 u0Var = this.f592n;
        if (u0Var != null && u0Var.e()) {
            return this.f592n.n(this.f581h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        u0 u0Var = this.f592n;
        if (u0Var != null && u0Var.e()) {
            return this.f592n.o(this.f581h0);
        }
        return 0;
    }

    public final void d0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f584j;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof v0) {
            v0 v0Var = (v0) layoutParams;
            if (!v0Var.f1868c) {
                int i4 = rect.left;
                Rect rect2 = v0Var.f1867b;
                rect.left = i4 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f592n.o0(this, view, this.f584j, !this.f606u, view2 == null);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f4, float f5, boolean z3) {
        return getScrollingChildHelper().a(f4, f5, z3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f4, float f5) {
        return getScrollingChildHelper().b(f4, f5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i4, int i5, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i4, i5, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i4, int i5, int i6, int i7, int[] iArr) {
        return getScrollingChildHelper().e(i4, i5, i6, i7, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z3;
        super.draw(canvas);
        ArrayList arrayList = this.f596p;
        int size = arrayList.size();
        boolean z4 = false;
        for (int i4 = 0; i4 < size; i4++) {
            ((r0) arrayList.get(i4)).f(canvas, this);
        }
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z3 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f580h ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.I;
            z3 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f580h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.J;
            z3 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f580h ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.K;
            z3 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f580h) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z4 = true;
            }
            z3 |= z4;
            canvas.restoreToCount(iSave4);
        }
        if ((z3 || this.M == null || arrayList.size() <= 0 || !this.M.f()) && !z3) {
            return;
        }
        WeakHashMap weakHashMap = k0.w0.f3122a;
        f0.k(this);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j4) {
        return super.drawChild(canvas, view, j4);
    }

    public final void e0() {
        VelocityTracker velocityTracker = this.P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        m0(0);
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = k0.w0.f3122a;
            f0.k(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:35:0x0105  */
    public final boolean f0(int i4, int i5, MotionEvent motionEvent, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z3;
        p();
        l0 l0Var = this.f590m;
        int[] iArr = this.f607u0;
        if (l0Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            g0(i4, i5, iArr);
            int i11 = iArr[0];
            int i12 = iArr[1];
            i7 = i11;
            i8 = i12;
            i9 = i4 - i11;
            i10 = i5 - i12;
        } else {
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        if (!this.f596p.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        w(i7, i8, i9, i10, this.f603s0, i6, iArr);
        int i13 = iArr[0];
        int i14 = i9 - i13;
        int i15 = iArr[1];
        int i16 = i10 - i15;
        boolean z4 = (i13 == 0 && i15 == 0) ? false : true;
        int i17 = this.S;
        int[] iArr2 = this.f603s0;
        int i18 = iArr2[0];
        this.S = i17 - i18;
        int i19 = this.T;
        int i20 = iArr2[1];
        this.T = i19 - i20;
        int[] iArr3 = this.f605t0;
        iArr3[0] = iArr3[0] + i18;
        iArr3[1] = iArr3[1] + i20;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && (motionEvent.getSource() & 8194) != 8194) {
                float x3 = motionEvent.getX();
                float f4 = i14;
                float y3 = motionEvent.getY();
                float f5 = i16;
                if (f4 < 0.0f) {
                    z();
                    j.o0(this.I, (-f4) / getWidth(), 1.0f - (y3 / getHeight()));
                } else {
                    if (f4 > 0.0f) {
                        A();
                        j.o0(this.K, f4 / getWidth(), y3 / getHeight());
                    } else {
                        z3 = false;
                    }
                    if (f5 < 0.0f) {
                        B();
                        j.o0(this.J, (-f5) / getHeight(), x3 / getWidth());
                    } else if (f5 > 0.0f) {
                        y();
                        j.o0(this.L, f5 / getHeight(), 1.0f - (x3 / getWidth()));
                    } else if (!z3 || f4 != 0.0f || f5 != 0.0f) {
                    }
                    WeakHashMap weakHashMap = k0.w0.f3122a;
                    f0.k(this);
                }
                z3 = true;
                if (f5 < 0.0f) {
                    B();
                    j.o0(this.J, (-f5) / getHeight(), x3 / getWidth());
                } else if (f5 > 0.0f) {
                    y();
                    j.o0(this.L, f5 / getHeight(), 1.0f - (x3 / getWidth()));
                } else if (!z3) {
                }
                WeakHashMap weakHashMap2 = k0.w0.f3122a;
                f0.k(this);
            }
            n(i4, i5);
        }
        if (i7 != 0 || i8 != 0) {
            x(i7, i8);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z4 && i7 == 0 && i8 == 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i4) {
        View viewV;
        int i5;
        byte b4;
        boolean z3;
        this.f592n.getClass();
        boolean z4 = (this.f590m == null || this.f592n == null || P() || this.f612x) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        h1 h1Var = this.f581h0;
        b1 b1Var = this.f570c;
        if (z4 && (i4 == 2 || i4 == 1)) {
            if (this.f592n.e()) {
                if (focusFinder.findNextFocus(this, view, i4 == 2 ? 130 : 33) == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (!z3 && this.f592n.d()) {
                z3 = focusFinder.findNextFocus(this, view, (this.f592n.E() == 1) ^ (i4 == 2) ? 66 : 17) == null;
            }
            if (z3) {
                p();
                if (E(view) == null) {
                    return null;
                }
                k0();
                this.f592n.V(view, i4, b1Var, h1Var);
                l0(false);
            }
            viewV = focusFinder.findNextFocus(this, view, i4);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i4);
            if (viewFindNextFocus == null && z4) {
                p();
                if (E(view) == null) {
                    return null;
                }
                k0();
                viewV = this.f592n.V(view, i4, b1Var, h1Var);
                l0(false);
            } else {
                viewV = viewFindNextFocus;
            }
        }
        if (viewV != null && !viewV.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i4);
            }
            d0(viewV, null);
            return view;
        }
        if (viewV != null && viewV != this && viewV != view && E(viewV) != null) {
            if (view == null || E(view) == null) {
                return viewV;
            }
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.f584j;
            rect.set(0, 0, width, height);
            int width2 = viewV.getWidth();
            int height2 = viewV.getHeight();
            Rect rect2 = this.f586k;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewV, rect2);
            int i6 = this.f592n.E() == 1 ? -1 : 1;
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                i5 = 1;
            } else {
                int i9 = rect.right;
                int i10 = rect2.right;
                i5 = ((i9 > i10 || i7 >= i10) && i7 > i8) ? -1 : 0;
            }
            int i11 = rect.top;
            int i12 = rect2.top;
            if ((i11 < i12 || rect.bottom <= i12) && rect.bottom < rect2.bottom) {
                b4 = 1;
            } else {
                int i13 = rect.bottom;
                int i14 = rect2.bottom;
                b4 = ((i13 > i14 || i11 >= i14) && i11 > i12) ? (byte) -1 : (byte) 0;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 17) {
                        if (i4 != 33) {
                            if (i4 != 66) {
                                if (i4 != 130) {
                                    StringBuilder sb = new StringBuilder("Invalid direction: ");
                                    sb.append(i4);
                                    throw new IllegalArgumentException(x.e(this, sb));
                                }
                                if (b4 > 0) {
                                    return viewV;
                                }
                            } else if (i5 > 0) {
                                return viewV;
                            }
                        } else if (b4 < 0) {
                            return viewV;
                        }
                    } else if (i5 < 0) {
                        return viewV;
                    }
                } else {
                    if (b4 > 0) {
                        return viewV;
                    }
                    if (b4 == 0 && i5 * i6 > 0) {
                        return viewV;
                    }
                }
            } else {
                if (b4 < 0) {
                    return viewV;
                }
                if (b4 == 0 && i5 * i6 < 0) {
                    return viewV;
                }
            }
        }
        return super.focusSearch(view, i4);
    }

    public final void g0(int i4, int i5, int[] iArr) {
        l1 l1Var;
        k0();
        T();
        int i6 = l.f2002a;
        k.a("RV Scroll");
        h1 h1Var = this.f581h0;
        D(h1Var);
        b1 b1Var = this.f570c;
        int iQ0 = i4 != 0 ? this.f592n.q0(i4, b1Var, h1Var) : 0;
        int iS0 = i5 != 0 ? this.f592n.s0(i5, b1Var, h1Var) : 0;
        k.b();
        int iE = this.f576f.e();
        for (int i7 = 0; i7 < iE; i7++) {
            View viewD = this.f576f.d(i7);
            l1 l1VarL = L(viewD);
            if (l1VarL != null && (l1Var = l1VarL.f1719i) != null) {
                int left = viewD.getLeft();
                int top2 = viewD.getTop();
                View view = l1Var.f1711a;
                if (left != view.getLeft() || top2 != view.getTop()) {
                    view.layout(left, top2, view.getWidth() + left, view.getHeight() + top2);
                }
            }
        }
        U(true);
        l0(false);
        if (iArr != null) {
            iArr[0] = iQ0;
            iArr[1] = iS0;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        u0 u0Var = this.f592n;
        if (u0Var != null) {
            return u0Var.r();
        }
        throw new IllegalStateException(x.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        u0 u0Var = this.f592n;
        if (u0Var != null) {
            return u0Var.s(getContext(), attributeSet);
        }
        throw new IllegalStateException(x.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public l0 getAdapter() {
        return this.f590m;
    }

    @Override // android.view.View
    public int getBaseline() {
        u0 u0Var = this.f592n;
        if (u0Var == null) {
            return super.getBaseline();
        }
        u0Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i4, int i5) {
        n0 n0Var = this.f597p0;
        if (n0Var == null) {
            return super.getChildDrawingOrder(i4, i5);
        }
        y yVar = (y) ((d.a) n0Var).f1209a;
        View view = yVar.f1906w;
        if (view == null) {
            return i5;
        }
        int iIndexOfChild = yVar.f1907x;
        if (iIndexOfChild == -1) {
            iIndexOfChild = yVar.f1901r.indexOfChild(view);
            yVar.f1907x = iIndexOfChild;
        }
        if (i5 == i4 - 1) {
            return iIndexOfChild;
        }
        return i5 < iIndexOfChild ? i5 : i5 + 1;
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f580h;
    }

    public n1 getCompatAccessibilityDelegate() {
        return this.f595o0;
    }

    public o0 getEdgeEffectFactory() {
        return this.H;
    }

    public q0 getItemAnimator() {
        return this.M;
    }

    public int getItemDecorationCount() {
        return this.f596p.size();
    }

    public u0 getLayoutManager() {
        return this.f592n;
    }

    public int getMaxFlingVelocity() {
        return this.f567a0;
    }

    public int getMinFlingVelocity() {
        return this.W;
    }

    public long getNanoTime() {
        if (H0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public w0 getOnFlingListener() {
        return this.V;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f573d0;
    }

    public a1 getRecycledViewPool() {
        return this.f570c.c();
    }

    public int getScrollState() {
        return this.N;
    }

    public final void h(l1 l1Var) {
        View view = l1Var.f1711a;
        boolean z3 = view.getParent() == this;
        this.f570c.m(L(view));
        if (l1Var.m()) {
            this.f576f.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z3) {
            this.f576f.a(view, -1, true);
            return;
        }
        f1.d dVar = this.f576f;
        int iIndexOfChild = dVar.f1595a.f1697a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            dVar.f1596b.h(iIndexOfChild);
            dVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void h0(int i4) {
        e0 e0Var;
        if (this.f612x) {
            return;
        }
        setScrollState(0);
        k1 k1Var = this.f575e0;
        k1Var.f1704i.removeCallbacks(k1Var);
        k1Var.f1700e.abortAnimation();
        u0 u0Var = this.f592n;
        if (u0Var != null && (e0Var = u0Var.f1834e) != null) {
            e0Var.i();
        }
        u0 u0Var2 = this.f592n;
        if (u0Var2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            u0Var2.r0(i4);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().g(0);
    }

    public final void i(r0 r0Var) {
        u0 u0Var = this.f592n;
        if (u0Var != null) {
            u0Var.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f596p;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(r0Var);
        R();
        requestLayout();
    }

    public final boolean i0(EdgeEffect edgeEffect, int i4, int i5) {
        if (i4 > 0) {
            return true;
        }
        float fM = j.M(edgeEffect) * i5;
        float fAbs = Math.abs(-i4) * 0.35f;
        float f4 = this.f566a * 0.015f;
        double dLog = Math.log(fAbs / f4);
        double d4 = E0;
        return ((float) (Math.exp((d4 / (d4 - 1.0d)) * dLog) * ((double) f4))) < fM;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f602s;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f612x;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f3091d;
    }

    public final void j(y0 y0Var) {
        if (this.f585j0 == null) {
            this.f585j0 = new ArrayList();
        }
        this.f585j0.add(y0Var);
    }

    public final void j0(int i4, int i5, boolean z3) {
        u0 u0Var = this.f592n;
        if (u0Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f612x) {
            return;
        }
        if (!u0Var.d()) {
            i4 = 0;
        }
        if (!this.f592n.e()) {
            i5 = 0;
        }
        if (i4 == 0 && i5 == 0) {
            return;
        }
        if (z3) {
            int i6 = i4 != 0 ? 1 : 0;
            if (i5 != 0) {
                i6 |= 2;
            }
            getScrollingChildHelper().h(i6, 1);
        }
        this.f575e0.c(i4, i5, Integer.MIN_VALUE, null);
    }

    public final void k(String str) {
        if (P()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(x.e(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.G > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(x.e(this, new StringBuilder(""))));
        }
    }

    public final void k0() {
        int i4 = this.f608v + 1;
        this.f608v = i4;
        if (i4 != 1 || this.f612x) {
            return;
        }
        this.f610w = false;
    }

    public final void l0(boolean z3) {
        if (this.f608v < 1) {
            if (B0) {
                throw new IllegalStateException(x.e(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.f608v = 1;
        }
        if (!z3 && !this.f612x) {
            this.f610w = false;
        }
        if (this.f608v == 1) {
            if (z3 && this.f610w && !this.f612x && this.f592n != null && this.f590m != null) {
                s();
            }
            if (!this.f612x) {
                this.f610w = false;
            }
        }
        this.f608v--;
    }

    public final void m() {
        int iH = this.f576f.h();
        for (int i4 = 0; i4 < iH; i4++) {
            l1 l1VarM = M(this.f576f.g(i4));
            if (!l1VarM.r()) {
                l1VarM.f1714d = -1;
                l1VarM.f1717g = -1;
            }
        }
        b1 b1Var = this.f570c;
        ArrayList arrayList = b1Var.f1575c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            l1 l1Var = (l1) arrayList.get(i5);
            l1Var.f1714d = -1;
            l1Var.f1717g = -1;
        }
        ArrayList arrayList2 = b1Var.f1573a;
        int size2 = arrayList2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            l1 l1Var2 = (l1) arrayList2.get(i6);
            l1Var2.f1714d = -1;
            l1Var2.f1717g = -1;
        }
        ArrayList arrayList3 = b1Var.f1574b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i7 = 0; i7 < size3; i7++) {
                l1 l1Var3 = (l1) b1Var.f1574b.get(i7);
                l1Var3.f1714d = -1;
                l1Var3.f1717g = -1;
            }
        }
    }

    public final void m0(int i4) {
        getScrollingChildHelper().i(i4);
    }

    public final void n(int i4, int i5) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.I;
        if (edgeEffect == null || edgeEffect.isFinished() || i4 <= 0) {
            zIsFinished = false;
        } else {
            this.I.onRelease();
            zIsFinished = this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i4 < 0) {
            this.K.onRelease();
            zIsFinished |= this.K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i5 > 0) {
            this.J.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i5 < 0) {
            this.L.onRelease();
            zIsFinished |= this.L.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = k0.w0.f3122a;
            f0.k(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.F = 0;
        this.f602s = true;
        this.f606u = this.f606u && !isLayoutRequested();
        this.f570c.e();
        u0 u0Var = this.f592n;
        if (u0Var != null) {
            u0Var.f1836g = true;
            u0Var.T(this);
        }
        this.f593n0 = false;
        if (H0) {
            ThreadLocal threadLocal = s.f1799g;
            s sVar = (s) threadLocal.get();
            this.f577f0 = sVar;
            if (sVar == null) {
                s sVar2 = new s();
                sVar2.f1801c = new ArrayList();
                sVar2.f1804f = new ArrayList();
                this.f577f0 = sVar2;
                WeakHashMap weakHashMap = k0.w0.f3122a;
                Display displayB = g0.b(this);
                if (isInEditMode() || displayB == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayB.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                s sVar3 = this.f577f0;
                sVar3.f1803e = (long) (1.0E9f / refreshRate);
                threadLocal.set(sVar3);
            }
            s sVar4 = this.f577f0;
            sVar4.getClass();
            boolean z3 = B0;
            ArrayList arrayList = sVar4.f1801c;
            if (z3 && arrayList.contains(this)) {
                throw new IllegalStateException("RecyclerView already present in worker list!");
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        b1 b1Var;
        s sVar;
        e0 e0Var;
        super.onDetachedFromWindow();
        q0 q0Var = this.M;
        if (q0Var != null) {
            q0Var.e();
        }
        int i4 = 0;
        setScrollState(0);
        k1 k1Var = this.f575e0;
        k1Var.f1704i.removeCallbacks(k1Var);
        k1Var.f1700e.abortAnimation();
        u0 u0Var = this.f592n;
        if (u0Var != null && (e0Var = u0Var.f1834e) != null) {
            e0Var.i();
        }
        this.f602s = false;
        u0 u0Var2 = this.f592n;
        if (u0Var2 != null) {
            u0Var2.f1836g = false;
            u0Var2.U(this);
        }
        this.f609v0.clear();
        removeCallbacks(this.f611w0);
        this.f578g.getClass();
        while (w1.f1872d.a() != null) {
        }
        int i5 = 0;
        while (true) {
            b1Var = this.f570c;
            ArrayList arrayList = b1Var.f1575c;
            if (i5 >= arrayList.size()) {
                break;
            }
            j.e(((l1) arrayList.get(i5)).f1711a);
            i5++;
        }
        b1Var.f(b1Var.f1580h.f590m, false);
        k0.d1 d1Var = new k0.d1(i4, this);
        while (d1Var.hasNext()) {
            View view = (View) d1Var.next();
            q0.a aVar = (q0.a) view.getTag(top.niunaijun.blackbox.R.id.pooling_container_listener_holder_tag);
            if (aVar == null) {
                aVar = new q0.a();
                view.setTag(top.niunaijun.blackbox.R.id.pooling_container_listener_holder_tag, aVar);
            }
            ArrayList arrayList2 = aVar.f4222a;
            int iA = e2.a.A(arrayList2);
            if (-1 < iA) {
                x.q(arrayList2.get(iA));
                throw null;
            }
        }
        if (!H0 || (sVar = this.f577f0) == null) {
            return;
        }
        boolean zRemove = sVar.f1801c.remove(this);
        if (B0 && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
        this.f577f0 = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f596p;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((r0) arrayList.get(i4)).e(canvas, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f4;
        float axisValue;
        if (this.f592n != null && !this.f612x && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f4 = this.f592n.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f592n.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f592n.e()) {
                    f4 = -axisValue2;
                } else if (this.f592n.d()) {
                    axisValue = axisValue2;
                    f4 = 0.0f;
                } else {
                    f4 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f4 = 0.0f;
                axisValue = 0.0f;
            }
            if (f4 != 0.0f || axisValue != 0.0f) {
                int i4 = (int) (axisValue * this.f569b0);
                int i5 = (int) (f4 * this.f571c0);
                u0 u0Var = this.f592n;
                if (u0Var == null) {
                    Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                } else if (!this.f612x) {
                    int[] iArr = this.f607u0;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    boolean zD = u0Var.d();
                    boolean zE = this.f592n.e();
                    int i6 = zE ? (zD ? 1 : 0) | 2 : zD ? 1 : 0;
                    float y3 = motionEvent.getY();
                    float x3 = motionEvent.getX();
                    int iA0 = i4 - a0(i4, y3);
                    int iB0 = i5 - b0(i5, x3);
                    getScrollingChildHelper().h(i6, 1);
                    if (v(zD ? iA0 : 0, zE ? iB0 : 0, this.f607u0, this.f603s0, 1)) {
                        iA0 -= iArr[0];
                        iB0 -= iArr[1];
                    }
                    f0(zD ? iA0 : 0, zE ? iB0 : 0, motionEvent, 1);
                    s sVar = this.f577f0;
                    if (sVar != null && (iA0 != 0 || iB0 != 0)) {
                        sVar.a(this, iA0, iB0);
                    }
                    m0(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x01ae  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        int i4;
        boolean z4;
        if (this.f612x) {
            return false;
        }
        this.f600r = null;
        if (F(motionEvent)) {
            e0();
            setScrollState(0);
            return true;
        }
        u0 u0Var = this.f592n;
        if (u0Var == null) {
            return false;
        }
        boolean zD = u0Var.d();
        boolean zE = this.f592n.e();
        if (this.P == null) {
            this.P = VelocityTracker.obtain();
        }
        this.P.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f614y) {
                this.f614y = false;
            }
            this.O = motionEvent.getPointerId(0);
            int x3 = (int) (motionEvent.getX() + 0.5f);
            this.S = x3;
            this.Q = x3;
            int y3 = (int) (motionEvent.getY() + 0.5f);
            this.T = y3;
            this.R = y3;
            EdgeEffect edgeEffect = this.I;
            if (edgeEffect == null || j.M(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
                z3 = false;
            } else {
                j.o0(this.I, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
                z3 = true;
            }
            EdgeEffect edgeEffect2 = this.K;
            boolean z5 = z3;
            if (edgeEffect2 != null) {
                z5 = z3;
                if (j.M(edgeEffect2) != 0.0f) {
                    z5 = z3;
                    if (!canScrollHorizontally(1)) {
                        j.o0(this.K, 0.0f, motionEvent.getY() / getHeight());
                        z5 = true;
                    }
                }
            }
            EdgeEffect edgeEffect3 = this.J;
            boolean z6 = z5;
            if (edgeEffect3 != null) {
                z6 = z5;
                if (j.M(edgeEffect3) != 0.0f) {
                    z6 = z5;
                    if (!canScrollVertically(-1)) {
                        j.o0(this.J, 0.0f, motionEvent.getX() / getWidth());
                        z6 = true;
                    }
                }
            }
            EdgeEffect edgeEffect4 = this.L;
            if (edgeEffect4 == null || j.M(edgeEffect4) == 0.0f || canScrollVertically(1)) {
                if (z6 || this.N == 2) {
                }
                int[] iArr = this.f605t0;
                iArr[1] = 0;
                iArr[0] = 0;
                i4 = zD;
                if (zE) {
                    i4 = (zD ? 1 : 0) | 2;
                }
                getScrollingChildHelper().h(i4, 0);
            } else {
                j.o0(this.L, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            }
            getParent().requestDisallowInterceptTouchEvent(true);
            setScrollState(1);
            m0(1);
            int[] iArr2 = this.f605t0;
            iArr2[1] = 0;
            iArr2[0] = 0;
            i4 = zD;
            if (zE) {
                i4 = (zD ? 1 : 0) | 2;
            }
            getScrollingChildHelper().h(i4, 0);
        } else if (actionMasked == 1) {
            this.P.clear();
            m0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.O + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x4 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y4 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.N != 1) {
                int i5 = x4 - this.Q;
                int i6 = y4 - this.R;
                if (!zD || Math.abs(i5) <= this.U) {
                    z4 = false;
                } else {
                    this.S = x4;
                    z4 = true;
                }
                if (zE && Math.abs(i6) > this.U) {
                    this.T = y4;
                } else if (z4) {
                }
                setScrollState(1);
            }
        } else if (actionMasked == 3) {
            e0();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.O = motionEvent.getPointerId(actionIndex);
            int x5 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.S = x5;
            this.Q = x5;
            int y5 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.T = y5;
            this.R = y5;
        } else if (actionMasked == 6) {
            V(motionEvent);
        }
        return this.N == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        int i8 = l.f2002a;
        k.a("RV OnLayout");
        s();
        k.b();
        this.f606u = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        u0 u0Var = this.f592n;
        if (u0Var == null) {
            q(i4, i5);
            return;
        }
        boolean zN = u0Var.N();
        boolean z3 = false;
        h1 h1Var = this.f581h0;
        if (zN) {
            int mode = View.MeasureSpec.getMode(i4);
            int mode2 = View.MeasureSpec.getMode(i5);
            this.f592n.f1831b.q(i4, i5);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z3 = true;
            }
            this.f613x0 = z3;
            if (z3 || this.f590m == null) {
                return;
            }
            if (h1Var.f1656d == 1) {
                t();
            }
            this.f592n.u0(i4, i5);
            h1Var.f1661i = true;
            u();
            this.f592n.w0(i4, i5);
            if (this.f592n.z0()) {
                this.f592n.u0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                h1Var.f1661i = true;
                u();
                this.f592n.w0(i4, i5);
            }
            this.f615y0 = getMeasuredWidth();
            this.f617z0 = getMeasuredHeight();
            return;
        }
        if (this.f604t) {
            this.f592n.f1831b.q(i4, i5);
            return;
        }
        if (this.A) {
            k0();
            T();
            X();
            U(true);
            if (h1Var.f1663k) {
                h1Var.f1659g = true;
            } else {
                this.f574e.c();
                h1Var.f1659g = false;
            }
            this.A = false;
            l0(false);
        } else if (h1Var.f1663k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        l0 l0Var = this.f590m;
        if (l0Var != null) {
            h1Var.f1657e = l0Var.a();
        } else {
            h1Var.f1657e = 0;
        }
        k0();
        this.f592n.f1831b.q(i4, i5);
        l0(false);
        h1Var.f1659g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i4, Rect rect) {
        if (P()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i4, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e1 e1Var = (e1) parcelable;
        this.f572d = e1Var;
        super.onRestoreInstanceState(e1Var.f4315c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        e1 e1Var = new e1(super.onSaveInstanceState());
        e1 e1Var2 = this.f572d;
        if (e1Var2 != null) {
            e1Var.f1623e = e1Var2.f1623e;
        } else {
            u0 u0Var = this.f592n;
            if (u0Var != null) {
                e1Var.f1623e = u0Var.i0();
            } else {
                e1Var.f1623e = null;
            }
        }
        return e1Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i4, int i5, int i6, int i7) {
        super.onSizeChanged(i4, i5, i6, i7);
        if (i4 == i6 && i5 == i7) {
            return;
        }
        this.L = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0245  */
    /* JADX WARN: Code duplicated, block: B:154:0x0287  */
    /* JADX WARN: Code duplicated, block: B:193:0x030d  */
    /* JADX WARN: Code duplicated, block: B:256:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:258:0x03d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x03db  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea A[PHI: r0
  0x00ea: PHI (r0v58 int) = (r0v44 int), (r0v62 int) binds: [B:45:0x00d3, B:49:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RecyclerView recyclerView;
        boolean z3;
        RecyclerView recyclerView2;
        MotionEvent motionEvent2;
        int iMax;
        int i4;
        k1 k1Var;
        MotionEvent motionEvent3;
        int minFlingVelocity;
        boolean z4;
        f1.g0 g0VarD;
        int iJ;
        PointF pointFA;
        k1 k1Var2;
        int i5;
        RecyclerView recyclerView3;
        boolean z5;
        int i6 = 0;
        if (this.f612x || this.f614y) {
            return false;
        }
        x0 x0Var = this.f600r;
        if (x0Var != null) {
            recyclerView = this;
            z3 = true;
            x0Var.a(motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                recyclerView.f600r = null;
            }
        } else {
            if (motionEvent.getAction() == 0 || !F(motionEvent)) {
                u0 u0Var = this.f592n;
                if (u0Var == null) {
                    return false;
                }
                boolean zD = u0Var.d();
                boolean zE = this.f592n.e();
                if (this.P == null) {
                    this.P = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr = this.f605t0;
                if (actionMasked == 0) {
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr[0], iArr[1]);
                if (actionMasked != 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int iFindPointerIndex = motionEvent.findPointerIndex(this.O);
                            if (iFindPointerIndex < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.O + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            int iMax2 = this.S - x3;
                            int iMax3 = this.T - y3;
                            if (this.N != 1) {
                                if (zD) {
                                    iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.U) : Math.min(0, iMax2 + this.U);
                                    if (iMax2 != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                } else {
                                    z5 = false;
                                }
                                if (zE) {
                                    iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - this.U) : Math.min(0, iMax3 + this.U);
                                    if (iMax3 != 0) {
                                        z5 = true;
                                    }
                                }
                                if (z5) {
                                    setScrollState(1);
                                }
                            }
                            if (this.N == 1) {
                                int[] iArr2 = this.f607u0;
                                iArr2[0] = 0;
                                iArr2[1] = 0;
                                int iA0 = iMax2 - a0(iMax2, motionEvent.getY());
                                int iB0 = iMax3 - b0(iMax3, motionEvent.getX());
                                boolean zV = v(zD ? iA0 : 0, zE ? iB0 : 0, this.f607u0, this.f603s0, 0);
                                int[] iArr3 = this.f603s0;
                                if (zV) {
                                    iA0 -= iArr2[0];
                                    iB0 -= iArr2[1];
                                    iArr[0] = iArr[0] + iArr3[0];
                                    iArr[1] = iArr[1] + iArr3[1];
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                int i7 = iA0;
                                int i8 = iB0;
                                this.S = x3 - iArr3[0];
                                this.T = y3 - iArr3[1];
                                if (f0(zD ? i7 : 0, zE ? i8 : 0, motionEvent, 0)) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                s sVar = this.f577f0;
                                if (sVar != null && (i7 != 0 || i8 != 0)) {
                                    sVar.a(this, i7, i8);
                                }
                            }
                        } else if (actionMasked == 3) {
                            e0();
                            setScrollState(0);
                        } else if (actionMasked == 5) {
                            this.O = motionEvent.getPointerId(actionIndex);
                            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.S = x4;
                            this.Q = x4;
                            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.T = y4;
                            this.R = y4;
                        } else if (actionMasked == 6) {
                            V(motionEvent);
                        }
                        recyclerView2 = this;
                    } else {
                        this.P.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.P;
                        int i9 = this.f567a0;
                        velocityTracker.computeCurrentVelocity(1000, i9);
                        float f4 = zD ? -this.P.getXVelocity(this.O) : 0.0f;
                        float f5 = zE ? -this.P.getYVelocity(this.O) : 0.0f;
                        if (f4 == 0.0f && f5 == 0.0f) {
                            recyclerView3 = this;
                            i5 = 0;
                            motionEvent3 = motionEventObtain;
                        } else {
                            int i10 = (int) f4;
                            int iMax4 = (int) f5;
                            u0 u0Var2 = this.f592n;
                            if (u0Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else {
                                if (!this.f612x) {
                                    int iD = u0Var2.d();
                                    boolean zE2 = this.f592n.e();
                                    int i11 = this.W;
                                    if (iD == 0 || Math.abs(i10) < i11) {
                                        i10 = 0;
                                    }
                                    if (!zE2 || Math.abs(iMax4) < i11) {
                                        iMax4 = 0;
                                    }
                                    if (i10 != 0 || iMax4 != 0) {
                                        if (i10 == 0) {
                                            iMax = 0;
                                        } else {
                                            EdgeEffect edgeEffect = this.I;
                                            if (edgeEffect == null || j.M(edgeEffect) == 0.0f) {
                                                EdgeEffect edgeEffect2 = this.K;
                                                if (edgeEffect2 == null || j.M(edgeEffect2) == 0.0f) {
                                                    iMax = 0;
                                                } else if (i0(this.K, i10, getWidth())) {
                                                    this.K.onAbsorb(i10);
                                                    i10 = 0;
                                                }
                                            } else {
                                                int i12 = -i10;
                                                if (i0(this.I, i12, getWidth())) {
                                                    this.I.onAbsorb(i12);
                                                    i10 = 0;
                                                }
                                            }
                                            iMax = i10;
                                            i10 = 0;
                                        }
                                        if (iMax4 == 0) {
                                            i4 = iMax4;
                                            iMax4 = 0;
                                        } else {
                                            EdgeEffect edgeEffect3 = this.J;
                                            if (edgeEffect3 == null || j.M(edgeEffect3) == 0.0f) {
                                                EdgeEffect edgeEffect4 = this.L;
                                                if (edgeEffect4 == null || j.M(edgeEffect4) == 0.0f) {
                                                    i4 = iMax4;
                                                    iMax4 = 0;
                                                } else if (i0(this.L, iMax4, getHeight())) {
                                                    this.L.onAbsorb(iMax4);
                                                    iMax4 = 0;
                                                }
                                            } else {
                                                int i13 = -iMax4;
                                                if (i0(this.J, i13, getHeight())) {
                                                    this.J.onAbsorb(i13);
                                                    iMax4 = 0;
                                                }
                                            }
                                            i4 = 0;
                                        }
                                        k1 k1Var3 = this.f575e0;
                                        if (iMax != 0 || iMax4 != 0) {
                                            int i14 = -i9;
                                            iMax = Math.max(i14, Math.min(iMax, i9));
                                            iMax4 = Math.max(i14, Math.min(iMax4, i9));
                                            k1Var3.a(iMax, iMax4);
                                        }
                                        if (i10 != 0 || i4 != 0) {
                                            float f6 = i10;
                                            float f7 = i4;
                                            if (!dispatchNestedPreFling(f6, f7)) {
                                                boolean z6 = iD != 0 || zE2;
                                                dispatchNestedFling(f6, f7, z6);
                                                w0 w0Var = this.V;
                                                if (w0Var != null) {
                                                    i0 i0Var = (i0) w0Var;
                                                    u0 layoutManager = i0Var.f1673a.getLayoutManager();
                                                    if (layoutManager == 0 || i0Var.f1673a.getAdapter() == null || ((Math.abs(i4) <= (minFlingVelocity = i0Var.f1673a.getMinFlingVelocity()) && Math.abs(i10) <= minFlingVelocity) || !((z4 = layoutManager instanceof g1)))) {
                                                        k1Var = k1Var3;
                                                        motionEvent3 = motionEventObtain;
                                                        if (z6) {
                                                            if (zE2) {
                                                                iD = (iD == true ? 1 : 0) | 2;
                                                            }
                                                            getScrollingChildHelper().h(iD, 1);
                                                            int i15 = -i9;
                                                            k1Var.a(Math.max(i15, Math.min(i10, i9)), Math.max(i15, Math.min(i4, i9)));
                                                        }
                                                    } else {
                                                        h0 h0Var = !z4 ? null : new h0(i0Var, i0Var.f1673a.getContext(), i6);
                                                        if (h0Var == null) {
                                                            k1Var = k1Var3;
                                                            motionEvent3 = motionEventObtain;
                                                        } else {
                                                            int iD2 = layoutManager.D();
                                                            if (iD2 != 0) {
                                                                if (layoutManager.e()) {
                                                                    g0VarD = i0Var.e(layoutManager);
                                                                } else {
                                                                    g0VarD = layoutManager.d() ? i0Var.d(layoutManager) : null;
                                                                }
                                                                if (g0VarD == null) {
                                                                    k1Var = k1Var3;
                                                                    motionEvent3 = motionEventObtain;
                                                                } else {
                                                                    int iV = layoutManager.v();
                                                                    motionEvent3 = motionEventObtain;
                                                                    int i16 = Integer.MIN_VALUE;
                                                                    int i17 = Integer.MAX_VALUE;
                                                                    int i18 = 0;
                                                                    View view = null;
                                                                    View view2 = null;
                                                                    while (i18 < iV) {
                                                                        int i19 = iV;
                                                                        View viewU = layoutManager.u(i18);
                                                                        if (viewU == null) {
                                                                            k1Var2 = k1Var3;
                                                                        } else {
                                                                            k1Var2 = k1Var3;
                                                                            int iB = i0.b(viewU, g0VarD);
                                                                            if (iB <= 0 && iB > i16) {
                                                                                view2 = viewU;
                                                                                i16 = iB;
                                                                            }
                                                                            if (iB >= 0 && iB < i17) {
                                                                                view = viewU;
                                                                                i17 = iB;
                                                                            }
                                                                        }
                                                                        i18++;
                                                                        iV = i19;
                                                                        k1Var3 = k1Var2;
                                                                    }
                                                                    k1Var = k1Var3;
                                                                    boolean z7 = !layoutManager.d() ? i4 <= 0 : i10 <= 0;
                                                                    if (z7 && view != null) {
                                                                        iJ = u0.J(view);
                                                                    } else if (z7 || view2 == null) {
                                                                        if (z7) {
                                                                            view = view2;
                                                                        }
                                                                        if (view != null) {
                                                                            int iJ2 = ((z4 && (pointFA = ((g1) layoutManager).a(layoutManager.D() - 1)) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z7 ? -1 : 1) + u0.J(view);
                                                                            if (iJ2 >= 0 && iJ2 < iD2) {
                                                                                iJ = iJ2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        iJ = u0.J(view2);
                                                                    }
                                                                }
                                                                iJ = -1;
                                                            } else {
                                                                k1Var = k1Var3;
                                                                motionEvent3 = motionEventObtain;
                                                                iJ = -1;
                                                            }
                                                            if (iJ != -1) {
                                                                h0Var.f1607a = iJ;
                                                                layoutManager.C0(h0Var);
                                                            }
                                                        }
                                                        if (z6) {
                                                            if (zE2) {
                                                                iD = (iD == true ? 1 : 0) | 2;
                                                            }
                                                            getScrollingChildHelper().h(iD, 1);
                                                            int i110 = -i9;
                                                            k1Var.a(Math.max(i110, Math.min(i10, i9)), Math.max(i110, Math.min(i4, i9)));
                                                        }
                                                    }
                                                } else {
                                                    k1Var = k1Var3;
                                                    motionEvent3 = motionEventObtain;
                                                    if (z6) {
                                                        if (zE2) {
                                                            iD = (iD == true ? 1 : 0) | 2;
                                                        }
                                                        getScrollingChildHelper().h(iD, 1);
                                                        int i111 = -i9;
                                                        k1Var.a(Math.max(i111, Math.min(i10, i9)), Math.max(i111, Math.min(i4, i9)));
                                                    }
                                                }
                                            }
                                            i5 = 0;
                                            recyclerView3 = this;
                                        } else if (iMax != 0 || iMax4 != 0) {
                                            motionEvent3 = motionEventObtain;
                                        }
                                    }
                                }
                                e0();
                                motionEvent2 = motionEvent3;
                            }
                            motionEvent3 = motionEventObtain;
                            i5 = 0;
                            recyclerView3 = this;
                        }
                        recyclerView3.setScrollState(i5);
                        e0();
                        motionEvent2 = motionEvent3;
                    }
                    motionEvent2.recycle();
                    return true;
                }
                recyclerView2 = this;
                recyclerView2.O = motionEvent.getPointerId(0);
                int x5 = (int) (motionEvent.getX() + 0.5f);
                recyclerView2.S = x5;
                recyclerView2.Q = x5;
                int y5 = (int) (motionEvent.getY() + 0.5f);
                recyclerView2.T = y5;
                recyclerView2.R = y5;
                int i20 = zD;
                if (zE) {
                    i20 = (zD ? 1 : 0) | 2;
                }
                getScrollingChildHelper().h(i20, 0);
                motionEvent2 = motionEventObtain;
                recyclerView2.P.addMovement(motionEvent2);
                motionEvent2.recycle();
                return true;
            }
            recyclerView = this;
            z3 = true;
        }
        e0();
        recyclerView.setScrollState(0);
        return z3;
    }

    public final void p() {
        if (!this.f606u || this.D) {
            int i4 = l.f2002a;
            k.a("RV FullInvalidate");
            s();
            k.b();
            return;
        }
        if (this.f574e.g()) {
            b bVar = this.f574e;
            int i5 = bVar.f1568f;
            if ((i5 & 4) == 0 || (i5 & 11) != 0) {
                if (bVar.g()) {
                    int i6 = l.f2002a;
                    k.a("RV FullInvalidate");
                    s();
                    k.b();
                    return;
                }
                return;
            }
            int i7 = l.f2002a;
            k.a("RV PartialInvalidate");
            k0();
            T();
            this.f574e.j();
            if (!this.f610w) {
                int iE = this.f576f.e();
                for (int i8 = 0; i8 < iE; i8++) {
                    l1 l1VarM = M(this.f576f.d(i8));
                    if (l1VarM != null && !l1VarM.r() && l1VarM.n()) {
                        s();
                    }
                }
                this.f574e.b();
            }
            l0(true);
            U(true);
            k.b();
        }
    }

    public final void q(int i4, int i5) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = k0.w0.f3122a;
        setMeasuredDimension(u0.g(i4, paddingRight, f0.e(this)), u0.g(i5, getPaddingBottom() + getPaddingTop(), f0.d(this)));
    }

    public final void r(View view) {
        M(view);
        ArrayList arrayList = this.C;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                y yVar = (y) this.C.get(size);
                yVar.o(view);
                l1 l1VarL = yVar.f1901r.L(view);
                if (l1VarL != null) {
                    l1 l1Var = yVar.f1886c;
                    if (l1Var == null || l1VarL != l1Var) {
                        yVar.j(l1VarL, false);
                        if (yVar.f1884a.remove(l1VarL.f1711a)) {
                            yVar.f1896m.a(yVar.f1901r, l1VarL);
                        }
                    } else {
                        yVar.p(null, 0);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z3) {
        l1 l1VarM = M(view);
        if (l1VarM != null) {
            if (l1VarM.m()) {
                l1VarM.f1720j &= -257;
            } else if (!l1VarM.r()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(l1VarM);
                throw new IllegalArgumentException(x.e(this, sb));
            }
        } else if (B0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(x.e(this, sb2));
        }
        view.clearAnimation();
        r(view);
        super.removeDetachedView(view, z3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        e0 e0Var = this.f592n.f1834e;
        if ((e0Var == null || !e0Var.f1611e) && !P() && view2 != null) {
            d0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z3) {
        return this.f592n.o0(this, view, rect, z3, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z3) {
        ArrayList arrayList = this.f598q;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((x0) arrayList.get(i4)).c(z3);
        }
        super.requestDisallowInterceptTouchEvent(z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f608v != 0 || this.f612x) {
            this.f610w = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x036a  */
    /* JADX WARN: Code duplicated, block: B:182:0x036d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0382  */
    /* JADX WARN: Code duplicated, block: B:190:0x038a  */
    /* JADX WARN: Code duplicated, block: B:193:0x038f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0397  */
    /* JADX WARN: Code duplicated, block: B:199:0x039e  */
    /* JADX WARN: Code duplicated, block: B:202:0x03a8 A[LOOP:4: B:195:0x0395->B:202:0x03a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:205:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:208:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:211:0x03c3 A[LOOP:5: B:204:0x03b0->B:211:0x03c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:213:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:243:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x03a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x03c6 A[EDGE_INSN: B:248:0x03c6->B:212:0x03c6 BREAK  A[LOOP:5: B:204:0x03b0->B:211:0x03c3], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [f1.l1] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    public final void s() {
        View view;
        long j4;
        ?? r12;
        int i4;
        int iB;
        int i5;
        int iMin;
        l1 l1VarI;
        View view2;
        l1 l1VarI2;
        View view3;
        int i6;
        View viewFindViewById;
        ArrayList arrayList;
        View view4;
        boolean z3;
        p0 p0Var;
        int i7;
        if (this.f590m == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f592n == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        h1 h1Var = this.f581h0;
        boolean z4 = false;
        h1Var.f1661i = false;
        boolean z5 = this.f613x0 && !(this.f615y0 == getWidth() && this.f617z0 == getHeight());
        this.f615y0 = 0;
        this.f617z0 = 0;
        this.f613x0 = false;
        if (h1Var.f1656d == 1) {
            t();
            this.f592n.t0(this);
            u();
        } else {
            b bVar = this.f574e;
            if ((bVar.f1565c.isEmpty() || bVar.f1564b.isEmpty()) && !z5 && this.f592n.f1843n == getWidth() && this.f592n.f1844o == getHeight()) {
                this.f592n.t0(this);
            } else {
                this.f592n.t0(this);
                u();
            }
        }
        h1Var.a(4);
        k0();
        T();
        h1Var.f1656d = 1;
        boolean z6 = h1Var.f1662j;
        Long l4 = null;
        b1 b1Var = this.f570c;
        x1 x1Var = this.f578g;
        if (z6) {
            int iE = this.f576f.e() - 1;
            while (iE >= 0) {
                l1 l1VarM = M(this.f576f.d(iE));
                if (!l1VarM.r()) {
                    long jK = K(l1VarM);
                    this.M.getClass();
                    p0 p0Var2 = new p0();
                    p0Var2.a(l1VarM);
                    l1 l1Var = (l1) ((e) x1Var.f1883c).e(jK, l4);
                    if (l1Var == null || l1Var.r()) {
                        x1Var.b(l1VarM, p0Var2);
                    } else {
                        w1 w1Var = (w1) ((p.k) x1Var.f1882b).getOrDefault(l1Var, l4);
                        boolean z7 = (w1Var == null || (w1Var.f1873a & 1) == 0) ? z4 : true;
                        w1 w1Var2 = (w1) ((p.k) x1Var.f1882b).getOrDefault(l1VarM, l4);
                        boolean z8 = (w1Var2 == null || (w1Var2.f1873a & 1) == 0) ? false : true;
                        if (z7 && l1Var == l1VarM) {
                            x1Var.b(l1VarM, p0Var2);
                        } else {
                            p0 p0VarK = x1Var.k(l1Var, 4);
                            x1Var.b(l1VarM, p0Var2);
                            p0 p0VarK2 = x1Var.k(l1VarM, 8);
                            if (p0VarK == null) {
                                int iE2 = this.f576f.e();
                                for (int i8 = 0; i8 < iE2; i8++) {
                                    l1 l1VarM2 = M(this.f576f.d(i8));
                                    if (l1VarM2 != l1VarM && K(l1VarM2) == jK) {
                                        l0 l0Var = this.f590m;
                                        if (l0Var == null || !l0Var.f1708b) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(l1VarM2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(l1VarM);
                                            throw new IllegalStateException(x.e(this, sb));
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(l1VarM2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(l1VarM);
                                        throw new IllegalStateException(x.e(this, sb2));
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + l1Var + " cannot be found but it is necessary for " + l1VarM + C());
                            } else {
                                l1Var.q(false);
                                if (z7) {
                                    h(l1Var);
                                }
                                if (l1Var != l1VarM) {
                                    if (z8) {
                                        h(l1VarM);
                                    }
                                    l1Var.f1718h = l1VarM;
                                    h(l1Var);
                                    b1Var.m(l1Var);
                                    l1VarM.q(false);
                                    l1VarM.f1719i = l1Var;
                                }
                                if (this.M.a(l1Var, l1VarM, p0VarK, p0VarK2)) {
                                    W();
                                }
                            }
                        }
                    }
                }
                iE--;
                z4 = false;
                l4 = null;
            }
            for (int i9 = ((p.k) x1Var.f1882b).f4006e - 1; i9 >= 0; i9--) {
                l1 l1Var2 = (l1) ((p.k) x1Var.f1882b).h(i9);
                w1 w1Var3 = (w1) ((p.k) x1Var.f1882b).i(i9);
                int i10 = w1Var3.f1873a;
                int i11 = i10 & 3;
                k0 k0Var = this.A0;
                if (i11 == 3) {
                    RecyclerView recyclerView = k0Var.f1697a;
                    recyclerView.f592n.m0(l1Var2.f1711a, recyclerView.f570c);
                } else if ((i10 & 1) != 0) {
                    p0 p0Var3 = w1Var3.f1874b;
                    if (p0Var3 == null) {
                        RecyclerView recyclerView2 = k0Var.f1697a;
                        recyclerView2.f592n.m0(l1Var2.f1711a, recyclerView2.f570c);
                    } else {
                        k0Var.g(l1Var2, p0Var3, w1Var3.f1875c);
                    }
                } else if ((i10 & 14) == 14) {
                    k0Var.f(l1Var2, w1Var3.f1874b, w1Var3.f1875c);
                } else {
                    if ((i10 & 12) == 12) {
                        p0 p0Var4 = w1Var3.f1874b;
                        p0 p0Var5 = w1Var3.f1875c;
                        k0Var.getClass();
                        l1Var2.q(false);
                        RecyclerView recyclerView3 = k0Var.f1697a;
                        if (!recyclerView3.D) {
                            f1.k kVar = (f1.k) recyclerView3.M;
                            kVar.getClass();
                            int i12 = p0Var4.f1768a;
                            int i13 = p0Var5.f1768a;
                            if (i12 == i13 && p0Var4.f1769b == p0Var5.f1769b) {
                                kVar.c(l1Var2);
                            } else if (kVar.g(l1Var2, i12, p0Var4.f1769b, i13, p0Var5.f1769b)) {
                                recyclerView3.W();
                            }
                        } else if (recyclerView3.M.a(l1Var2, l1Var2, p0Var4, p0Var5)) {
                            recyclerView3.W();
                        }
                    } else {
                        if ((i10 & 4) != 0) {
                            p0Var = null;
                            k0Var.g(l1Var2, w1Var3.f1874b, null);
                        } else {
                            p0Var = null;
                            if ((i10 & 8) != 0) {
                                k0Var.f(l1Var2, w1Var3.f1874b, w1Var3.f1875c);
                            }
                        }
                        i7 = 0;
                    }
                    w1Var3.f1873a = i7;
                    w1Var3.f1874b = p0Var;
                    w1Var3.f1875c = p0Var;
                    w1.f1872d.b(w1Var3);
                }
                i7 = 0;
                p0Var = null;
                w1Var3.f1873a = i7;
                w1Var3.f1874b = p0Var;
                w1Var3.f1875c = p0Var;
                w1.f1872d.b(w1Var3);
            }
            view = null;
        } else {
            view = null;
        }
        this.f592n.l0(b1Var);
        h1Var.f1654b = h1Var.f1657e;
        this.D = false;
        this.E = false;
        h1Var.f1662j = false;
        h1Var.f1663k = false;
        this.f592n.f1835f = false;
        ArrayList arrayList2 = b1Var.f1574b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        u0 u0Var = this.f592n;
        if (u0Var.f1840k) {
            u0Var.f1839j = 0;
            u0Var.f1840k = false;
            b1Var.n();
        }
        this.f592n.g0(h1Var);
        U(true);
        l0(false);
        x1Var.d();
        int[] iArr = this.f599q0;
        int i14 = iArr[0];
        int i15 = iArr[1];
        G(iArr);
        if (iArr[0] != i14 || iArr[1] != i15) {
            x(0, 0);
        }
        if (this.f573d0 && this.f590m != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                j4 = h1Var.f1665m;
                if (j4 == -1) {
                    r12 = view;
                } else {
                    r12 = view;
                }
                if (r12 != 0) {
                    arrayList = this.f576f.f1597c;
                    view4 = r12.f1711a;
                    if (!arrayList.contains(view4)) {
                        if (this.f576f.e() > 0) {
                            i4 = h1Var.f1664l;
                            if (i4 == -1) {
                                i4 = 0;
                            }
                            iB = h1Var.b();
                            i5 = i4;
                            while (true) {
                                if (i5 < iB) {
                                    l1VarI2 = I(i5);
                                    if (l1VarI2 != null) {
                                        view3 = l1VarI2.f1711a;
                                        if (view3.hasFocusable()) {
                                            view = view3;
                                        } else {
                                            i5++;
                                        }
                                    }
                                }
                                for (iMin = Math.min(iB, i4) - 1; iMin >= 0; iMin--) {
                                    l1VarI = I(iMin);
                                    if (l1VarI == null) {
                                        break;
                                        break;
                                    }
                                    view2 = l1VarI.f1711a;
                                    if (view2.hasFocusable()) {
                                        view = view2;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (this.f576f.e() > 0) {
                        i4 = h1Var.f1664l;
                        if (i4 == -1) {
                            i4 = 0;
                        }
                        iB = h1Var.b();
                        i5 = i4;
                        while (true) {
                            if (i5 < iB) {
                                l1VarI2 = I(i5);
                                if (l1VarI2 != null) {
                                    view3 = l1VarI2.f1711a;
                                    if (view3.hasFocusable()) {
                                        view = view3;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                l1VarI = I(iMin);
                                if (l1VarI == null) {
                                    break;
                                    break;
                                }
                                view2 = l1VarI.f1711a;
                                if (view2.hasFocusable()) {
                                    view = view2;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f576f.e() > 0) {
                    i4 = h1Var.f1664l;
                    if (i4 == -1) {
                        i4 = 0;
                    }
                    iB = h1Var.b();
                    i5 = i4;
                    while (true) {
                        if (i5 < iB) {
                            l1VarI2 = I(i5);
                            if (l1VarI2 != null) {
                                view3 = l1VarI2.f1711a;
                                if (view3.hasFocusable()) {
                                    view = view3;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            l1VarI = I(iMin);
                            if (l1VarI == null) {
                                break;
                                break;
                            }
                            view2 = l1VarI.f1711a;
                            if (view2.hasFocusable()) {
                                view = view2;
                                break;
                            }
                        }
                    }
                }
                if (view != null) {
                    i6 = h1Var.f1666n;
                    if (i6 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else if (this.f576f.f1597c.contains(getFocusedChild())) {
                j4 = h1Var.f1665m;
                if (j4 == -1 && (z3 = this.f590m.f1708b) && z3) {
                    int iH = this.f576f.h();
                    r12 = view;
                    int i16 = 0;
                    while (i16 < iH) {
                        l1 l1VarM3 = M(this.f576f.g(i16));
                        if (l1VarM3 != null && !l1VarM3.k() && l1VarM3.f1715e == j4) {
                            if (!this.f576f.f1597c.contains(l1VarM3.f1711a)) {
                                r12 = l1VarM3;
                                break;
                            }
                            r12 = l1VarM3;
                        }
                        i16++;
                        r12 = r12;
                    }
                } else {
                    r12 = view;
                }
                if (r12 != 0) {
                    arrayList = this.f576f.f1597c;
                    view4 = r12.f1711a;
                    if (!arrayList.contains(view4) && view4.hasFocusable()) {
                        view = view4;
                    } else if (this.f576f.e() > 0) {
                        i4 = h1Var.f1664l;
                        if (i4 == -1) {
                            i4 = 0;
                        }
                        iB = h1Var.b();
                        i5 = i4;
                        while (true) {
                            if (i5 < iB) {
                                l1VarI2 = I(i5);
                                if (l1VarI2 != null) {
                                    view3 = l1VarI2.f1711a;
                                    if (view3.hasFocusable()) {
                                        view = view3;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                l1VarI = I(iMin);
                                if (l1VarI == null) {
                                    break;
                                }
                                view2 = l1VarI.f1711a;
                                if (view2.hasFocusable()) {
                                    view = view2;
                                    break;
                                }
                            }
                        }
                    }
                } else if (this.f576f.e() > 0) {
                    i4 = h1Var.f1664l;
                    if (i4 == -1) {
                        i4 = 0;
                    }
                    iB = h1Var.b();
                    i5 = i4;
                    while (true) {
                        if (i5 < iB) {
                            l1VarI2 = I(i5);
                            if (l1VarI2 != null) {
                                view3 = l1VarI2.f1711a;
                                if (view3.hasFocusable()) {
                                    view = view3;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            l1VarI = I(iMin);
                            if (l1VarI == null) {
                                break;
                                break;
                            }
                            view2 = l1VarI.f1711a;
                            if (view2.hasFocusable()) {
                                view = view2;
                                break;
                            }
                        }
                    }
                }
                if (view != null) {
                    i6 = h1Var.f1666n;
                    if (i6 != -1 && (viewFindViewById = view.findViewById(i6)) != null && viewFindViewById.isFocusable()) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            }
        }
        h1Var.f1665m = -1L;
        h1Var.f1664l = -1;
        h1Var.f1666n = -1;
    }

    @Override // android.view.View
    public final void scrollBy(int i4, int i5) {
        u0 u0Var = this.f592n;
        if (u0Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f612x) {
            return;
        }
        boolean zD = u0Var.d();
        boolean zE = this.f592n.e();
        if (zD || zE) {
            if (!zD) {
                i4 = 0;
            }
            if (!zE) {
                i5 = 0;
            }
            f0(i4, i5, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i4, int i5) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!P()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int iA = accessibilityEvent != null ? l0.b.a(accessibilityEvent) : 0;
            this.f616z |= iA != 0 ? iA : 0;
        }
    }

    public void setAccessibilityDelegateCompat(n1 n1Var) {
        this.f595o0 = n1Var;
        k0.w0.l(this, n1Var);
    }

    public void setAdapter(l0 l0Var) {
        setLayoutFrozen(false);
        l0 l0Var2 = this.f590m;
        d1 d1Var = this.f568b;
        if (l0Var2 != null) {
            l0Var2.f1707a.unregisterObserver(d1Var);
            this.f590m.getClass();
        }
        q0 q0Var = this.M;
        if (q0Var != null) {
            q0Var.e();
        }
        u0 u0Var = this.f592n;
        b1 b1Var = this.f570c;
        if (u0Var != null) {
            u0Var.k0(b1Var);
            this.f592n.l0(b1Var);
        }
        b1Var.f1573a.clear();
        b1Var.g();
        b bVar = this.f574e;
        bVar.l(bVar.f1564b);
        bVar.l(bVar.f1565c);
        bVar.f1568f = 0;
        l0 l0Var3 = this.f590m;
        this.f590m = l0Var;
        if (l0Var != null) {
            l0Var.f1707a.registerObserver(d1Var);
        }
        u0 u0Var2 = this.f592n;
        if (u0Var2 != null) {
            u0Var2.S();
        }
        l0 l0Var4 = this.f590m;
        b1Var.f1573a.clear();
        b1Var.g();
        b1Var.f(l0Var3, true);
        a1 a1VarC = b1Var.c();
        if (l0Var3 != null) {
            a1VarC.f1561b--;
        }
        if (a1VarC.f1561b == 0) {
            int i4 = 0;
            while (true) {
                SparseArray sparseArray = a1VarC.f1560a;
                if (i4 >= sparseArray.size()) {
                    break;
                }
                z0 z0Var = (z0) sparseArray.valueAt(i4);
                Iterator it = z0Var.f1919a.iterator();
                while (it.hasNext()) {
                    j.e(((l1) it.next()).f1711a);
                }
                z0Var.f1919a.clear();
                i4++;
            }
        }
        if (l0Var4 != null) {
            a1VarC.f1561b++;
        }
        b1Var.e();
        this.f581h0.f1658f = true;
        Y(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(n0 n0Var) {
        if (n0Var == this.f597p0) {
            return;
        }
        this.f597p0 = n0Var;
        setChildrenDrawingOrderEnabled(n0Var != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z3) {
        if (z3 != this.f580h) {
            this.L = null;
            this.J = null;
            this.K = null;
            this.I = null;
        }
        this.f580h = z3;
        super.setClipToPadding(z3);
        if (this.f606u) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(o0 o0Var) {
        o0Var.getClass();
        this.H = o0Var;
        this.L = null;
        this.J = null;
        this.K = null;
        this.I = null;
    }

    public void setHasFixedSize(boolean z3) {
        this.f604t = z3;
    }

    public void setItemAnimator(q0 q0Var) {
        q0 q0Var2 = this.M;
        if (q0Var2 != null) {
            q0Var2.e();
            this.M.f1783a = null;
        }
        this.M = q0Var;
        if (q0Var != null) {
            q0Var.f1783a = this.f591m0;
        }
    }

    public void setItemViewCacheSize(int i4) {
        b1 b1Var = this.f570c;
        b1Var.f1577e = i4;
        b1Var.n();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z3) {
        suppressLayout(z3);
    }

    public void setLayoutManager(u0 u0Var) {
        k0 k0Var;
        e0 e0Var;
        if (u0Var == this.f592n) {
            return;
        }
        setScrollState(0);
        k1 k1Var = this.f575e0;
        k1Var.f1704i.removeCallbacks(k1Var);
        k1Var.f1700e.abortAnimation();
        u0 u0Var2 = this.f592n;
        if (u0Var2 != null && (e0Var = u0Var2.f1834e) != null) {
            e0Var.i();
        }
        u0 u0Var3 = this.f592n;
        b1 b1Var = this.f570c;
        if (u0Var3 != null) {
            q0 q0Var = this.M;
            if (q0Var != null) {
                q0Var.e();
            }
            this.f592n.k0(b1Var);
            this.f592n.l0(b1Var);
            b1Var.f1573a.clear();
            b1Var.g();
            if (this.f602s) {
                u0 u0Var4 = this.f592n;
                u0Var4.f1836g = false;
                u0Var4.U(this);
            }
            this.f592n.x0(null);
            this.f592n = null;
        } else {
            b1Var.f1573a.clear();
            b1Var.g();
        }
        f1.d dVar = this.f576f;
        dVar.f1596b.g();
        ArrayList arrayList = dVar.f1597c;
        int size = arrayList.size() - 1;
        while (true) {
            k0Var = dVar.f1595a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            k0Var.getClass();
            l1 l1VarM = M(view);
            if (l1VarM != null) {
                int i4 = l1VarM.f1726p;
                RecyclerView recyclerView = k0Var.f1697a;
                if (recyclerView.P()) {
                    l1VarM.f1727q = i4;
                    recyclerView.f609v0.add(l1VarM);
                } else {
                    WeakHashMap weakHashMap = k0.w0.f3122a;
                    f0.s(l1VarM.f1711a, i4);
                }
                l1VarM.f1726p = 0;
            }
            arrayList.remove(size);
            size--;
        }
        RecyclerView recyclerView2 = k0Var.f1697a;
        int childCount = recyclerView2.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = recyclerView2.getChildAt(i5);
            recyclerView2.r(childAt);
            childAt.clearAnimation();
        }
        recyclerView2.removeAllViews();
        this.f592n = u0Var;
        if (u0Var != null) {
            if (u0Var.f1831b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(u0Var);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(x.e(u0Var.f1831b, sb));
            }
            u0Var.x0(this);
            if (this.f602s) {
                u0 u0Var5 = this.f592n;
                u0Var5.f1836g = true;
                u0Var5.T(this);
            }
        }
        b1Var.n();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z3) {
        p scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f3091d) {
            WeakHashMap weakHashMap = k0.w0.f3122a;
            k0.l0.z(scrollingChildHelper.f3090c);
        }
        scrollingChildHelper.f3091d = z3;
    }

    public void setOnFlingListener(w0 w0Var) {
        this.V = w0Var;
    }

    @Deprecated
    public void setOnScrollListener(y0 y0Var) {
        this.f583i0 = y0Var;
    }

    public void setPreserveFocusAfterLayout(boolean z3) {
        this.f573d0 = z3;
    }

    public void setRecycledViewPool(a1 a1Var) {
        b1 b1Var = this.f570c;
        RecyclerView recyclerView = b1Var.f1580h;
        b1Var.f(recyclerView.f590m, false);
        a1 a1Var2 = b1Var.f1579g;
        if (a1Var2 != null) {
            a1Var2.f1561b--;
        }
        b1Var.f1579g = a1Var;
        if (a1Var != null && recyclerView.getAdapter() != null) {
            b1Var.f1579g.f1561b++;
        }
        b1Var.e();
    }

    @Deprecated
    public void setRecyclerListener(c1 c1Var) {
    }

    public void setScrollState(int i4) {
        e0 e0Var;
        if (i4 == this.N) {
            return;
        }
        if (C0) {
            Log.d("RecyclerView", "setting scroll state to " + i4 + " from " + this.N, new Exception());
        }
        this.N = i4;
        if (i4 != 2) {
            k1 k1Var = this.f575e0;
            k1Var.f1704i.removeCallbacks(k1Var);
            k1Var.f1700e.abortAnimation();
            u0 u0Var = this.f592n;
            if (u0Var != null && (e0Var = u0Var.f1834e) != null) {
                e0Var.i();
            }
        }
        u0 u0Var2 = this.f592n;
        if (u0Var2 != null) {
            u0Var2.j0(i4);
        }
        y0 y0Var = this.f583i0;
        if (y0Var != null) {
            y0Var.a(this, i4);
        }
        ArrayList arrayList = this.f585j0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((y0) this.f585j0.get(size)).a(this, i4);
            }
        }
    }

    public void setScrollingTouchSlop(int i4) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i4 != 0) {
            if (i4 == 1) {
                this.U = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i4 + "; using default value");
        }
        this.U = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(j1 j1Var) {
        this.f570c.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i4) {
        return getScrollingChildHelper().h(i4, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z3) {
        e0 e0Var;
        if (z3 != this.f612x) {
            k("Do not suppressLayout in layout or scroll");
            if (!z3) {
                this.f612x = false;
                if (this.f610w && this.f592n != null && this.f590m != null) {
                    requestLayout();
                }
                this.f610w = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f612x = true;
            this.f614y = true;
            setScrollState(0);
            k1 k1Var = this.f575e0;
            k1Var.f1704i.removeCallbacks(k1Var);
            k1Var.f1700e.abortAnimation();
            u0 u0Var = this.f592n;
            if (u0Var == null || (e0Var = u0Var.f1834e) == null) {
                return;
            }
            e0Var.i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    public final void t() {
        View viewE;
        int iJ;
        w1 w1Var;
        h1 h1Var = this.f581h0;
        h1Var.a(1);
        D(h1Var);
        h1Var.f1661i = false;
        k0();
        x1 x1Var = this.f578g;
        x1Var.d();
        T();
        X();
        View focusedChild = (this.f573d0 && hasFocus() && this.f590m != null) ? getFocusedChild() : null;
        l1 l1VarL = (focusedChild == null || (viewE = E(focusedChild)) == null) ? null : L(viewE);
        if (l1VarL == null) {
            h1Var.f1665m = -1L;
            h1Var.f1664l = -1;
            h1Var.f1666n = -1;
        } else {
            h1Var.f1665m = this.f590m.f1708b ? l1VarL.f1715e : -1L;
            if (this.D) {
                iJ = -1;
            } else if (l1VarL.k()) {
                iJ = l1VarL.f1714d;
            } else {
                RecyclerView recyclerView = l1VarL.f1728r;
                if (recyclerView == null) {
                    iJ = -1;
                } else {
                    iJ = recyclerView.J(l1VarL);
                }
            }
            h1Var.f1664l = iJ;
            View focusedChild2 = l1VarL.f1711a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            h1Var.f1666n = id;
        }
        h1Var.f1660h = h1Var.f1662j && this.f589l0;
        this.f589l0 = false;
        this.f587k0 = false;
        h1Var.f1659g = h1Var.f1663k;
        h1Var.f1657e = this.f590m.a();
        G(this.f599q0);
        if (h1Var.f1662j) {
            int iE = this.f576f.e();
            for (int i4 = 0; i4 < iE; i4++) {
                l1 l1VarM = M(this.f576f.d(i4));
                if (!l1VarM.r() && (!l1VarM.i() || this.f590m.f1708b)) {
                    q0 q0Var = this.M;
                    q0.b(l1VarM);
                    l1VarM.e();
                    q0Var.getClass();
                    p0 p0Var = new p0();
                    p0Var.a(l1VarM);
                    x1Var.c(l1VarM, p0Var);
                    if (h1Var.f1660h && l1VarM.n() && !l1VarM.k() && !l1VarM.r() && !l1VarM.i()) {
                        ((e) x1Var.f1883c).f(K(l1VarM), l1VarM);
                    }
                }
            }
        }
        if (h1Var.f1663k) {
            int iH = this.f576f.h();
            for (int i5 = 0; i5 < iH; i5++) {
                l1 l1VarM2 = M(this.f576f.g(i5));
                if (B0 && l1VarM2.f1713c == -1 && !l1VarM2.k()) {
                    throw new IllegalStateException(x.e(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
                }
                if (!l1VarM2.r() && l1VarM2.f1714d == -1) {
                    l1VarM2.f1714d = l1VarM2.f1713c;
                }
            }
            boolean z3 = h1Var.f1658f;
            h1Var.f1658f = false;
            this.f592n.f0(this.f570c, h1Var);
            h1Var.f1658f = z3;
            for (int i6 = 0; i6 < this.f576f.e(); i6++) {
                l1 l1VarM3 = M(this.f576f.d(i6));
                if (!l1VarM3.r() && ((w1Var = (w1) ((p.k) x1Var.f1882b).getOrDefault(l1VarM3, null)) == null || (w1Var.f1873a & 4) == 0)) {
                    q0.b(l1VarM3);
                    boolean zF = l1VarM3.f(JarConfig.DEFAULT_BUFFER_SIZE);
                    q0 q0Var2 = this.M;
                    l1VarM3.e();
                    q0Var2.getClass();
                    p0 p0Var2 = new p0();
                    p0Var2.a(l1VarM3);
                    if (zF) {
                        Z(l1VarM3, p0Var2);
                    } else {
                        w1 w1VarA = (w1) ((p.k) x1Var.f1882b).getOrDefault(l1VarM3, null);
                        if (w1VarA == null) {
                            w1VarA = w1.a();
                            ((p.k) x1Var.f1882b).put(l1VarM3, w1VarA);
                        }
                        w1VarA.f1873a |= 2;
                        w1VarA.f1874b = p0Var2;
                    }
                }
            }
            m();
        } else {
            m();
        }
        U(true);
        l0(false);
        h1Var.f1656d = 2;
    }

    public final void u() {
        k0();
        T();
        h1 h1Var = this.f581h0;
        h1Var.a(6);
        this.f574e.c();
        h1Var.f1657e = this.f590m.a();
        h1Var.f1655c = 0;
        if (this.f572d != null) {
            l0 l0Var = this.f590m;
            int iA = h.a(l0Var.f1709c);
            if (iA == 1 ? l0Var.a() > 0 : iA != 2) {
                Parcelable parcelable = this.f572d.f1623e;
                if (parcelable != null) {
                    this.f592n.h0(parcelable);
                }
                this.f572d = null;
            }
        }
        h1Var.f1659g = false;
        this.f592n.f0(this.f570c, h1Var);
        h1Var.f1658f = false;
        h1Var.f1662j = h1Var.f1662j && this.M != null;
        h1Var.f1656d = 4;
        U(true);
        l0(false);
    }

    public final boolean v(int i4, int i5, int[] iArr, int[] iArr2, int i6) {
        return getScrollingChildHelper().c(i4, i5, iArr, iArr2, i6);
    }

    public final void w(int i4, int i5, int i6, int i7, int[] iArr, int i8, int[] iArr2) {
        getScrollingChildHelper().e(i4, i5, i6, i7, iArr, i8, iArr2);
    }

    public final void x(int i4, int i5) {
        this.G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i4, scrollY - i5);
        y0 y0Var = this.f583i0;
        if (y0Var != null) {
            y0Var.b(this, i4, i5);
        }
        ArrayList arrayList = this.f585j0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((y0) this.f585j0.get(size)).b(this, i4, i5);
            }
        }
        this.G--;
    }

    public final void y() {
        if (this.L != null) {
            return;
        }
        ((i1) this.H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.L = edgeEffect;
        if (this.f580h) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void z() {
        if (this.I != null) {
            return;
        }
        ((i1) this.H).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.I = edgeEffect;
        if (this.f580h) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x03e3  */
    public RecyclerView(Context context, AttributeSet attributeSet, int i4) {
        float fA;
        int i5;
        char c4;
        boolean z3;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, i4);
        this.f568b = new d1(this);
        this.f570c = new b1(this);
        this.f578g = new x1(0);
        this.f582i = new j0(this, 0);
        this.f584j = new Rect();
        this.f586k = new Rect();
        this.f588l = new RectF();
        this.f594o = new ArrayList();
        this.f596p = new ArrayList();
        this.f598q = new ArrayList();
        this.f608v = 0;
        this.D = false;
        this.E = false;
        this.F = 0;
        this.G = 0;
        this.H = K0;
        f1.k kVar = new f1.k();
        kVar.f1783a = null;
        kVar.f1784b = new ArrayList();
        kVar.f1785c = 120L;
        kVar.f1786d = 120L;
        kVar.f1787e = 250L;
        kVar.f1788f = 250L;
        int i6 = 1;
        kVar.f1685g = true;
        kVar.f1686h = new ArrayList();
        kVar.f1687i = new ArrayList();
        kVar.f1688j = new ArrayList();
        kVar.f1689k = new ArrayList();
        kVar.f1690l = new ArrayList();
        kVar.f1691m = new ArrayList();
        kVar.f1692n = new ArrayList();
        kVar.f1693o = new ArrayList();
        kVar.f1694p = new ArrayList();
        kVar.f1695q = new ArrayList();
        kVar.f1696r = new ArrayList();
        this.M = kVar;
        this.N = 0;
        this.O = -1;
        this.f569b0 = Float.MIN_VALUE;
        this.f571c0 = Float.MIN_VALUE;
        this.f573d0 = true;
        this.f575e0 = new k1(this);
        this.f579g0 = H0 ? new q() : null;
        h1 h1Var = new h1();
        h1Var.f1653a = -1;
        h1Var.f1654b = 0;
        h1Var.f1655c = 0;
        h1Var.f1656d = 1;
        h1Var.f1657e = 0;
        h1Var.f1658f = false;
        h1Var.f1659g = false;
        h1Var.f1660h = false;
        h1Var.f1661i = false;
        h1Var.f1662j = false;
        h1Var.f1663k = false;
        this.f581h0 = h1Var;
        this.f587k0 = false;
        this.f589l0 = false;
        k0 k0Var = new k0(this);
        this.f591m0 = k0Var;
        this.f593n0 = false;
        this.f599q0 = new int[2];
        this.f603s0 = new int[2];
        this.f605t0 = new int[2];
        this.f607u0 = new int[2];
        this.f609v0 = new ArrayList();
        this.f611w0 = new j0(this, i6);
        this.f615y0 = 0;
        this.f617z0 = 0;
        this.A0 = new k0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.U = viewConfiguration.getScaledTouchSlop();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            Method method = k0.z0.f3138a;
            fA = k0.x0.a(viewConfiguration);
        } else {
            fA = k0.z0.a(viewConfiguration, context);
        }
        this.f569b0 = fA;
        this.f571c0 = i7 >= 26 ? k0.x0.b(viewConfiguration) : k0.z0.a(viewConfiguration, context);
        this.W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f567a0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f566a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.M.f1783a = k0Var;
        this.f574e = new b(new k0(this));
        this.f576f = new f1.d(new k0(this));
        WeakHashMap weakHashMap = k0.w0.f3122a;
        if ((i7 < 26 || k0.n0.c(this) == 0) && i7 >= 26) {
            k0.n0.m(this, 8);
        }
        if (f0.c(this) == 0) {
            f0.s(this, 1);
        }
        this.B = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new n1(this));
        int[] iArr = e1.a.f1348a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i4, 0);
        k0.w0.k(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i4);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f580h = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException(x.e(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
            }
            Resources resources = getContext().getResources();
            i5 = 4;
            c4 = 2;
            new f1.p(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(top.niunaijun.blackbox.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(top.niunaijun.blackbox.R.dimen.fastscroll_margin));
        } else {
            i5 = 4;
            c4 = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (strTrim.isEmpty()) {
                z3 = true;
            } else {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(strTrim, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(u0.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(I0);
                        Object[] objArr2 = new Object[i5];
                        objArr2[0] = context;
                        z3 = true;
                        try {
                            objArr2[1] = attributeSet;
                            objArr2[c4] = Integer.valueOf(i4);
                            objArr2[3] = 0;
                            objArr = objArr2;
                        } catch (NoSuchMethodException e4) {
                            e = e4;
                            NoSuchMethodException noSuchMethodException = e;
                            try {
                                constructor = clsAsSubclass.getConstructor(new Class[0]);
                                objArr = null;
                            } catch (NoSuchMethodException e5) {
                                e5.initCause(noSuchMethodException);
                                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strTrim, e5);
                            }
                        }
                    } catch (NoSuchMethodException e6) {
                        e = e6;
                        z3 = true;
                    }
                    constructor.setAccessible(z3);
                    setLayoutManager((u0) constructor.newInstance(objArr));
                } catch (ClassCastException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strTrim, e7);
                } catch (ClassNotFoundException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strTrim, e8);
                } catch (IllegalAccessException e9) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strTrim, e9);
                } catch (InstantiationException e10) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e10);
                } catch (InvocationTargetException e11) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strTrim, e11);
                }
            }
        } else {
            z3 = true;
        }
        int[] iArr2 = D0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i4, 0);
        k0.w0.k(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i4);
        boolean z4 = typedArrayObtainStyledAttributes2.getBoolean(0, z3);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z4);
        setTag(top.niunaijun.blackbox.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        u0 u0Var = this.f592n;
        if (u0Var != null) {
            return u0Var.t(layoutParams);
        }
        throw new IllegalStateException(x.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
