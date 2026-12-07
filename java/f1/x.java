package f1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s0.d f1876d = new s0.d(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s0.d f1877e = new s0.d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1880c;

    public static int b(int i4, int i5) {
        int i6;
        int i7 = i4 & 3158064;
        if (i7 == 0) {
            return i4;
        }
        int i8 = i4 & (~i7);
        if (i5 == 0) {
            i6 = i7 >> 2;
        } else {
            int i9 = i7 >> 1;
            i8 |= (-3158065) & i9;
            i6 = (i9 & 3158064) >> 2;
        }
        return i8 | i6;
    }

    public static int c(int i4, int i5) {
        int i6;
        int i7 = i4 & 789516;
        if (i7 == 0) {
            return i4;
        }
        int i8 = i4 & (~i7);
        if (i5 == 0) {
            i6 = i7 << 2;
        } else {
            int i9 = i7 << 1;
            i8 |= (-789517) & i9;
            i6 = (i9 & 789516) << 2;
        }
        return i8 | i6;
    }

    public static void e(RecyclerView recyclerView, l1 l1Var, float f4, float f5, boolean z3) {
        View view = l1Var.f1711a;
        if (z3 && view.getTag(R.id.item_touch_helper_previous_elevation) == null) {
            WeakHashMap weakHashMap = k0.w0.f3122a;
            Float fValueOf = Float.valueOf(k0.l0.i(view));
            int childCount = recyclerView.getChildCount();
            float f6 = 0.0f;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = recyclerView.getChildAt(i4);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = k0.w0.f3122a;
                    float fI = k0.l0.i(childAt);
                    if (fI > f6) {
                        f6 = fI;
                    }
                }
            }
            k0.l0.s(view, f6 + 1.0f);
            view.setTag(R.id.item_touch_helper_previous_elevation, fValueOf);
        }
        view.setTranslationX(f4);
        view.setTranslationY(f5);
    }

    public abstract void a(RecyclerView recyclerView, l1 l1Var);

    public final int d(RecyclerView recyclerView, int i4, int i5, long j4) {
        if (this.f1878a == -1) {
            this.f1878a = recyclerView.getResources().getDimensionPixelSize(R.dimen.item_touch_helper_max_drag_scroll_per_frame);
        }
        int interpolation = (int) (f1876d.getInterpolation(j4 <= 2000 ? j4 / 2000.0f : 1.0f) * ((int) (f1877e.getInterpolation(Math.min(1.0f, (Math.abs(i5) * 1.0f) / i4)) * ((int) Math.signum(i5)) * this.f1878a)));
        if (interpolation == 0) {
            return i5 > 0 ? 1 : -1;
        }
        return interpolation;
    }
}
