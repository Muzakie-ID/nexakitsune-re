package f1;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k1 implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OverScroller f1700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Interpolator f1701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1704i;

    public k1(RecyclerView recyclerView) {
        this.f1704i = recyclerView;
        s0.d dVar = RecyclerView.J0;
        this.f1701f = dVar;
        this.f1702g = false;
        this.f1703h = false;
        this.f1700e = new OverScroller(recyclerView.getContext(), dVar);
    }

    public final void a(int i4, int i5) {
        RecyclerView recyclerView = this.f1704i;
        recyclerView.setScrollState(2);
        this.f1699d = 0;
        this.f1698c = 0;
        Interpolator interpolator = this.f1701f;
        s0.d dVar = RecyclerView.J0;
        if (interpolator != dVar) {
            this.f1701f = dVar;
            this.f1700e = new OverScroller(recyclerView.getContext(), dVar);
        }
        this.f1700e.fling(0, 0, i4, i5, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.f1702g) {
            this.f1703h = true;
            return;
        }
        RecyclerView recyclerView = this.f1704i;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = k0.w0.f3122a;
        k0.f0.m(recyclerView, this);
    }

    public final void c(int i4, int i5, int i6, Interpolator interpolator) {
        RecyclerView recyclerView = this.f1704i;
        if (i6 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i4);
            int iAbs2 = Math.abs(i5);
            boolean z3 = iAbs > iAbs2;
            int width = z3 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z3) {
                iAbs = iAbs2;
            }
            i6 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i7 = i6;
        if (interpolator == null) {
            interpolator = RecyclerView.J0;
        }
        if (this.f1701f != interpolator) {
            this.f1701f = interpolator;
            this.f1700e = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f1699d = 0;
        this.f1698c = 0;
        recyclerView.setScrollState(2);
        this.f1700e.startScroll(0, 0, i4, i5, i7);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        RecyclerView recyclerView = this.f1704i;
        if (recyclerView.f592n == null) {
            recyclerView.removeCallbacks(this);
            this.f1700e.abortAnimation();
            return;
        }
        this.f1703h = false;
        this.f1702g = true;
        recyclerView.p();
        OverScroller overScroller = this.f1700e;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i9 = currX - this.f1698c;
            int i10 = currY - this.f1699d;
            this.f1698c = currX;
            this.f1699d = currY;
            int iO = RecyclerView.o(i9, recyclerView.I, recyclerView.K, recyclerView.getWidth());
            int iO2 = RecyclerView.o(i10, recyclerView.J, recyclerView.L, recyclerView.getHeight());
            int[] iArr = recyclerView.f607u0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean zV = recyclerView.v(iO, iO2, iArr, null, 1);
            int[] iArr2 = recyclerView.f607u0;
            if (zV) {
                iO -= iArr2[0];
                iO2 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.n(iO, iO2);
            }
            if (recyclerView.f590m != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.g0(iO, iO2, iArr2);
                int i11 = iArr2[0];
                int i12 = iArr2[1];
                int i13 = iO - i11;
                int i14 = iO2 - i12;
                e0 e0Var = recyclerView.f592n.f1834e;
                if (e0Var != null && !e0Var.f1610d && e0Var.f1611e) {
                    int iB = recyclerView.f581h0.b();
                    if (iB == 0) {
                        e0Var.i();
                    } else if (e0Var.f1607a >= iB) {
                        e0Var.f1607a = iB - 1;
                        e0Var.g(i11, i12);
                    } else {
                        e0Var.g(i11, i12);
                    }
                }
                i7 = i11;
                i4 = i13;
                i5 = i14;
                i6 = i12;
            } else {
                i4 = iO;
                i5 = iO2;
                i6 = 0;
                i7 = 0;
            }
            if (!recyclerView.f596p.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f607u0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            int i15 = i6;
            recyclerView.w(i7, i6, i4, i5, null, 1, iArr3);
            int i16 = i4 - iArr2[0];
            int i17 = i5 - iArr2[1];
            if (i7 != 0 || i15 != 0) {
                recyclerView.x(i7, i15);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z3 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i16 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i17 != 0));
            e0 e0Var2 = recyclerView.f592n.f1834e;
            if ((e0Var2 == null || !e0Var2.f1610d) && z3) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i16 < 0) {
                        i8 = -currVelocity;
                    } else {
                        i8 = i16 > 0 ? currVelocity : 0;
                    }
                    if (i17 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i17 <= 0) {
                        currVelocity = 0;
                    }
                    if (i8 < 0) {
                        recyclerView.z();
                        if (recyclerView.I.isFinished()) {
                            recyclerView.I.onAbsorb(-i8);
                        }
                    } else if (i8 > 0) {
                        recyclerView.A();
                        if (recyclerView.K.isFinished()) {
                            recyclerView.K.onAbsorb(i8);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.B();
                        if (recyclerView.J.isFinished()) {
                            recyclerView.J.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.y();
                        if (recyclerView.L.isFinished()) {
                            recyclerView.L.onAbsorb(currVelocity);
                        }
                    }
                    if (i8 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = k0.w0.f3122a;
                        k0.f0.k(recyclerView);
                    }
                }
                if (RecyclerView.H0) {
                    q qVar = recyclerView.f579g0;
                    int[] iArr4 = qVar.f1781c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    qVar.f1782d = 0;
                }
            } else {
                b();
                s sVar = recyclerView.f577f0;
                if (sVar != null) {
                    sVar.a(recyclerView, i7, i15);
                }
            }
        }
        e0 e0Var3 = recyclerView.f592n.f1834e;
        if (e0Var3 != null && e0Var3.f1610d) {
            e0Var3.g(0, 0);
        }
        this.f1702g = false;
        if (!this.f1703h) {
            recyclerView.setScrollState(0);
            recyclerView.m0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = k0.w0.f3122a;
            k0.f0.m(recyclerView, this);
        }
    }
}
