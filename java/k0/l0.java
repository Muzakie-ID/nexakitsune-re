package k0;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static h2 b(View view, h2 h2Var, Rect rect) {
        WindowInsets windowInsetsF = h2Var.f();
        if (windowInsetsF != null) {
            return h2.g(view, view.computeSystemWindowInsets(windowInsetsF, rect));
        }
        rect.setEmpty();
        return h2Var;
    }

    public static boolean c(View view, float f4, float f5, boolean z3) {
        return view.dispatchNestedFling(f4, f5, z3);
    }

    public static boolean d(View view, float f4, float f5) {
        return view.dispatchNestedPreFling(f4, f5);
    }

    public static boolean e(View view, int i4, int i5, int[] iArr, int[] iArr2) {
        return view.dispatchNestedPreScroll(i4, i5, iArr, iArr2);
    }

    public static boolean f(View view, int i4, int i5, int i6, int i7, int[] iArr) {
        return view.dispatchNestedScroll(i4, i5, i6, i7, iArr);
    }

    public static ColorStateList g(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode h(View view) {
        return view.getBackgroundTintMode();
    }

    public static float i(View view) {
        return view.getElevation();
    }

    public static h2 j(View view) {
        z1 x1Var;
        if (!v1.f3118d || !view.isAttachedToWindow()) {
            return null;
        }
        try {
            Object obj = v1.f3115a.get(view.getRootView());
            if (obj == null) {
                return null;
            }
            Rect rect = (Rect) v1.f3116b.get(obj);
            Rect rect2 = (Rect) v1.f3117c.get(obj);
            if (rect == null || rect2 == null) {
                return null;
            }
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                x1Var = new y1();
            } else {
                x1Var = i4 >= 29 ? new x1() : new w1();
            }
            x1Var.e(d0.c.b(rect.left, rect.top, rect.right, rect.bottom));
            x1Var.g(d0.c.b(rect2.left, rect2.top, rect2.right, rect2.bottom));
            h2 h2VarB = x1Var.b();
            h2VarB.f3068a.p(h2VarB);
            h2VarB.f3068a.d(view.getRootView());
            return h2VarB;
        } catch (IllegalAccessException e4) {
            Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e4.getMessage(), e4);
            return null;
        }
    }

    public static String k(View view) {
        return view.getTransitionName();
    }

    public static float l(View view) {
        return view.getTranslationZ();
    }

    public static float m(View view) {
        return view.getZ();
    }

    public static boolean n(View view) {
        return view.hasNestedScrollingParent();
    }

    public static boolean o(View view) {
        return view.isImportantForAccessibility();
    }

    public static boolean p(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void q(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void r(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void s(View view, float f4) {
        view.setElevation(f4);
    }

    public static void t(View view, boolean z3) {
        view.setNestedScrollingEnabled(z3);
    }

    public static void u(View view, t tVar) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, tVar);
        }
        if (tVar == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new k0(view, tVar));
        }
    }

    public static void v(View view, String str) {
        view.setTransitionName(str);
    }

    public static void w(View view, float f4) {
        view.setTranslationZ(f4);
    }

    public static void x(View view, float f4) {
        view.setZ(f4);
    }

    public static boolean y(View view, int i4) {
        return view.startNestedScroll(i4);
    }

    public static void z(View view) {
        view.stopNestedScroll();
    }
}
