package z0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class n implements androidx.lifecycle.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f5175c;

    public n(r rVar) {
        this.f5175c = rVar;
    }

    @Override // androidx.lifecycle.s
    public final void a(androidx.lifecycle.u uVar, androidx.lifecycle.l lVar) {
        View view;
        if (lVar != androidx.lifecycle.l.ON_STOP || (view = this.f5175c.E) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}
