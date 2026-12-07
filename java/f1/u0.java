package f1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.core.system.JarConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f1830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f1831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1 f1832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x1 f1833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0 f1834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f1838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1842m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1843n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1844o;

    public u0() {
        s0 s0Var = new s0(this, 0);
        s0 s0Var2 = new s0(this, 1);
        this.f1832c = new x1(s0Var);
        this.f1833d = new x1(s0Var2);
        this.f1835f = false;
        this.f1836g = false;
        this.f1837h = true;
        this.f1838i = true;
    }

    public static int A(View view) {
        return view.getLeft() - ((v0) view.getLayoutParams()).f1867b.left;
    }

    public static int B(View view) {
        return view.getRight() + ((v0) view.getLayoutParams()).f1867b.right;
    }

    public static int C(View view) {
        return view.getTop() - ((v0) view.getLayoutParams()).f1867b.top;
    }

    public static int J(View view) {
        return ((v0) view.getLayoutParams()).f1866a.d();
    }

    public static t0 K(Context context, AttributeSet attributeSet, int i4, int i5) {
        t0 t0Var = new t0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e1.a.f1348a, i4, i5);
        t0Var.f1819a = typedArrayObtainStyledAttributes.getInt(0, 1);
        t0Var.f1820b = typedArrayObtainStyledAttributes.getInt(10, 1);
        t0Var.f1821c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        t0Var.f1822d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return t0Var;
    }

    public static boolean O(int i4, int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        if (i6 > 0 && i4 != i6) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i4;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i4;
        }
        return true;
    }

    public static void P(View view, int i4, int i5, int i6, int i7) {
        v0 v0Var = (v0) view.getLayoutParams();
        Rect rect = v0Var.f1867b;
        view.layout(i4 + rect.left + ((ViewGroup.MarginLayoutParams) v0Var).leftMargin, i5 + rect.top + ((ViewGroup.MarginLayoutParams) v0Var).topMargin, (i6 - rect.right) - ((ViewGroup.MarginLayoutParams) v0Var).rightMargin, (i7 - rect.bottom) - ((ViewGroup.MarginLayoutParams) v0Var).bottomMargin);
    }

    public static int g(int i4, int i5, int i6) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i5, i6) : size;
        }
        return Math.min(size, Math.max(i5, i6));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int w(int i4, int i5, int i6, int i7, boolean z3) {
        int iMax = Math.max(0, i4 - i6);
        if (z3) {
            if (i7 >= 0) {
                i5 = 1073741824;
            } else if (i7 != -1 || (i5 != Integer.MIN_VALUE && (i5 == 0 || i5 != 1073741824))) {
                i5 = 0;
                i7 = 0;
            } else {
                i7 = iMax;
            }
        } else if (i7 >= 0) {
            i5 = 1073741824;
        } else if (i7 == -1) {
            i7 = iMax;
        } else if (i7 != -2) {
            i5 = 0;
            i7 = 0;
        } else if (i5 == Integer.MIN_VALUE || i5 == 1073741824) {
            i7 = iMax;
            i5 = Integer.MIN_VALUE;
        } else {
            i7 = iMax;
            i5 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i7, i5);
    }

    public static int y(View view) {
        return view.getBottom() + ((v0) view.getLayoutParams()).f1867b.bottom;
    }

    public final boolean A0(View view, int i4, int i5, v0 v0Var) {
        return (this.f1837h && O(view.getMeasuredWidth(), i4, ((ViewGroup.MarginLayoutParams) v0Var).width) && O(view.getMeasuredHeight(), i5, ((ViewGroup.MarginLayoutParams) v0Var).height)) ? false : true;
    }

    public abstract void B0(RecyclerView recyclerView, int i4);

    public final void C0(e0 e0Var) {
        e0 e0Var2 = this.f1834e;
        if (e0Var2 != null && e0Var != e0Var2 && e0Var2.f1611e) {
            e0Var2.i();
        }
        this.f1834e = e0Var;
        RecyclerView recyclerView = this.f1831b;
        k1 k1Var = recyclerView.f575e0;
        k1Var.f1704i.removeCallbacks(k1Var);
        k1Var.f1700e.abortAnimation();
        if (e0Var.f1614h) {
            Log.w("RecyclerView", "An instance of " + e0Var.getClass().getSimpleName() + " was started more than once. Each instance of" + e0Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        e0Var.f1608b = recyclerView;
        e0Var.f1609c = this;
        int i4 = e0Var.f1607a;
        if (i4 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f581h0.f1653a = i4;
        e0Var.f1611e = true;
        e0Var.f1610d = true;
        e0Var.f1612f = recyclerView.f592n.q(i4);
        e0Var.f1608b.f575e0.b();
        e0Var.f1614h = true;
    }

    public final int D() {
        RecyclerView recyclerView = this.f1831b;
        l0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public boolean D0() {
        return false;
    }

    public final int E() {
        RecyclerView recyclerView = this.f1831b;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        return k0.g0.d(recyclerView);
    }

    public final int F() {
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int G() {
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int H() {
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int I() {
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int L(b1 b1Var, h1 h1Var) {
        return -1;
    }

    public final void M(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((v0) view.getLayoutParams()).f1867b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f1831b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f1831b.f588l;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public boolean N() {
        return false;
    }

    public void Q(int i4) {
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView != null) {
            int iE = recyclerView.f576f.e();
            for (int i5 = 0; i5 < iE; i5++) {
                recyclerView.f576f.d(i5).offsetLeftAndRight(i4);
            }
        }
    }

    public void R(int i4) {
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView != null) {
            int iE = recyclerView.f576f.e();
            for (int i5 = 0; i5 < iE; i5++) {
                recyclerView.f576f.d(i5).offsetTopAndBottom(i4);
            }
        }
    }

    public void S() {
    }

    public void T(RecyclerView recyclerView) {
    }

    public abstract void U(RecyclerView recyclerView);

    public abstract View V(View view, int i4, b1 b1Var, h1 h1Var);

    public void W(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f1831b;
        b1 b1Var = recyclerView.f570c;
        h1 h1Var = recyclerView.f581h0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z3 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f1831b.canScrollVertically(-1) && !this.f1831b.canScrollHorizontally(-1) && !this.f1831b.canScrollHorizontally(1)) {
            z3 = false;
        }
        accessibilityEvent.setScrollable(z3);
        l0 l0Var = this.f1831b.f590m;
        if (l0Var != null) {
            accessibilityEvent.setItemCount(l0Var.a());
        }
    }

    public void X(b1 b1Var, h1 h1Var, l0.q qVar) {
        boolean zCanScrollVertically = this.f1831b.canScrollVertically(-1);
        AccessibilityNodeInfo accessibilityNodeInfo = qVar.f3470a;
        if (zCanScrollVertically || this.f1831b.canScrollHorizontally(-1)) {
            qVar.a(JarConfig.DEFAULT_BUFFER_SIZE);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (this.f1831b.canScrollVertically(1) || this.f1831b.canScrollHorizontally(1)) {
            qVar.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(L(b1Var, h1Var), x(b1Var, h1Var), false, 0));
    }

    public final void Y(View view, l0.q qVar) {
        l1 l1VarM = RecyclerView.M(view);
        if (l1VarM == null || l1VarM.k() || this.f1830a.f1597c.contains(l1VarM.f1711a)) {
            return;
        }
        RecyclerView recyclerView = this.f1831b;
        Z(recyclerView.f570c, recyclerView.f581h0, view, qVar);
    }

    public void Z(b1 b1Var, h1 h1Var, View view, l0.q qVar) {
    }

    public void a0(int i4, int i5) {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    public final void b(View view, int i4, boolean z3) {
        int iB;
        l1 l1VarM = RecyclerView.M(view);
        if (z3 || l1VarM.k()) {
            this.f1831b.f578g.a(l1VarM);
        } else {
            this.f1831b.f578g.l(l1VarM);
        }
        v0 v0Var = (v0) view.getLayoutParams();
        if (l1VarM.s() || l1VarM.l()) {
            if (l1VarM.l()) {
                l1VarM.f1724n.m(l1VarM);
            } else {
                l1VarM.f1720j &= -33;
            }
            this.f1830a.b(view, i4, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.f1831b) {
                d dVar = this.f1830a;
                int iIndexOfChild = dVar.f1595a.f1697a.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    iB = -1;
                } else {
                    c cVar = dVar.f1596b;
                    if (cVar.d(iIndexOfChild)) {
                        iB = -1;
                    } else {
                        iB = iIndexOfChild - cVar.b(iIndexOfChild);
                    }
                }
                if (i4 == -1) {
                    i4 = this.f1830a.e();
                }
                if (iB == -1) {
                    StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                    sb.append(this.f1831b.indexOfChild(view));
                    throw new IllegalStateException(androidx.lifecycle.x.e(this.f1831b, sb));
                }
                if (iB != i4) {
                    u0 u0Var = this.f1831b.f592n;
                    View viewU = u0Var.u(iB);
                    if (viewU == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + u0Var.f1831b.toString());
                    }
                    u0Var.u(iB);
                    u0Var.f1830a.c(iB);
                    v0 v0Var2 = (v0) viewU.getLayoutParams();
                    l1 l1VarM2 = RecyclerView.M(viewU);
                    if (l1VarM2.k()) {
                        u0Var.f1831b.f578g.a(l1VarM2);
                    } else {
                        u0Var.f1831b.f578g.l(l1VarM2);
                    }
                    u0Var.f1830a.b(viewU, i4, v0Var2, l1VarM2.k());
                }
            } else {
                this.f1830a.a(view, i4, false);
                v0Var.f1868c = true;
                e0 e0Var = this.f1834e;
                if (e0Var != null && e0Var.f1611e) {
                    e0Var.f1608b.getClass();
                    l1 l1VarM3 = RecyclerView.M(view);
                    if ((l1VarM3 != null ? l1VarM3.d() : -1) == e0Var.f1607a) {
                        e0Var.f1612f = view;
                        if (RecyclerView.C0) {
                            Log.d("RecyclerView", "smooth scroll target view has been attached");
                        }
                    }
                }
            }
        }
        if (v0Var.f1869d) {
            if (RecyclerView.C0) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + v0Var.f1866a);
            }
            l1VarM.f1711a.invalidate();
            v0Var.f1869d = false;
        }
    }

    public void b0() {
    }

    public void c(String str) {
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView != null) {
            recyclerView.k(str);
        }
    }

    public void c0(int i4, int i5) {
    }

    public abstract boolean d();

    public void d0(int i4, int i5) {
    }

    public abstract boolean e();

    public void e0(int i4, int i5) {
    }

    public boolean f(v0 v0Var) {
        return v0Var != null;
    }

    public abstract void f0(b1 b1Var, h1 h1Var);

    public abstract void g0(h1 h1Var);

    public void h(int i4, int i5, h1 h1Var, q qVar) {
    }

    public void h0(Parcelable parcelable) {
    }

    public void i(int i4, q qVar) {
    }

    public Parcelable i0() {
        return null;
    }

    public abstract int j(h1 h1Var);

    public void j0(int i4) {
    }

    public abstract int k(h1 h1Var);

    public final void k0(b1 b1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.M(u(iV)).r()) {
                View viewU = u(iV);
                n0(iV);
                b1Var.i(viewU);
            }
        }
    }

    public abstract int l(h1 h1Var);

    public final void l0(b1 b1Var) {
        ArrayList arrayList;
        int size = b1Var.f1573a.size();
        int i4 = size - 1;
        while (true) {
            arrayList = b1Var.f1573a;
            if (i4 < 0) {
                break;
            }
            View view = ((l1) arrayList.get(i4)).f1711a;
            l1 l1VarM = RecyclerView.M(view);
            if (!l1VarM.r()) {
                l1VarM.q(false);
                if (l1VarM.m()) {
                    this.f1831b.removeDetachedView(view, false);
                }
                q0 q0Var = this.f1831b.M;
                if (q0Var != null) {
                    q0Var.d(l1VarM);
                }
                l1VarM.q(true);
                l1 l1VarM2 = RecyclerView.M(view);
                l1VarM2.f1724n = null;
                l1VarM2.f1725o = false;
                l1VarM2.f1720j &= -33;
                b1Var.j(l1VarM2);
            }
            i4--;
        }
        arrayList.clear();
        ArrayList arrayList2 = b1Var.f1574b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f1831b.invalidate();
        }
    }

    public abstract int m(h1 h1Var);

    public final void m0(View view, b1 b1Var) {
        d dVar = this.f1830a;
        k0 k0Var = dVar.f1595a;
        int i4 = dVar.f1598d;
        if (i4 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i4 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            dVar.f1598d = 1;
            dVar.f1599e = view;
            int iIndexOfChild = k0Var.f1697a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (dVar.f1596b.f(iIndexOfChild)) {
                    dVar.k(view);
                }
                k0Var.h(iIndexOfChild);
            }
            dVar.f1598d = 0;
            dVar.f1599e = null;
            b1Var.i(view);
        } catch (Throwable th) {
            dVar.f1598d = 0;
            dVar.f1599e = null;
            throw th;
        }
    }

    public abstract int n(h1 h1Var);

    public final void n0(int i4) {
        if (u(i4) != null) {
            d dVar = this.f1830a;
            k0 k0Var = dVar.f1595a;
            int i5 = dVar.f1598d;
            if (i5 == 1) {
                throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
            }
            if (i5 == 2) {
                throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
            }
            try {
                int iF = dVar.f(i4);
                View childAt = k0Var.f1697a.getChildAt(iF);
                if (childAt != null) {
                    dVar.f1598d = 1;
                    dVar.f1599e = childAt;
                    if (dVar.f1596b.f(iF)) {
                        dVar.k(childAt);
                    }
                    k0Var.h(iF);
                }
            } finally {
                dVar.f1598d = 0;
                dVar.f1599e = null;
            }
        }
    }

    public abstract int o(h1 h1Var);

    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    public boolean o0(RecyclerView recyclerView, View view, Rect rect, boolean z3, boolean z4) {
        int iG = G();
        int I = I();
        int iH = this.f1843n - H();
        int iF = this.f1844o - F();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top2 = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top2;
        int i4 = left - iG;
        int iMin = Math.min(0, i4);
        int i5 = top2 - I;
        int iMin2 = Math.min(0, i5);
        int i6 = iWidth - iH;
        int iMax = Math.max(0, i6);
        int iMax2 = Math.max(0, iHeight - iF);
        if (E() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i4, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i6);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i5, iMax2);
        }
        if (z4) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iG2 = G();
                int I2 = I();
                int iH2 = this.f1843n - H();
                int iF2 = this.f1844o - F();
                Rect rect2 = this.f1831b.f584j;
                z(focusedChild, rect2);
                if (rect2.left - iMax < iH2 && rect2.right - iMax > iG2 && rect2.top - iMin2 < iF2 && rect2.bottom - iMin2 > I2) {
                    if (iMax == 0) {
                    }
                    if (z3) {
                        recyclerView.scrollBy(iMax, iMin2);
                    } else {
                        recyclerView.j0(iMax, iMin2, false);
                    }
                    return true;
                }
            }
        } else if (iMax == 0 || iMin2 != 0) {
            if (z3) {
                recyclerView.scrollBy(iMax, iMin2);
            } else {
                recyclerView.j0(iMax, iMin2, false);
            }
            return true;
        }
        return false;
    }

    public final void p(b1 b1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            l1 l1VarM = RecyclerView.M(viewU);
            if (l1VarM.r()) {
                if (RecyclerView.C0) {
                    Log.d("RecyclerView", "ignoring view " + l1VarM);
                }
            } else if (!l1VarM.i() || l1VarM.k() || this.f1831b.f590m.f1708b) {
                u(iV);
                this.f1830a.c(iV);
                b1Var.k(viewU);
                this.f1831b.f578g.l(l1VarM);
            } else {
                n0(iV);
                b1Var.j(l1VarM);
            }
        }
    }

    public final void p0() {
        RecyclerView recyclerView = this.f1831b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public View q(int i4) {
        int iV = v();
        for (int i5 = 0; i5 < iV; i5++) {
            View viewU = u(i5);
            l1 l1VarM = RecyclerView.M(viewU);
            if (l1VarM != null && l1VarM.d() == i4 && !l1VarM.r() && (this.f1831b.f581h0.f1659g || !l1VarM.k())) {
                return viewU;
            }
        }
        return null;
    }

    public abstract int q0(int i4, b1 b1Var, h1 h1Var);

    public abstract v0 r();

    public abstract void r0(int i4);

    public v0 s(Context context, AttributeSet attributeSet) {
        return new v0(context, attributeSet);
    }

    public abstract int s0(int i4, b1 b1Var, h1 h1Var);

    public v0 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof v0) {
            return new v0((v0) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new v0((ViewGroup.MarginLayoutParams) layoutParams) : new v0(layoutParams);
    }

    public final void t0(RecyclerView recyclerView) {
        u0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final View u(int i4) {
        d dVar = this.f1830a;
        if (dVar != null) {
            return dVar.d(i4);
        }
        return null;
    }

    public final void u0(int i4, int i5) {
        this.f1843n = View.MeasureSpec.getSize(i4);
        int mode = View.MeasureSpec.getMode(i4);
        this.f1841l = mode;
        if (mode == 0 && !RecyclerView.F0) {
            this.f1843n = 0;
        }
        this.f1844o = View.MeasureSpec.getSize(i5);
        int mode2 = View.MeasureSpec.getMode(i5);
        this.f1842m = mode2;
        if (mode2 != 0 || RecyclerView.F0) {
            return;
        }
        this.f1844o = 0;
    }

    public final int v() {
        d dVar = this.f1830a;
        if (dVar != null) {
            return dVar.e();
        }
        return 0;
    }

    public void v0(Rect rect, int i4, int i5) {
        int iH = H() + G() + rect.width();
        int iF = F() + I() + rect.height();
        RecyclerView recyclerView = this.f1831b;
        WeakHashMap weakHashMap = k0.w0.f3122a;
        this.f1831b.setMeasuredDimension(g(i4, iH, k0.f0.e(recyclerView)), g(i5, iF, k0.f0.d(this.f1831b)));
    }

    public final void w0(int i4, int i5) {
        int iV = v();
        if (iV == 0) {
            this.f1831b.q(i4, i5);
            return;
        }
        int i6 = Integer.MIN_VALUE;
        int i7 = Integer.MAX_VALUE;
        int i8 = Integer.MIN_VALUE;
        int i9 = Integer.MAX_VALUE;
        for (int i10 = 0; i10 < iV; i10++) {
            View viewU = u(i10);
            Rect rect = this.f1831b.f584j;
            z(viewU, rect);
            int i11 = rect.left;
            if (i11 < i9) {
                i9 = i11;
            }
            int i12 = rect.right;
            if (i12 > i6) {
                i6 = i12;
            }
            int i13 = rect.top;
            if (i13 < i7) {
                i7 = i13;
            }
            int i14 = rect.bottom;
            if (i14 > i8) {
                i8 = i14;
            }
        }
        this.f1831b.f584j.set(i9, i7, i6, i8);
        v0(this.f1831b.f584j, i4, i5);
    }

    public int x(b1 b1Var, h1 h1Var) {
        return -1;
    }

    public final void x0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f1831b = null;
            this.f1830a = null;
            this.f1843n = 0;
            this.f1844o = 0;
        } else {
            this.f1831b = recyclerView;
            this.f1830a = recyclerView.f576f;
            this.f1843n = recyclerView.getWidth();
            this.f1844o = recyclerView.getHeight();
        }
        this.f1841l = 1073741824;
        this.f1842m = 1073741824;
    }

    public final boolean y0(View view, int i4, int i5, v0 v0Var) {
        return (!view.isLayoutRequested() && this.f1837h && O(view.getWidth(), i4, ((ViewGroup.MarginLayoutParams) v0Var).width) && O(view.getHeight(), i5, ((ViewGroup.MarginLayoutParams) v0Var).height)) ? false : true;
    }

    public void z(View view, Rect rect) {
        boolean z3 = RecyclerView.B0;
        v0 v0Var = (v0) view.getLayoutParams();
        Rect rect2 = v0Var.f1867b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) v0Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) v0Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) v0Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) v0Var).bottomMargin);
    }

    public boolean z0() {
        return false;
    }
}
