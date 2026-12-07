package k0;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import j$.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q1.j f3093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h2 f3094b;

    public p1(View view, q1.j jVar) {
        h2 h2VarB;
        this.f3093a = jVar;
        WeakHashMap weakHashMap = w0.f3122a;
        h2 h2VarA = m0.a(view);
        if (h2VarA != null) {
            int i4 = Build.VERSION.SDK_INT;
            h2VarB = (i4 >= 30 ? new y1(h2VarA) : i4 >= 29 ? new x1(h2VarA) : new w1(h2VarA)).b();
        } else {
            h2VarB = null;
        }
        this.f3094b = h2VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        f2 f2Var;
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.f3094b = h2.g(view, windowInsets);
            return q1.i(view, windowInsets);
        }
        h2 h2VarG = h2.g(view, windowInsets);
        if (this.f3094b == null) {
            WeakHashMap weakHashMap = w0.f3122a;
            this.f3094b = m0.a(view);
        }
        if (this.f3094b == null) {
            this.f3094b = h2VarG;
            return q1.i(view, windowInsets);
        }
        q1.j jVarJ = q1.j(view);
        if (jVarJ != null && Objects.equals(jVarJ.f4252a, windowInsets)) {
            return q1.i(view, windowInsets);
        }
        h2 h2Var = this.f3094b;
        int i4 = 1;
        int i5 = 0;
        while (true) {
            f2Var = h2VarG.f3068a;
            if (i4 > 256) {
                break;
            }
            if (!f2Var.f(i4).equals(h2Var.f3068a.f(i4))) {
                i5 |= i4;
            }
            i4 <<= 1;
        }
        if (i5 == 0) {
            return q1.i(view, windowInsets);
        }
        h2 h2Var2 = this.f3094b;
        if ((i5 & 8) != 0) {
            interpolator = f2Var.f(8).f1216d > h2Var2.f3068a.f(8).f1216d ? q1.f3095e : q1.f3096f;
        } else {
            interpolator = q1.f3097g;
        }
        u1 u1Var = new u1(i5, interpolator, 160L);
        u1Var.f3110a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(u1Var.f3110a.a());
        d0.c cVarF = f2Var.f(i5);
        d0.c cVarF2 = h2Var2.f3068a.f(i5);
        int iMin = Math.min(cVarF.f1213a, cVarF2.f1213a);
        int i6 = cVarF.f1214b;
        int i7 = cVarF2.f1214b;
        int iMin2 = Math.min(i6, i7);
        int i8 = cVarF.f1215c;
        int i9 = cVarF2.f1215c;
        int iMin3 = Math.min(i8, i9);
        int i10 = cVarF.f1216d;
        int i11 = i5;
        int i12 = cVarF2.f1216d;
        k.a0 a0Var = new k.a0(d0.c.b(iMin, iMin2, iMin3, Math.min(i10, i12)), 5, d0.c.b(Math.max(cVarF.f1213a, cVarF2.f1213a), Math.max(i6, i7), Math.max(i8, i9), Math.max(i10, i12)));
        q1.f(view, windowInsets, false);
        duration.addUpdateListener(new n1(u1Var, h2VarG, h2Var2, i11, view));
        duration.addListener(new h1(this, u1Var, view, 1));
        w.a(view, new o1(view, u1Var, a0Var, duration));
        this.f3094b = h2VarG;
        return q1.i(view, windowInsets);
    }
}
