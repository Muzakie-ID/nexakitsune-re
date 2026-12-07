package k0;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends t1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PathInterpolator f3095e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a1.a f3096f = new a1.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f3097g = new DecelerateInterpolator();

    public static void e(View view) {
        q1.j jVarJ = j(view);
        if (jVarJ != null) {
            jVarJ.f4253b.setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                e(viewGroup.getChildAt(i4));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z3) {
        q1.j jVarJ = j(view);
        if (jVarJ != null) {
            jVarJ.f4252a = windowInsets;
            if (!z3) {
                View view2 = jVarJ.f4253b;
                int[] iArr = jVarJ.f4256e;
                view2.getLocationOnScreen(iArr);
                z3 = true;
                jVarJ.f4254c = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                f(viewGroup.getChildAt(i4), windowInsets, z3);
            }
        }
    }

    public static void g(View view, h2 h2Var, List list) {
        q1.j jVarJ = j(view);
        if (jVarJ != null) {
            jVarJ.a(h2Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                g(viewGroup.getChildAt(i4), h2Var, list);
            }
        }
    }

    public static void h(View view, k.a0 a0Var) {
        q1.j jVarJ = j(view);
        if (jVarJ != null) {
            View view2 = jVarJ.f4253b;
            int[] iArr = jVarJ.f4256e;
            view2.getLocationOnScreen(iArr);
            int i4 = jVarJ.f4254c - iArr[1];
            jVarJ.f4255d = i4;
            view2.setTranslationY(i4);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                h(viewGroup.getChildAt(i5), a0Var);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static q1.j j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof p1) {
            return ((p1) tag).f3093a;
        }
        return null;
    }
}
