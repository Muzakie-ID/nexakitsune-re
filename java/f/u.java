package f;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u extends e2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1518e;

    public /* synthetic */ u(int i4, Object obj) {
        this.f1517d = i4;
        this.f1518e = obj;
    }

    @Override // k0.k1
    public final void a() {
        int i4 = this.f1517d;
        Object obj = this.f1518e;
        switch (i4) {
            case 0:
                s sVar = (s) obj;
                sVar.f1510d.f1436v.setAlpha(1.0f);
                g0 g0Var = sVar.f1510d;
                g0Var.f1439y.d(null);
                g0Var.f1439y = null;
                break;
            case 1:
                g0 g0Var2 = (g0) obj;
                g0Var2.f1436v.setAlpha(1.0f);
                g0Var2.f1439y.d(null);
                g0Var2.f1439y = null;
                break;
            default:
                v vVar = (v) obj;
                vVar.f1522b.f1436v.setVisibility(8);
                g0 g0Var3 = vVar.f1522b;
                PopupWindow popupWindow = g0Var3.f1437w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (g0Var3.f1436v.getParent() instanceof View) {
                    View view = (View) g0Var3.f1436v.getParent();
                    WeakHashMap weakHashMap = k0.w0.f3122a;
                    k0.j0.c(view);
                }
                g0Var3.f1436v.e();
                g0Var3.f1439y.d(null);
                g0Var3.f1439y = null;
                ViewGroup viewGroup = g0Var3.A;
                WeakHashMap weakHashMap2 = k0.w0.f3122a;
                k0.j0.c(viewGroup);
                break;
        }
    }

    @Override // e2.a, k0.k1
    public final void c() {
        int i4 = this.f1517d;
        Object obj = this.f1518e;
        switch (i4) {
            case 0:
                ((s) obj).f1510d.f1436v.setVisibility(0);
                break;
            case 1:
                g0 g0Var = (g0) obj;
                g0Var.f1436v.setVisibility(0);
                if (g0Var.f1436v.getParent() instanceof View) {
                    View view = (View) g0Var.f1436v.getParent();
                    WeakHashMap weakHashMap = k0.w0.f3122a;
                    k0.j0.c(view);
                }
                break;
        }
    }
}
