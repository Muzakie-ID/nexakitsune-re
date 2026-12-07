package z0;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class o implements g0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f5189a;

    public /* synthetic */ o(r rVar) {
        this.f5189a = rVar;
    }

    @Override // g0.c
    public final void c() {
        r rVar = this.f5189a;
        q qVar = rVar.H;
        if ((qVar == null ? null : qVar.f5203a) != null) {
            View view = qVar == null ? null : qVar.f5203a;
            rVar.e().f5203a = null;
            view.clearAnimation();
        }
        rVar.e().f5204b = null;
    }
}
