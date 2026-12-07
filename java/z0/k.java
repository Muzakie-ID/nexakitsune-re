package z0;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class k extends g2.j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2.j f5148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f5149g;

    public k(l lVar, m mVar) {
        this.f5149g = lVar;
        this.f5148f = mVar;
    }

    @Override // g2.j
    public final View j0(int i4) {
        g2.j jVar = this.f5148f;
        if (jVar.n0()) {
            return jVar.j0(i4);
        }
        Dialog dialog = this.f5149g.f5162e0;
        if (dialog != null) {
            return dialog.findViewById(i4);
        }
        return null;
    }

    @Override // g2.j
    public final boolean n0() {
        return this.f5148f.n0() || this.f5149g.f5166i0;
    }
}
