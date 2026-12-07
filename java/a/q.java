package a;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class q extends Dialog implements androidx.lifecycle.u, e0, g1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.lifecycle.w f53a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1.f f54b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f55c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, int i4) {
        super(context, i4);
        g2.j.q(context, "context");
        this.f54b = new g1.f(this);
        this.f55c = new d0(new d(2, this));
    }

    public static void b(q qVar) {
        g2.j.q(qVar, "this$0");
        super.onBackPressed();
    }

    @Override // g1.g
    public final g1.e a() {
        return this.f54b.f2010b;
    }

    public final androidx.lifecycle.w d() {
        androidx.lifecycle.w wVar = this.f53a;
        if (wVar != null) {
            return wVar;
        }
        androidx.lifecycle.w wVar2 = new androidx.lifecycle.w(this);
        this.f53a = wVar2;
        return wVar2;
    }

    @Override // androidx.lifecycle.u
    public final androidx.lifecycle.w h() {
        return d();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f55c.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            g2.j.p(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            d0 d0Var = this.f55c;
            d0Var.getClass();
            d0Var.f18e = onBackInvokedDispatcher;
            d0Var.c(d0Var.f20g);
        }
        this.f54b.b(bundle);
        d().e(androidx.lifecycle.l.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        g2.j.p(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f54b.c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        d().e(androidx.lifecycle.l.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        d().e(androidx.lifecycle.l.ON_DESTROY);
        this.f53a = null;
        super.onStop();
    }
}
