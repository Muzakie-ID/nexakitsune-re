package j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f2340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f2344f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b0 f2347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public x f2348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f2349k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2345g = 8388611;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y f2350l = new y(this);

    public a0(int i4, int i5, Context context, View view, o oVar, boolean z3) {
        this.f2339a = context;
        this.f2340b = oVar;
        this.f2344f = view;
        this.f2341c = z3;
        this.f2342d = i4;
        this.f2343e = i5;
    }

    public final x a() {
        x h0Var;
        if (this.f2348j == null) {
            Context context = this.f2339a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            z.a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                h0Var = new i(this.f2339a, this.f2344f, this.f2342d, this.f2343e, this.f2341c);
            } else {
                Context context2 = this.f2339a;
                o oVar = this.f2340b;
                h0Var = new h0(this.f2342d, this.f2343e, context2, this.f2344f, oVar, this.f2341c);
            }
            h0Var.l(this.f2340b);
            h0Var.r(this.f2350l);
            h0Var.n(this.f2344f);
            h0Var.j(this.f2347i);
            h0Var.o(this.f2346h);
            h0Var.p(this.f2345g);
            this.f2348j = h0Var;
        }
        return this.f2348j;
    }

    public final boolean b() {
        x xVar = this.f2348j;
        return xVar != null && xVar.b();
    }

    public void c() {
        this.f2348j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f2349k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i4, int i5, boolean z3, boolean z4) {
        x xVarA = a();
        xVarA.s(z4);
        if (z3) {
            int i6 = this.f2345g;
            View view = this.f2344f;
            WeakHashMap weakHashMap = w0.f3122a;
            if ((Gravity.getAbsoluteGravity(i6, k0.g0.d(view)) & 7) == 5) {
                i4 -= this.f2344f.getWidth();
            }
            xVarA.q(i4);
            xVarA.t(i5);
            int i7 = (int) ((this.f2339a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            xVarA.f2492a = new Rect(i4 - i7, i5 - i7, i4 + i7, i5 + i7);
        }
        xVarA.c();
    }
}
