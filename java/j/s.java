package j;

import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;
import f.r0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends r implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r0 f2484c;

    @Override // j.r
    public final boolean a() {
        return this.f2482a.isVisible();
    }

    @Override // j.r
    public final View b(MenuItem menuItem) {
        return this.f2482a.onCreateActionView(menuItem);
    }

    @Override // j.r
    public final boolean c() {
        return this.f2482a.overridesItemVisibility();
    }

    @Override // j.r
    public final void d(r0 r0Var) {
        this.f2484c = r0Var;
        this.f2482a.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z3) {
        r0 r0Var = this.f2484c;
        if (r0Var != null) {
            o oVar = ((q) r0Var.f1508b).f2469n;
            oVar.f2436h = true;
            oVar.p(true);
        }
    }
}
