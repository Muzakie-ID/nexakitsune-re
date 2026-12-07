package f;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends e2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f1524e;

    public /* synthetic */ v0(x0 x0Var, int i4) {
        this.f1523d = i4;
        this.f1524e = x0Var;
    }

    @Override // k0.k1
    public final void a() {
        View view;
        int i4 = this.f1523d;
        x0 x0Var = this.f1524e;
        switch (i4) {
            case 0:
                if (x0Var.f1544t && (view = x0Var.f1536l) != null) {
                    view.setTranslationY(0.0f);
                    x0Var.f1533i.setTranslationY(0.0f);
                }
                x0Var.f1533i.setVisibility(8);
                x0Var.f1533i.setTransitioning(false);
                x0Var.f1548x = null;
                i.b bVar = x0Var.f1540p;
                if (bVar != null) {
                    bVar.d(x0Var.f1539o);
                    x0Var.f1539o = null;
                    x0Var.f1540p = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = x0Var.f1532h;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = k0.w0.f3122a;
                    k0.j0.c(actionBarOverlayLayout);
                }
                break;
            default:
                x0Var.f1548x = null;
                x0Var.f1533i.requestLayout();
                break;
        }
    }
}
