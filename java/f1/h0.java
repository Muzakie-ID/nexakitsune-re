package f1;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends e0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f1651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f1652r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(Object obj, Context context, int i4) {
        super(context);
        this.f1651q = i4;
        this.f1652r = obj;
    }

    @Override // f1.e0
    public final int b(View view, int i4) {
        switch (this.f1651q) {
            case 1:
                ((CarouselLayoutManager) this.f1652r).getClass();
                return 0;
            default:
                return super.b(view, i4);
        }
    }

    @Override // f1.e0
    public final int c(View view, int i4) {
        switch (this.f1651q) {
            case 1:
                ((CarouselLayoutManager) this.f1652r).getClass();
                return 0;
            default:
                return super.c(view, i4);
        }
    }

    @Override // f1.e0
    public final float d(DisplayMetrics displayMetrics) {
        switch (this.f1651q) {
            case 0:
                return 100.0f / displayMetrics.densityDpi;
            case 1:
            default:
                return 25.0f / displayMetrics.densityDpi;
            case 2:
                return 100.0f / displayMetrics.densityDpi;
        }
    }

    @Override // f1.e0
    public final int e(int i4) {
        switch (this.f1651q) {
            case 0:
                return Math.min(100, super.e(i4));
            default:
                return super.e(i4);
        }
    }

    @Override // f1.e0
    public final PointF f(int i4) {
        switch (this.f1651q) {
            case 1:
                ((CarouselLayoutManager) this.f1652r).getClass();
                return null;
            default:
                return super.f(i4);
        }
    }

    @Override // f1.e0
    public final void h(View view, h1 h1Var, f1 f1Var) {
        switch (this.f1651q) {
            case 0:
                i0 i0Var = (i0) this.f1652r;
                int[] iArrA = i0Var.a(i0Var.f1673a.getLayoutManager(), view);
                int i4 = iArrA[0];
                int i5 = iArrA[1];
                int iCeil = (int) Math.ceil(((double) e(Math.max(Math.abs(i4), Math.abs(i5)))) / 0.3356d);
                if (iCeil > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.f1616j;
                    f1Var.f1630a = i4;
                    f1Var.f1631b = i5;
                    f1Var.f1632c = iCeil;
                    f1Var.f1634e = decelerateInterpolator;
                    f1Var.f1635f = true;
                }
                break;
            default:
                super.h(view, h1Var, f1Var);
                break;
        }
    }
}
