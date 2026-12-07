package b2;

import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;
import k0.g0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f654i;

    public i(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f652g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f653h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f654i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void a(float f4, int i4, boolean z3) {
        float interpolation = this.f635a.getInterpolation(f4);
        WeakHashMap weakHashMap = w0.f3122a;
        View view = this.f636b;
        boolean z4 = (Gravity.getAbsoluteGravity(i4, g0.d(view)) & 3) == 3;
        boolean z5 = z3 == z4;
        int width = view.getWidth();
        int height = view.getHeight();
        float f5 = width;
        if (f5 > 0.0f) {
            float f6 = height;
            if (f6 <= 0.0f) {
                return;
            }
            float f7 = this.f652g / f5;
            float f8 = this.f653h / f5;
            float f9 = this.f654i / f6;
            if (z4) {
                f5 = 0.0f;
            }
            view.setPivotX(f5);
            if (!z5) {
                f8 = -f7;
            }
            float fA = n1.a.a(0.0f, f8, interpolation);
            float f10 = fA + 1.0f;
            view.setScaleX(f10);
            float fA2 = 1.0f - n1.a.a(0.0f, f9, interpolation);
            view.setScaleY(fA2);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    View childAt = viewGroup.getChildAt(i5);
                    childAt.setPivotX(z4 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f11 = z5 ? 1.0f - fA : 1.0f;
                    float f12 = fA2 != 0.0f ? (f10 / fA2) * f11 : 1.0f;
                    childAt.setScaleX(f11);
                    childAt.setScaleY(f12);
                }
            }
        }
    }
}
