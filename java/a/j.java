package a;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.t0;

/* JADX INFO: loaded from: classes.dex */
public final class j implements androidx.lifecycle.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f30d;

    public /* synthetic */ j(o oVar, int i4) {
        this.f29c = i4;
        this.f30d = oVar;
    }

    @Override // androidx.lifecycle.s
    public final void a(androidx.lifecycle.u uVar, androidx.lifecycle.l lVar) {
        switch (this.f29c) {
            case 0:
                if (lVar == androidx.lifecycle.l.ON_STOP) {
                    Window window = this.f30d.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
                break;
            case 1:
                if (lVar == androidx.lifecycle.l.ON_DESTROY) {
                    this.f30d.f38b.f631b = null;
                    if (!this.f30d.isChangingConfigurations()) {
                        this.f30d.f().a();
                    }
                    n nVar = this.f30d.f44h;
                    o oVar = nVar.f37f;
                    oVar.getWindow().getDecorView().removeCallbacks(nVar);
                    oVar.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(nVar);
                }
                break;
            case 2:
                o oVar2 = this.f30d;
                if (oVar2.f42f == null) {
                    m mVar = (m) oVar2.getLastNonConfigurationInstance();
                    if (mVar != null) {
                        oVar2.f42f = mVar.f33a;
                    }
                    if (oVar2.f42f == null) {
                        oVar2.f42f = new t0();
                    }
                }
                oVar2.f40d.b(this);
                break;
            default:
                if (lVar == androidx.lifecycle.l.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    d0 d0Var = this.f30d.f43g;
                    OnBackInvokedDispatcher onBackInvokedDispatcherA = l.a((o) uVar);
                    d0Var.getClass();
                    g2.j.q(onBackInvokedDispatcherA, "invoker");
                    d0Var.f18e = onBackInvokedDispatcherA;
                    d0Var.c(d0Var.f20g);
                    break;
                }
                break;
        }
    }
}
