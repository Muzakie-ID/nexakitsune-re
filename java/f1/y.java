package f1;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import o2.q2;

/* JADX INFO: loaded from: classes.dex */
public final class y extends r0 {
    public Rect B;
    public long C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1893j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1894k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final x f1896m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1898o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1900q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f1901r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public VelocityTracker f1903t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f1904u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ArrayList f1905v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public f.r0 f1908y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public w f1909z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1884a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f1885b = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l1 f1886c = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1895l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1897n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f1899p = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l f1902s = new l(1, this);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f1906w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1907x = -1;
    public final u A = new u(this);

    public y(o2.y0 y0Var) {
        this.f1896m = y0Var;
    }

    public static boolean m(View view, float f4, float f5, float f6, float f7) {
        return f4 >= f6 && f4 <= f6 + ((float) view.getWidth()) && f5 >= f7 && f5 <= f7 + ((float) view.getHeight());
    }

    @Override // f1.r0
    public final void d(Rect rect, View view) {
        rect.setEmpty();
    }

    @Override // f1.r0
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f4;
        float f5;
        this.f1907x = -1;
        if (this.f1886c != null) {
            float[] fArr = this.f1885b;
            l(fArr);
            f4 = fArr[0];
            f5 = fArr[1];
        } else {
            f4 = 0.0f;
            f5 = 0.0f;
        }
        l1 l1Var = this.f1886c;
        ArrayList arrayList = this.f1899p;
        this.f1896m.getClass();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            v vVar = (v) arrayList.get(i4);
            float f6 = vVar.f1850a;
            float f7 = vVar.f1852c;
            l1 l1Var2 = vVar.f1854e;
            if (f6 == f7) {
                vVar.f1858i = l1Var2.f1711a.getTranslationX();
            } else {
                vVar.f1858i = ((f7 - f6) * vVar.f1862m) + f6;
            }
            float f8 = vVar.f1851b;
            float f9 = vVar.f1853d;
            if (f8 == f9) {
                vVar.f1859j = l1Var2.f1711a.getTranslationY();
            } else {
                vVar.f1859j = ((f9 - f8) * vVar.f1862m) + f8;
            }
            int iSave = canvas.save();
            x.e(recyclerView, l1Var2, vVar.f1858i, vVar.f1859j, false);
            canvas.restoreToCount(iSave);
        }
        if (l1Var != null) {
            int iSave2 = canvas.save();
            x.e(recyclerView, l1Var, f4, f5, true);
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // f1.r0
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        boolean z3 = false;
        if (this.f1886c != null) {
            float[] fArr = this.f1885b;
            l(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
        }
        l1 l1Var = this.f1886c;
        ArrayList arrayList = this.f1899p;
        this.f1896m.getClass();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            v vVar = (v) arrayList.get(i4);
            int iSave = canvas.save();
            View view = vVar.f1854e.f1711a;
            canvas.restoreToCount(iSave);
        }
        if (l1Var != null) {
            canvas.restoreToCount(canvas.save());
        }
        for (int i5 = size - 1; i5 >= 0; i5--) {
            v vVar2 = (v) arrayList.get(i5);
            boolean z4 = vVar2.f1861l;
            if (z4 && !vVar2.f1857h) {
                arrayList.remove(i5);
            } else if (!z4) {
                z3 = true;
            }
        }
        if (z3) {
            recyclerView.invalidate();
        }
    }

    public final int g(int i4) {
        if ((i4 & 12) == 0) {
            return 0;
        }
        int i5 = this.f1891h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f1903t;
        x xVar = this.f1896m;
        if (velocityTracker != null && this.f1895l > -1) {
            float f4 = this.f1890g;
            xVar.getClass();
            velocityTracker.computeCurrentVelocity(1000, f4);
            float xVelocity = this.f1903t.getXVelocity(this.f1895l);
            float yVelocity = this.f1903t.getYVelocity(this.f1895l);
            int i6 = xVelocity > 0.0f ? 8 : 4;
            float fAbs = Math.abs(xVelocity);
            if ((i6 & i4) != 0 && i5 == i6 && fAbs >= this.f1889f && fAbs > Math.abs(yVelocity)) {
                return i6;
            }
        }
        float width = this.f1901r.getWidth();
        xVar.getClass();
        float f5 = width * 0.5f;
        if ((i4 & i5) == 0 || Math.abs(this.f1891h) <= f5) {
            return 0;
        }
        return i5;
    }

    public final void h(int i4, int i5, MotionEvent motionEvent) {
        View viewK;
        if (this.f1886c == null && i4 == 2 && this.f1897n != 2) {
            x xVar = this.f1896m;
            xVar.getClass();
            if (this.f1901r.getScrollState() == 1) {
                return;
            }
            u0 layoutManager = this.f1901r.getLayoutManager();
            int i6 = this.f1895l;
            l1 l1VarL = null;
            if (i6 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i6);
                float x3 = motionEvent.getX(iFindPointerIndex) - this.f1887d;
                float y3 = motionEvent.getY(iFindPointerIndex) - this.f1888e;
                float fAbs = Math.abs(x3);
                float fAbs2 = Math.abs(y3);
                float f4 = this.f1900q;
                if ((fAbs >= f4 || fAbs2 >= f4) && ((fAbs <= fAbs2 || !layoutManager.d()) && ((fAbs2 <= fAbs || !layoutManager.e()) && (viewK = k(motionEvent)) != null))) {
                    l1VarL = this.f1901r.L(viewK);
                }
            }
            if (l1VarL == null) {
                return;
            }
            RecyclerView recyclerView = this.f1901r;
            int i7 = xVar.f1879b;
            int i8 = xVar.f1880c;
            int i9 = (i8 << 16) | (i7 << 8) | i7 | i8;
            WeakHashMap weakHashMap = k0.w0.f3122a;
            int iB = (x.b(i9, k0.g0.d(recyclerView)) & 65280) >> 8;
            if (iB == 0) {
                return;
            }
            float x4 = motionEvent.getX(i5);
            float y4 = motionEvent.getY(i5);
            float f5 = x4 - this.f1887d;
            float f6 = y4 - this.f1888e;
            float fAbs3 = Math.abs(f5);
            float fAbs4 = Math.abs(f6);
            float f7 = this.f1900q;
            if (fAbs3 >= f7 || fAbs4 >= f7) {
                if (fAbs3 > fAbs4) {
                    if (f5 < 0.0f && (iB & 4) == 0) {
                        return;
                    }
                    if (f5 > 0.0f && (iB & 8) == 0) {
                        return;
                    }
                } else {
                    if (f6 < 0.0f && (iB & 1) == 0) {
                        return;
                    }
                    if (f6 > 0.0f && (iB & 2) == 0) {
                        return;
                    }
                }
                this.f1892i = 0.0f;
                this.f1891h = 0.0f;
                this.f1895l = motionEvent.getPointerId(0);
                p(l1VarL, 1);
            }
        }
    }

    public final int i(int i4) {
        if ((i4 & 3) == 0) {
            return 0;
        }
        int i5 = this.f1892i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f1903t;
        x xVar = this.f1896m;
        if (velocityTracker != null && this.f1895l > -1) {
            float f4 = this.f1890g;
            xVar.getClass();
            velocityTracker.computeCurrentVelocity(1000, f4);
            float xVelocity = this.f1903t.getXVelocity(this.f1895l);
            float yVelocity = this.f1903t.getYVelocity(this.f1895l);
            int i6 = yVelocity > 0.0f ? 2 : 1;
            float fAbs = Math.abs(yVelocity);
            if ((i6 & i4) != 0 && i6 == i5 && fAbs >= this.f1889f && fAbs > Math.abs(xVelocity)) {
                return i6;
            }
        }
        float height = this.f1901r.getHeight();
        xVar.getClass();
        float f5 = height * 0.5f;
        if ((i4 & i5) == 0 || Math.abs(this.f1892i) <= f5) {
            return 0;
        }
        return i5;
    }

    public final void j(l1 l1Var, boolean z3) {
        ArrayList arrayList = this.f1899p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            v vVar = (v) arrayList.get(size);
            if (vVar.f1854e == l1Var) {
                vVar.f1860k |= z3;
                if (!vVar.f1861l) {
                    vVar.f1856g.cancel();
                }
                arrayList.remove(size);
                return;
            }
        }
    }

    public final View k(MotionEvent motionEvent) {
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        l1 l1Var = this.f1886c;
        if (l1Var != null) {
            float f4 = this.f1893j + this.f1891h;
            float f5 = this.f1894k + this.f1892i;
            View view = l1Var.f1711a;
            if (m(view, x3, y3, f4, f5)) {
                return view;
            }
        }
        ArrayList arrayList = this.f1899p;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            v vVar = (v) arrayList.get(size);
            View view2 = vVar.f1854e.f1711a;
            if (m(view2, x3, y3, vVar.f1858i, vVar.f1859j)) {
                return view2;
            }
        }
        RecyclerView recyclerView = this.f1901r;
        for (int iE = recyclerView.f576f.e() - 1; iE >= 0; iE--) {
            View viewD = recyclerView.f576f.d(iE);
            float translationX = viewD.getTranslationX();
            float translationY = viewD.getTranslationY();
            if (x3 >= viewD.getLeft() + translationX && x3 <= viewD.getRight() + translationX && y3 >= viewD.getTop() + translationY && y3 <= viewD.getBottom() + translationY) {
                return viewD;
            }
        }
        return null;
    }

    public final void l(float[] fArr) {
        if ((this.f1898o & 12) != 0) {
            fArr[0] = (this.f1893j + this.f1891h) - this.f1886c.f1711a.getLeft();
        } else {
            fArr[0] = this.f1886c.f1711a.getTranslationX();
        }
        if ((this.f1898o & 3) != 0) {
            fArr[1] = (this.f1894k + this.f1892i) - this.f1886c.f1711a.getTop();
        } else {
            fArr[1] = this.f1886c.f1711a.getTranslationY();
        }
    }

    public final void n(l1 l1Var) {
        int i4;
        int i5;
        int bottom;
        int iAbs;
        int top2;
        int iAbs2;
        int left;
        int iAbs3;
        int iAbs4;
        u0 u0Var;
        char c4;
        if (!this.f1901r.isLayoutRequested() && this.f1897n == 2) {
            x xVar = this.f1896m;
            xVar.getClass();
            int i6 = (int) (this.f1893j + this.f1891h);
            int i7 = (int) (this.f1894k + this.f1892i);
            float fAbs = Math.abs(i7 - l1Var.f1711a.getTop());
            View view = l1Var.f1711a;
            if (fAbs >= view.getHeight() * 0.5f || Math.abs(i6 - view.getLeft()) >= view.getWidth() * 0.5f) {
                ArrayList arrayList = this.f1904u;
                if (arrayList == null) {
                    this.f1904u = new ArrayList();
                    this.f1905v = new ArrayList();
                } else {
                    arrayList.clear();
                    this.f1905v.clear();
                }
                int iRound = Math.round(this.f1893j + this.f1891h);
                int iRound2 = Math.round(this.f1894k + this.f1892i);
                int width = view.getWidth() + iRound;
                int height = view.getHeight() + iRound2;
                int i8 = (iRound + width) / 2;
                int i9 = (iRound2 + height) / 2;
                u0 layoutManager = this.f1901r.getLayoutManager();
                int iV = layoutManager.v();
                int i10 = 0;
                while (i10 < iV) {
                    View viewU = layoutManager.u(i10);
                    if (viewU == view) {
                        u0Var = layoutManager;
                    } else {
                        u0Var = layoutManager;
                        if (viewU.getBottom() >= iRound2 && viewU.getTop() <= height && viewU.getRight() >= iRound && viewU.getLeft() <= width) {
                            l1 l1VarL = this.f1901r.L(viewU);
                            c4 = 2;
                            int iAbs5 = Math.abs(i8 - ((viewU.getRight() + viewU.getLeft()) / 2));
                            int iAbs6 = Math.abs(i9 - ((viewU.getBottom() + viewU.getTop()) / 2));
                            int i11 = (iAbs6 * iAbs6) + (iAbs5 * iAbs5);
                            iRound = iRound;
                            int size = this.f1904u.size();
                            iRound2 = iRound2;
                            width = width;
                            int i12 = 0;
                            int i13 = 0;
                            while (i12 < size) {
                                int i14 = size;
                                if (i11 <= ((Integer) this.f1905v.get(i12)).intValue()) {
                                    break;
                                }
                                i13++;
                                i12++;
                                size = i14;
                            }
                            this.f1904u.add(i13, l1VarL);
                            this.f1905v.add(i13, Integer.valueOf(i11));
                        }
                        i10++;
                        layoutManager = u0Var;
                        iRound = iRound;
                        iRound2 = iRound2;
                        width = width;
                    }
                    c4 = 2;
                    i10++;
                    layoutManager = u0Var;
                    iRound = iRound;
                    iRound2 = iRound2;
                    width = width;
                }
                ArrayList arrayList2 = this.f1904u;
                if (arrayList2.size() == 0) {
                    return;
                }
                int width2 = view.getWidth() + i6;
                int height2 = view.getHeight() + i7;
                int left2 = i6 - view.getLeft();
                int top3 = i7 - view.getTop();
                int size2 = arrayList2.size();
                int i15 = -1;
                l1 l1Var2 = null;
                int i16 = 0;
                while (i16 < size2) {
                    l1 l1Var3 = (l1) arrayList2.get(i16);
                    ArrayList arrayList3 = arrayList2;
                    if (left2 > 0) {
                        int right = l1Var3.f1711a.getRight() - width2;
                        i4 = width2;
                        if (right < 0) {
                            i5 = size2;
                            if (l1Var3.f1711a.getRight() > view.getRight() && (iAbs4 = Math.abs(right)) > i15) {
                                i15 = iAbs4;
                                l1Var2 = l1Var3;
                            }
                        }
                        if (left2 < 0 && (left = l1Var3.f1711a.getLeft() - i6) > 0 && l1Var3.f1711a.getLeft() < view.getLeft() && (iAbs3 = Math.abs(left)) > i15) {
                            i15 = iAbs3;
                            l1Var2 = l1Var3;
                        }
                        if (top3 < 0 && (top2 = l1Var3.f1711a.getTop() - i7) > 0 && l1Var3.f1711a.getTop() < view.getTop() && (iAbs2 = Math.abs(top2)) > i15) {
                            i15 = iAbs2;
                            l1Var2 = l1Var3;
                        }
                        if (top3 <= 0 && (bottom = l1Var3.f1711a.getBottom() - height2) < 0 && l1Var3.f1711a.getBottom() > view.getBottom() && (iAbs = Math.abs(bottom)) > i15) {
                            i15 = iAbs;
                            l1Var2 = l1Var3;
                        }
                        i16++;
                        arrayList2 = arrayList3;
                        width2 = i4;
                        size2 = i5;
                    } else {
                        i4 = width2;
                    }
                    i5 = size2;
                    if (left2 < 0) {
                        i15 = iAbs3;
                        l1Var2 = l1Var3;
                    }
                    if (top3 < 0) {
                        i15 = iAbs2;
                        l1Var2 = l1Var3;
                    }
                    if (top3 <= 0) {
                    }
                    i16++;
                    arrayList2 = arrayList3;
                    width2 = i4;
                    size2 = i5;
                }
                if (l1Var2 == null) {
                    this.f1904u.clear();
                    this.f1905v.clear();
                    return;
                }
                RecyclerView recyclerView = l1Var2.f1728r;
                int iJ = recyclerView == null ? -1 : recyclerView.J(l1Var2);
                RecyclerView recyclerView2 = l1Var.f1728r;
                if (recyclerView2 != null) {
                    recyclerView2.J(l1Var);
                }
                g2.j.q(this.f1901r, "rv");
                o2.c1 c1Var = ((o2.y0) xVar).f3909f.f1137x;
                if (c1Var == null) {
                    g2.j.K0("homeAdapter");
                    throw null;
                }
                int iC = l1Var.c();
                int iC2 = l1Var2.c();
                List list = c1Var.f3664d;
                list.add(iC2, (q2) list.remove(iC));
                c1Var.f1707a.c(iC, iC2);
                RecyclerView recyclerView3 = this.f1901r;
                u0 layoutManager2 = recyclerView3.getLayoutManager();
                boolean z3 = layoutManager2 instanceof LinearLayoutManager;
                View view2 = l1Var2.f1711a;
                if (!z3) {
                    if (layoutManager2.d()) {
                        if (u0.A(view2) <= recyclerView3.getPaddingLeft()) {
                            recyclerView3.h0(iJ);
                        }
                        if (u0.B(view2) >= recyclerView3.getWidth() - recyclerView3.getPaddingRight()) {
                            recyclerView3.h0(iJ);
                        }
                    }
                    if (layoutManager2.e()) {
                        if (u0.C(view2) <= recyclerView3.getPaddingTop()) {
                            recyclerView3.h0(iJ);
                        }
                        if (u0.y(view2) >= recyclerView3.getHeight() - recyclerView3.getPaddingBottom()) {
                            recyclerView3.h0(iJ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager2;
                linearLayoutManager.c("Cannot drop a view during a scroll or layout calculation");
                linearLayoutManager.K0();
                linearLayoutManager.b1();
                int iJ2 = u0.J(view);
                int iJ3 = u0.J(view2);
                byte b4 = iJ2 < iJ3 ? (byte) 1 : (byte) -1;
                if (linearLayoutManager.f560u) {
                    if (b4 == 1) {
                        linearLayoutManager.d1(iJ3, linearLayoutManager.f557r.e() - (linearLayoutManager.f557r.c(view) + linearLayoutManager.f557r.d(view2)));
                        return;
                    } else {
                        linearLayoutManager.d1(iJ3, linearLayoutManager.f557r.e() - linearLayoutManager.f557r.b(view2));
                        return;
                    }
                }
                if (b4 == -1) {
                    linearLayoutManager.d1(iJ3, linearLayoutManager.f557r.d(view2));
                } else {
                    linearLayoutManager.d1(iJ3, linearLayoutManager.f557r.b(view2) - linearLayoutManager.f557r.c(view));
                }
            }
        }
    }

    public final void o(View view) {
        if (view == this.f1906w) {
            this.f1906w = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    public final void p(l1 l1Var, int i4) {
        boolean z3;
        x xVar;
        l1 l1Var2;
        int i5;
        int i6;
        float fSignum;
        float fSignum2;
        char c4;
        long j4;
        if (l1Var == this.f1886c && i4 == this.f1897n) {
            return;
        }
        this.C = Long.MIN_VALUE;
        int i7 = this.f1897n;
        j(l1Var, true);
        this.f1897n = i4;
        if (i4 == 2) {
            if (l1Var == null) {
                throw new IllegalArgumentException("Must pass a ViewHolder when dragging");
            }
            this.f1906w = l1Var.f1711a;
        }
        int i8 = (1 << ((i4 * 8) + 8)) - 1;
        l1 l1Var3 = this.f1886c;
        x xVar2 = this.f1896m;
        boolean z4 = false;
        if (l1Var3 != null) {
            View view = l1Var3.f1711a;
            if (view.getParent() != null) {
                if (i7 == 2) {
                    i6 = 0;
                } else {
                    if (this.f1897n == 2) {
                        i5 = 0;
                    } else {
                        RecyclerView recyclerView = this.f1901r;
                        int i9 = xVar2.f1879b;
                        int i10 = xVar2.f1880c;
                        int i11 = (i9 << 8) | i9 | i10 | (i10 << 16);
                        WeakHashMap weakHashMap = k0.w0.f3122a;
                        int iB = (x.b(i11, k0.g0.d(recyclerView)) & 65280) >> 8;
                        if (iB == 0) {
                            i5 = 0;
                        } else {
                            int i12 = (i11 & 65280) >> 8;
                            if (Math.abs(this.f1891h) > Math.abs(this.f1892i)) {
                                i5 = g(iB);
                                if (i5 <= 0) {
                                    i5 = i(iB);
                                    if (i5 <= 0) {
                                        i5 = 0;
                                    }
                                } else if ((i12 & i5) == 0) {
                                    i5 = x.c(i5, k0.g0.d(this.f1901r));
                                }
                            } else {
                                i5 = i(iB);
                                if (i5 <= 0) {
                                    i5 = g(iB);
                                    if (i5 <= 0) {
                                        i5 = 0;
                                    } else if ((i12 & i5) == 0) {
                                        i5 = x.c(i5, k0.g0.d(this.f1901r));
                                    }
                                }
                            }
                        }
                    }
                    i6 = i5;
                }
                VelocityTracker velocityTracker = this.f1903t;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f1903t = null;
                }
                if (i6 == 1 || i6 == 2) {
                    fSignum = Math.signum(this.f1892i) * this.f1901r.getHeight();
                    fSignum2 = 0.0f;
                } else if (i6 == 4 || i6 == 8 || i6 == 16 || i6 == 32) {
                    fSignum = 0.0f;
                    fSignum2 = Math.signum(this.f1891h) * this.f1901r.getWidth();
                } else {
                    fSignum2 = 0.0f;
                    fSignum = 0.0f;
                }
                if (i7 == 2) {
                    c4 = '\b';
                } else {
                    c4 = i6 > 0 ? (char) 2 : (char) 4;
                }
                float[] fArr = this.f1885b;
                l(fArr);
                char c5 = c4;
                v vVar = new v(this, l1Var3, i7, fArr[0], fArr[1], fSignum2, fSignum, i6, l1Var3);
                RecyclerView recyclerView2 = this.f1901r;
                xVar2.getClass();
                q0 itemAnimator = recyclerView2.getItemAnimator();
                if (itemAnimator == null) {
                    j4 = c5 == '\b' ? 200L : 250L;
                } else {
                    j4 = c5 == '\b' ? itemAnimator.f1787e : itemAnimator.f1786d;
                }
                ValueAnimator valueAnimator = vVar.f1856g;
                valueAnimator.setDuration(j4);
                this.f1899p.add(vVar);
                z3 = false;
                l1Var3.q(false);
                valueAnimator.start();
                xVar = xVar2;
                l1Var2 = null;
                z4 = true;
            } else {
                z3 = false;
                o(view);
                xVar = xVar2;
                xVar.a(this.f1901r, l1Var3);
                l1Var2 = null;
            }
            this.f1886c = l1Var2;
        } else {
            z3 = false;
            xVar = xVar2;
        }
        if (l1Var != null) {
            RecyclerView recyclerView3 = this.f1901r;
            int i13 = xVar.f1879b;
            int i14 = xVar.f1880c;
            int i15 = (i13 << 8) | i13 | i14 | (i14 << 16);
            WeakHashMap weakHashMap2 = k0.w0.f3122a;
            this.f1898o = (x.b(i15, k0.g0.d(recyclerView3)) & i8) >> (this.f1897n * 8);
            View view2 = l1Var.f1711a;
            this.f1893j = view2.getLeft();
            this.f1894k = view2.getTop();
            this.f1886c = l1Var;
            if (i4 == 2) {
                view2.performHapticFeedback(z3 ? 1 : 0);
            }
        }
        ViewParent parent = this.f1901r.getParent();
        if (parent != null) {
            if (this.f1886c != null) {
                z3 = true;
            }
            parent.requestDisallowInterceptTouchEvent(z3);
        }
        if (!z4) {
            this.f1901r.getLayoutManager().f1835f = true;
        }
        xVar.getClass();
        this.f1901r.invalidate();
    }

    public final void q(int i4, int i5, MotionEvent motionEvent) {
        float x3 = motionEvent.getX(i5);
        float y3 = motionEvent.getY(i5);
        float f4 = x3 - this.f1887d;
        this.f1891h = f4;
        this.f1892i = y3 - this.f1888e;
        if ((i4 & 4) == 0) {
            this.f1891h = Math.max(0.0f, f4);
        }
        if ((i4 & 8) == 0) {
            this.f1891h = Math.min(0.0f, this.f1891h);
        }
        if ((i4 & 1) == 0) {
            this.f1892i = Math.max(0.0f, this.f1892i);
        }
        if ((i4 & 2) == 0) {
            this.f1892i = Math.min(0.0f, this.f1892i);
        }
    }
}
