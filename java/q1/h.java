package q1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import f.i0;
import f.r0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.m2;
import k0.l0;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BottomSheetBehavior f4241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f4242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CoordinatorLayout f4243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f4244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f4248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b2.f f4250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public f f4251p;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f4241f == null) {
            j();
        }
        super.cancel();
    }

    public final void j() {
        if (this.f4242g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f4242g = frameLayout;
            this.f4243h = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f4242g.findViewById(R.id.design_bottom_sheet);
            this.f4244i = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorB = BottomSheetBehavior.B(frameLayout2);
            this.f4241f = bottomSheetBehaviorB;
            f fVar = this.f4251p;
            ArrayList arrayList = bottomSheetBehaviorB.W;
            if (!arrayList.contains(fVar)) {
                arrayList.add(fVar);
            }
            this.f4241f.G(this.f4245j);
            this.f4250o = new b2.f(this.f4241f, this.f4244i);
        }
    }

    public final FrameLayout k(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        j();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f4242g.findViewById(R.id.coordinator);
        if (i4 != 0 && view == null) {
            view = getLayoutInflater().inflate(i4, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f4249n) {
            FrameLayout frameLayout = this.f4244i;
            r0 r0Var = new r0(27, this);
            WeakHashMap weakHashMap = w0.f3122a;
            l0.u(frameLayout, r0Var);
        }
        this.f4244i.removeAllViews();
        if (layoutParams == null) {
            this.f4244i.addView(view);
        } else {
            this.f4244i.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new f.b(2, this));
        w0.l(this.f4244i, new o1.a(1, this));
        this.f4244i.setOnTouchListener(new m2(1, this));
        return this.f4242g;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z3 = this.f4249n && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f4242g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z3);
            }
            CoordinatorLayout coordinatorLayout = this.f4243h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z3);
            }
            d3.g.u(window, !z3);
            g gVar = this.f4248m;
            if (gVar != null) {
                gVar.e(window);
            }
        }
        b2.f fVar = this.f4250o;
        if (fVar == null) {
            return;
        }
        boolean z4 = this.f4245j;
        View view = fVar.f646c;
        b2.c cVar = fVar.f644a;
        if (z4) {
            if (cVar != null) {
                cVar.b(fVar.f645b, view, false);
            }
        } else if (cVar != null) {
            cVar.c(view);
        }
    }

    @Override // f.i0, a.q, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        b2.c cVar;
        g gVar = this.f4248m;
        if (gVar != null) {
            gVar.e(null);
        }
        b2.f fVar = this.f4250o;
        if (fVar == null || (cVar = fVar.f644a) == null) {
            return;
        }
        cVar.c(fVar.f646c);
    }

    @Override // a.q, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f4241f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.L != 5) {
            return;
        }
        bottomSheetBehavior.I(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z3) {
        b2.f fVar;
        super.setCancelable(z3);
        if (this.f4245j != z3) {
            this.f4245j = z3;
            BottomSheetBehavior bottomSheetBehavior = this.f4241f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.G(z3);
            }
            if (getWindow() == null || (fVar = this.f4250o) == null) {
                return;
            }
            boolean z4 = this.f4245j;
            View view = fVar.f646c;
            b2.c cVar = fVar.f644a;
            if (z4) {
                if (cVar != null) {
                    cVar.b(fVar.f645b, view, false);
                }
            } else if (cVar != null) {
                cVar.c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z3) {
        super.setCanceledOnTouchOutside(z3);
        if (z3 && !this.f4245j) {
            this.f4245j = true;
        }
        this.f4246k = z3;
        this.f4247l = true;
    }

    @Override // f.i0, android.app.Dialog
    public final void setContentView(int i4) {
        super.setContentView(k(null, i4, null));
    }

    @Override // f.i0, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(k(view, 0, null));
    }

    @Override // f.i0, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(k(view, 0, layoutParams));
    }
}
