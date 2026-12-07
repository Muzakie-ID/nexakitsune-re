package j;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;
import k0.w0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2358b;

    public /* synthetic */ f(int i4, Object obj) {
        this.f2357a = i4;
        this.f2358b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f2357a) {
            case 0:
            case 1:
                break;
            default:
                k2.n nVar = (k2.n) this.f2358b;
                int i4 = k2.n.f3270w;
                if (nVar.f3291u != null && (accessibilityManager = nVar.f3290t) != null) {
                    WeakHashMap weakHashMap = w0.f3122a;
                    if (k0.i0.b(nVar)) {
                        l0.c.a(accessibilityManager, nVar.f3291u);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        int i4 = this.f2357a;
        Object obj = this.f2358b;
        switch (i4) {
            case 0:
                i iVar = (i) obj;
                ViewTreeObserver viewTreeObserver = iVar.f2411y;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        iVar.f2411y = view.getViewTreeObserver();
                    }
                    iVar.f2411y.removeGlobalOnLayoutListener(iVar.f2396j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                h0 h0Var = (h0) obj;
                ViewTreeObserver viewTreeObserver2 = h0Var.f2382p;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        h0Var.f2382p = view.getViewTreeObserver();
                    }
                    h0Var.f2382p.removeGlobalOnLayoutListener(h0Var.f2376j);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                k2.n nVar = (k2.n) obj;
                int i5 = k2.n.f3270w;
                l0.d dVar = nVar.f3291u;
                if (dVar != null && (accessibilityManager = nVar.f3290t) != null) {
                    l0.c.b(accessibilityManager, dVar);
                    break;
                }
                break;
        }
    }
}
