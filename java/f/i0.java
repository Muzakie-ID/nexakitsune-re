package f;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends a.q implements n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0 f1470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f1471e;

    /* JADX WARN: Type inference failed for: r2v2, types: [f.h0] */
    public i0(Context context, int i4) {
        int i5;
        if (i4 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i5 = typedValue.resourceId;
        } else {
            i5 = i4;
        }
        super(context, i5);
        this.f1471e = new k0.m() { // from class: f.h0
            @Override // k0.m
            public final boolean b(KeyEvent keyEvent) {
                return this.f1467a.i(keyEvent);
            }
        };
        r rVarF = f();
        if (i4 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i4 = typedValue2.resourceId;
        }
        ((g0) rVarF).T = i4;
        rVarF.d();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        g0 g0Var = (g0) f();
        g0Var.x();
        ((ViewGroup) g0Var.A.findViewById(android.R.id.content)).addView(view, layoutParams);
        g0Var.f1427m.a(g0Var.f1426l.getCallback());
    }

    @Override // f.n
    public final void c() {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        f().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return g2.j.F(this.f1471e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // f.n
    public final void e() {
    }

    public final r f() {
        if (this.f1470d == null) {
            p0 p0Var = r.f1498a;
            this.f1470d = new g0(getContext(), getWindow(), this, this);
        }
        return this.f1470d;
    }

    @Override // android.app.Dialog
    public final View findViewById(int i4) {
        g0 g0Var = (g0) f();
        g0Var.x();
        return g0Var.f1426l.findViewById(i4);
    }

    @Override // f.n
    public final void g() {
    }

    public final boolean i(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        f().b();
    }

    @Override // a.q, android.app.Dialog
    public void onCreate(Bundle bundle) {
        f().a();
        super.onCreate(bundle);
        f().d();
    }

    @Override // a.q, android.app.Dialog
    public final void onStop() {
        super.onStop();
        g0 g0Var = (g0) f();
        g0Var.C();
        x0 x0Var = g0Var.f1429o;
        if (x0Var != null) {
            x0Var.f1549y = false;
            i.n nVar = x0Var.f1548x;
            if (nVar != null) {
                nVar.a();
            }
        }
    }

    @Override // android.app.Dialog
    public void setContentView(int i4) {
        f().j(i4);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        f().n(charSequence);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        f().k(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f().l(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i4) {
        super.setTitle(i4);
        f().n(getContext().getString(i4));
    }
}
