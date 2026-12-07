package j;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.WeakHashMap;
import k.a2;
import k.t2;
import k0.w0;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends x implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f2369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f2370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2372f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t2 f2375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f2376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f2377k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PopupWindow.OnDismissListener f2378l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f2379m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f2380n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b0 f2381o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewTreeObserver f2382p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2383q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2384r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2385s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2386t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2387u;

    public h0(int i4, int i5, Context context, View view, o oVar, boolean z3) {
        int i6 = 1;
        this.f2376j = new e(i6, this);
        this.f2377k = new f(i6, this);
        this.f2368b = context;
        this.f2369c = oVar;
        this.f2371e = z3;
        this.f2370d = new l(oVar, LayoutInflater.from(context), z3, R.layout.abc_popup_menu_item_layout);
        this.f2373g = i4;
        this.f2374h = i5;
        Resources resources = context.getResources();
        this.f2372f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2379m = view;
        this.f2375i = new t2(context, null, i4, i5);
        oVar.b(this, context);
    }

    @Override // j.c0
    public final void a(o oVar, boolean z3) {
        if (oVar != this.f2369c) {
            return;
        }
        dismiss();
        b0 b0Var = this.f2381o;
        if (b0Var != null) {
            b0Var.a(oVar, z3);
        }
    }

    @Override // j.g0
    public final boolean b() {
        return !this.f2383q && this.f2375i.f2841z.isShowing();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // j.g0
    public final void c() {
        View view;
        if (b()) {
            return;
        }
        if (this.f2383q || (view = this.f2379m) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f2380n = view;
        t2 t2Var = this.f2375i;
        t2Var.f2841z.setOnDismissListener(this);
        t2Var.f2831p = this;
        t2Var.f2840y = true;
        t2Var.f2841z.setFocusable(true);
        View view2 = this.f2380n;
        boolean z3 = this.f2382p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f2382p = viewTreeObserver;
        if (z3) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f2376j);
        }
        view2.addOnAttachStateChangeListener(this.f2377k);
        t2Var.f2830o = view2;
        t2Var.f2827l = this.f2386t;
        boolean z4 = this.f2384r;
        Context context = this.f2368b;
        l lVar = this.f2370d;
        if (!z4) {
            this.f2385s = x.m(lVar, context, this.f2372f);
            this.f2384r = true;
        }
        t2Var.r(this.f2385s);
        t2Var.f2841z.setInputMethodMode(2);
        Rect rect = this.f2492a;
        t2Var.f2839x = rect != null ? new Rect(rect) : null;
        t2Var.c();
        a2 a2Var = t2Var.f2818c;
        a2Var.setOnKeyListener(this);
        if (this.f2387u) {
            o oVar = this.f2369c;
            if (oVar.f2441m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) a2Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(oVar.f2441m);
                }
                frameLayout.setEnabled(false);
                a2Var.addHeaderView(frameLayout, null, false);
            }
        }
        t2Var.p(lVar);
        t2Var.c();
    }

    @Override // j.g0
    public final void dismiss() {
        if (b()) {
            this.f2375i.dismiss();
        }
    }

    @Override // j.c0
    public final void e() {
        this.f2384r = false;
        l lVar = this.f2370d;
        if (lVar != null) {
            lVar.notifyDataSetChanged();
        }
    }

    @Override // j.g0
    public final a2 f() {
        return this.f2375i.f2818c;
    }

    @Override // j.c0
    public final boolean h() {
        return false;
    }

    @Override // j.c0
    public final void j(b0 b0Var) {
        this.f2381o = b0Var;
    }

    @Override // j.c0
    public final boolean k(i0 i0Var) {
        if (i0Var.hasVisibleItems()) {
            a0 a0Var = new a0(this.f2373g, this.f2374h, this.f2368b, this.f2380n, i0Var, this.f2371e);
            b0 b0Var = this.f2381o;
            a0Var.f2347i = b0Var;
            x xVar = a0Var.f2348j;
            if (xVar != null) {
                xVar.j(b0Var);
            }
            boolean zU = x.u(i0Var);
            a0Var.f2346h = zU;
            x xVar2 = a0Var.f2348j;
            if (xVar2 != null) {
                xVar2.o(zU);
            }
            a0Var.f2349k = this.f2378l;
            this.f2378l = null;
            this.f2369c.c(false);
            t2 t2Var = this.f2375i;
            int width = t2Var.f2821f;
            int iN = t2Var.n();
            int i4 = this.f2386t;
            View view = this.f2379m;
            WeakHashMap weakHashMap = w0.f3122a;
            if ((Gravity.getAbsoluteGravity(i4, k0.g0.d(view)) & 7) == 5) {
                width += this.f2379m.getWidth();
            }
            if (!a0Var.b()) {
                if (a0Var.f2344f != null) {
                    a0Var.d(width, iN, true, true);
                }
            }
            b0 b0Var2 = this.f2381o;
            if (b0Var2 != null) {
                b0Var2.f(i0Var);
            }
            return true;
        }
        return false;
    }

    @Override // j.x
    public final void l(o oVar) {
    }

    @Override // j.x
    public final void n(View view) {
        this.f2379m = view;
    }

    @Override // j.x
    public final void o(boolean z3) {
        this.f2370d.f2424c = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f2383q = true;
        this.f2369c.c(true);
        ViewTreeObserver viewTreeObserver = this.f2382p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2382p = this.f2380n.getViewTreeObserver();
            }
            this.f2382p.removeGlobalOnLayoutListener(this.f2376j);
            this.f2382p = null;
        }
        this.f2380n.removeOnAttachStateChangeListener(this.f2377k);
        PopupWindow.OnDismissListener onDismissListener = this.f2378l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i4, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i4 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // j.x
    public final void p(int i4) {
        this.f2386t = i4;
    }

    @Override // j.x
    public final void q(int i4) {
        this.f2375i.f2821f = i4;
    }

    @Override // j.x
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f2378l = onDismissListener;
    }

    @Override // j.x
    public final void s(boolean z3) {
        this.f2387u = z3;
    }

    @Override // j.x
    public final void t(int i4) {
        this.f2375i.i(i4);
    }
}
