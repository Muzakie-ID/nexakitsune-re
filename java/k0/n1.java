package k0;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class n1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u1 f3079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h2 f3080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f3081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f3083e;

    public n1(u1 u1Var, h2 h2Var, h2 h2Var2, int i4, View view) {
        this.f3079a = u1Var;
        this.f3080b = h2Var;
        this.f3081c = h2Var2;
        this.f3082d = i4;
        this.f3083e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        u1 u1Var = this.f3079a;
        u1Var.f3110a.d(animatedFraction);
        float fB = u1Var.f3110a.b();
        PathInterpolator pathInterpolator = q1.f3095e;
        int i4 = Build.VERSION.SDK_INT;
        h2 h2Var = this.f3080b;
        z1 y1Var = i4 >= 30 ? new y1(h2Var) : i4 >= 29 ? new x1(h2Var) : new w1(h2Var);
        for (int i5 = 1; i5 <= 256; i5 <<= 1) {
            if ((this.f3082d & i5) == 0) {
                y1Var.c(i5, h2Var.f3068a.f(i5));
            } else {
                d0.c cVarF = h2Var.f3068a.f(i5);
                d0.c cVarF2 = this.f3081c.f3068a.f(i5);
                float f4 = 1.0f - fB;
                y1Var.c(i5, h2.e(cVarF, (int) (((double) ((cVarF.f1213a - cVarF2.f1213a) * f4)) + 0.5d), (int) (((double) ((cVarF.f1214b - cVarF2.f1214b) * f4)) + 0.5d), (int) (((double) ((cVarF.f1215c - cVarF2.f1215c) * f4)) + 0.5d), (int) (((double) ((cVarF.f1216d - cVarF2.f1216d) * f4)) + 0.5d)));
            }
        }
        q1.g(this.f3083e, y1Var.b(), Collections.singletonList(u1Var));
    }
}
