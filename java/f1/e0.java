package f1;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import top.niunaijun.blackbox.core.system.user.BUserHandle;

/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1607a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f1608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u0 f1609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f1612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1 f1613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f1615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f1616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f1617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f1618l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1619m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1620n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1621o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1622p;

    public e0(Context context) {
        f1 f1Var = new f1();
        f1Var.f1633d = -1;
        f1Var.f1635f = false;
        f1Var.f1636g = 0;
        f1Var.f1630a = 0;
        f1Var.f1631b = 0;
        f1Var.f1632c = Integer.MIN_VALUE;
        f1Var.f1634e = null;
        this.f1613g = f1Var;
        this.f1615i = new LinearInterpolator();
        this.f1616j = new DecelerateInterpolator();
        this.f1619m = false;
        this.f1621o = 0;
        this.f1622p = 0;
        this.f1618l = context.getResources().getDisplayMetrics();
    }

    public static int a(int i4, int i5, int i6, int i7, int i8) {
        if (i8 == -1) {
            return i6 - i4;
        }
        if (i8 != 0) {
            if (i8 == 1) {
                return i7 - i5;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i9 = i6 - i4;
        if (i9 > 0) {
            return i9;
        }
        int i10 = i7 - i5;
        if (i10 < 0) {
            return i10;
        }
        return 0;
    }

    public int b(View view, int i4) {
        u0 u0Var = this.f1609c;
        if (u0Var == null || !u0Var.d()) {
            return 0;
        }
        v0 v0Var = (v0) view.getLayoutParams();
        return a(u0.A(view) - ((ViewGroup.MarginLayoutParams) v0Var).leftMargin, u0.B(view) + ((ViewGroup.MarginLayoutParams) v0Var).rightMargin, u0Var.G(), u0Var.f1843n - u0Var.H(), i4);
    }

    public int c(View view, int i4) {
        u0 u0Var = this.f1609c;
        if (u0Var == null || !u0Var.e()) {
            return 0;
        }
        v0 v0Var = (v0) view.getLayoutParams();
        return a(u0.C(view) - ((ViewGroup.MarginLayoutParams) v0Var).topMargin, u0.y(view) + ((ViewGroup.MarginLayoutParams) v0Var).bottomMargin, u0Var.I(), u0Var.f1844o - u0Var.F(), i4);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int e(int i4) {
        float fAbs = Math.abs(i4);
        if (!this.f1619m) {
            this.f1620n = d(this.f1618l);
            this.f1619m = true;
        }
        return (int) Math.ceil(fAbs * this.f1620n);
    }

    public PointF f(int i4) {
        Object obj = this.f1609c;
        if (obj instanceof g1) {
            return ((g1) obj).a(i4);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + g1.class.getCanonicalName());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    public final void g(int i4, int i5) {
        PointF pointFF;
        RecyclerView recyclerView = this.f1608b;
        if (this.f1607a == -1 || recyclerView == null) {
            i();
        }
        if (this.f1610d && this.f1612f == null && this.f1609c != null && (pointFF = f(this.f1607a)) != null) {
            float f4 = pointFF.x;
            if (f4 != 0.0f || pointFF.y != 0.0f) {
                recyclerView.g0((int) Math.signum(f4), (int) Math.signum(pointFF.y), null);
            }
        }
        this.f1610d = false;
        View view = this.f1612f;
        f1 f1Var = this.f1613g;
        if (view != null) {
            this.f1608b.getClass();
            l1 l1VarM = RecyclerView.M(view);
            if ((l1VarM != null ? l1VarM.d() : -1) == this.f1607a) {
                h(this.f1612f, recyclerView.f581h0, f1Var);
                f1Var.a(recyclerView);
                i();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f1612f = null;
            }
        }
        if (this.f1611e) {
            h1 h1Var = recyclerView.f581h0;
            if (this.f1608b.f592n.v() == 0) {
                i();
            } else {
                int i6 = this.f1621o;
                int i7 = i6 - i4;
                if (i6 * i7 <= 0) {
                    i7 = 0;
                }
                this.f1621o = i7;
                int i8 = this.f1622p;
                int i9 = i8 - i5;
                if (i8 * i9 <= 0) {
                    i9 = 0;
                }
                this.f1622p = i9;
                if (i7 == 0 && i9 == 0) {
                    PointF pointFF2 = f(this.f1607a);
                    if (pointFF2 != null) {
                        float f5 = pointFF2.x;
                        if (f5 == 0.0f && pointFF2.y == 0.0f) {
                            f1Var.f1633d = this.f1607a;
                            i();
                        } else {
                            float f6 = pointFF2.y;
                            float fSqrt = (float) Math.sqrt((f6 * f6) + (f5 * f5));
                            float f7 = pointFF2.x / fSqrt;
                            pointFF2.x = f7;
                            float f8 = pointFF2.y / fSqrt;
                            pointFF2.y = f8;
                            this.f1617k = pointFF2;
                            this.f1621o = (int) (f7 * 10000.0f);
                            this.f1622p = (int) (f8 * 10000.0f);
                            int iE = e(BUserHandle.AID_APP_START);
                            int i10 = (int) (this.f1621o * 1.2f);
                            int i11 = (int) (this.f1622p * 1.2f);
                            LinearInterpolator linearInterpolator = this.f1615i;
                            f1Var.f1630a = i10;
                            f1Var.f1631b = i11;
                            f1Var.f1632c = (int) (iE * 1.2f);
                            f1Var.f1634e = linearInterpolator;
                            f1Var.f1635f = true;
                        }
                    } else {
                        f1Var.f1633d = this.f1607a;
                        i();
                    }
                }
            }
            boolean z3 = f1Var.f1633d >= 0;
            f1Var.a(recyclerView);
            if (z3 && this.f1611e) {
                this.f1610d = true;
                recyclerView.f575e0.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    public void h(View view, h1 h1Var, f1 f1Var) {
        int i4;
        PointF pointF = this.f1617k;
        int i5 = 0;
        if (pointF != null) {
            float f4 = pointF.x;
            if (f4 == 0.0f) {
                i4 = 0;
            } else {
                i4 = f4 > 0.0f ? 1 : -1;
            }
        } else {
            i4 = 0;
        }
        int iB = b(view, i4);
        PointF pointF2 = this.f1617k;
        if (pointF2 != null) {
            float f5 = pointF2.y;
            if (f5 != 0.0f) {
                i5 = f5 > 0.0f ? 1 : -1;
            }
        }
        int iC = c(view, i5);
        int iCeil = (int) Math.ceil(((double) e((int) Math.sqrt((iC * iC) + (iB * iB)))) / 0.3356d);
        if (iCeil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f1616j;
            f1Var.f1630a = -iB;
            f1Var.f1631b = -iC;
            f1Var.f1632c = iCeil;
            f1Var.f1634e = decelerateInterpolator;
            f1Var.f1635f = true;
        }
    }

    public final void i() {
        if (this.f1611e) {
            this.f1611e = false;
            this.f1622p = 0;
            this.f1621o = 0;
            this.f1617k = null;
            this.f1608b.f581h0.f1653a = -1;
            this.f1612f = null;
            this.f1607a = -1;
            this.f1610d = false;
            u0 u0Var = this.f1609c;
            if (u0Var.f1834e == this) {
                u0Var.f1834e = null;
            }
            this.f1609c = null;
            this.f1608b = null;
        }
    }
}
