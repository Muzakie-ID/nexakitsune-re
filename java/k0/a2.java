package k0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class a2 extends f2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f3013h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f3014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f3015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f3016k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f3017l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f3018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0.c[] f3019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d0.c f3020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h2 f3021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d0.c f3022g;

    public a2(h2 h2Var, WindowInsets windowInsets) {
        super(h2Var);
        this.f3020e = null;
        this.f3018c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private d0.c r(int i4, boolean z3) {
        d0.c cVarA = d0.c.f1212e;
        for (int i5 = 1; i5 <= 256; i5 <<= 1) {
            if ((i4 & i5) != 0) {
                cVarA = d0.c.a(cVarA, s(i5, z3));
            }
        }
        return cVarA;
    }

    private d0.c t() {
        h2 h2Var = this.f3021f;
        return h2Var != null ? h2Var.f3068a.h() : d0.c.f1212e;
    }

    private d0.c u(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f3013h) {
            v();
        }
        Method method = f3014i;
        if (method != null && f3015j != null && f3016k != null) {
            try {
                Object objInvoke = method.invoke(view, new Object[0]);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f3016k.get(f3017l.get(objInvoke));
                if (rect != null) {
                    return d0.c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e4) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void v() {
        try {
            f3014i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f3015j = cls;
            f3016k = cls.getDeclaredField("mVisibleInsets");
            f3017l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f3016k.setAccessible(true);
            f3017l.setAccessible(true);
        } catch (ReflectiveOperationException e4) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e4.getMessage(), e4);
        }
        f3013h = true;
    }

    @Override // k0.f2
    public void d(View view) {
        d0.c cVarU = u(view);
        if (cVarU == null) {
            cVarU = d0.c.f1212e;
        }
        w(cVarU);
    }

    @Override // k0.f2
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f3022g, ((a2) obj).f3022g);
        }
        return false;
    }

    @Override // k0.f2
    public d0.c f(int i4) {
        return r(i4, false);
    }

    @Override // k0.f2
    public final d0.c j() {
        if (this.f3020e == null) {
            WindowInsets windowInsets = this.f3018c;
            this.f3020e = d0.c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f3020e;
    }

    @Override // k0.f2
    public h2 l(int i4, int i5, int i6, int i7) {
        z1 x1Var;
        h2 h2VarG = h2.g(null, this.f3018c);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            x1Var = new y1(h2VarG);
        } else {
            x1Var = i8 >= 29 ? new x1(h2VarG) : new w1(h2VarG);
        }
        x1Var.g(h2.e(j(), i4, i5, i6, i7));
        x1Var.e(h2.e(h(), i4, i5, i6, i7));
        return x1Var.b();
    }

    @Override // k0.f2
    public boolean n() {
        return this.f3018c.isRound();
    }

    @Override // k0.f2
    public void o(d0.c[] cVarArr) {
        this.f3019d = cVarArr;
    }

    @Override // k0.f2
    public void p(h2 h2Var) {
        this.f3021f = h2Var;
    }

    public d0.c s(int i4, boolean z3) {
        d0.c cVarH;
        int i5;
        if (i4 == 1) {
            return z3 ? d0.c.b(0, Math.max(t().f1214b, j().f1214b), 0, 0) : d0.c.b(0, j().f1214b, 0, 0);
        }
        if (i4 == 2) {
            if (z3) {
                d0.c cVarT = t();
                d0.c cVarH2 = h();
                return d0.c.b(Math.max(cVarT.f1213a, cVarH2.f1213a), 0, Math.max(cVarT.f1215c, cVarH2.f1215c), Math.max(cVarT.f1216d, cVarH2.f1216d));
            }
            d0.c cVarJ = j();
            h2 h2Var = this.f3021f;
            cVarH = h2Var != null ? h2Var.f3068a.h() : null;
            int iMin = cVarJ.f1216d;
            if (cVarH != null) {
                iMin = Math.min(iMin, cVarH.f1216d);
            }
            return d0.c.b(cVarJ.f1213a, 0, cVarJ.f1215c, iMin);
        }
        d0.c cVar = d0.c.f1212e;
        if (i4 == 8) {
            d0.c[] cVarArr = this.f3019d;
            cVarH = cVarArr != null ? cVarArr[g2.j.V(8)] : null;
            if (cVarH != null) {
                return cVarH;
            }
            d0.c cVarJ2 = j();
            d0.c cVarT2 = t();
            int i6 = cVarJ2.f1216d;
            if (i6 > cVarT2.f1216d) {
                return d0.c.b(0, 0, 0, i6);
            }
            d0.c cVar2 = this.f3022g;
            return (cVar2 == null || cVar2.equals(cVar) || (i5 = this.f3022g.f1216d) <= cVarT2.f1216d) ? cVar : d0.c.b(0, 0, 0, i5);
        }
        if (i4 == 16) {
            return i();
        }
        if (i4 == 32) {
            return g();
        }
        if (i4 == 64) {
            return k();
        }
        if (i4 != 128) {
            return cVar;
        }
        h2 h2Var2 = this.f3021f;
        j jVarE = h2Var2 != null ? h2Var2.f3068a.e() : e();
        if (jVarE == null) {
            return cVar;
        }
        int i7 = Build.VERSION.SDK_INT;
        DisplayCutout displayCutout = jVarE.f3071a;
        return d0.c.b(i7 >= 28 ? i.d(displayCutout) : 0, i7 >= 28 ? i.f(displayCutout) : 0, i7 >= 28 ? i.e(displayCutout) : 0, i7 >= 28 ? i.c(displayCutout) : 0);
    }

    public void w(d0.c cVar) {
        this.f3022g = cVar;
    }
}
