package q1;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import f.r0;
import java.util.WeakHashMap;
import k0.h2;
import k0.j2;
import k0.k2;
import k0.l0;
import k0.m2;
import k0.n2;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f4237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h2 f4238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Window f4239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4240d;

    public g(FrameLayout frameLayout, h2 h2Var) {
        ColorStateList colorStateListG;
        this.f4238b = h2Var;
        g2.g gVar = BottomSheetBehavior.B(frameLayout).f790i;
        if (gVar != null) {
            colorStateListG = gVar.f2039a.f2019c;
        } else {
            WeakHashMap weakHashMap = w0.f3122a;
            colorStateListG = l0.g(frameLayout);
        }
        if (colorStateListG != null) {
            this.f4237a = Boolean.valueOf(e2.a.E(colorStateListG.getDefaultColor()));
            return;
        }
        ColorStateList colorStateListY = e2.a.y(frameLayout.getBackground());
        Integer numValueOf = colorStateListY != null ? Integer.valueOf(colorStateListY.getDefaultColor()) : null;
        if (numValueOf != null) {
            this.f4237a = Boolean.valueOf(e2.a.E(numValueOf.intValue()));
        } else {
            this.f4237a = null;
        }
    }

    @Override // q1.c
    public final void a(View view) {
        d(view);
    }

    @Override // q1.c
    public final void b(View view) {
        d(view);
    }

    @Override // q1.c
    public final void c(View view, int i4) {
        d(view);
    }

    public final void d(View view) {
        g2.e k2Var;
        g2.e k2Var2;
        int top2 = view.getTop();
        h2 h2Var = this.f4238b;
        if (top2 < h2Var.d()) {
            Window window = this.f4239c;
            if (window != null) {
                Boolean bool = this.f4237a;
                boolean zBooleanValue = bool == null ? this.f4240d : bool.booleanValue();
                r0 r0Var = new r0(window.getDecorView(), 14);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 30) {
                    m2 m2Var = new m2(window.getInsetsController(), r0Var);
                    m2Var.f3078e = window;
                    k2Var2 = m2Var;
                } else {
                    k2Var2 = i4 >= 26 ? new k2(window, r0Var) : new j2(window, r0Var);
                }
                k2Var2.m(zBooleanValue);
            }
            view.setPadding(view.getPaddingLeft(), h2Var.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.f4239c;
            if (window2 != null) {
                boolean z3 = this.f4240d;
                r0 r0Var2 = new r0(window2.getDecorView(), 14);
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 30) {
                    m2 m2Var2 = new m2(window2.getInsetsController(), r0Var2);
                    m2Var2.f3078e = window2;
                    k2Var = m2Var2;
                } else {
                    k2Var = i5 >= 26 ? new k2(window2, r0Var2) : new j2(window2, r0Var2);
                }
                k2Var.m(z3);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.f4239c == window) {
            return;
        }
        this.f4239c = window;
        if (window != null) {
            this.f4240d = new n2(window, window.getDecorView()).f3084a.h();
        }
    }
}
