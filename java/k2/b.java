package k2;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f3235b;

    public /* synthetic */ b(o oVar, int i4) {
        this.f3234a = i4;
        this.f3235b = oVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z3) {
        int i4 = this.f3234a;
        o oVar = this.f3235b;
        switch (i4) {
            case 0:
                d dVar = (d) oVar;
                dVar.t(dVar.u());
                break;
            default:
                k kVar = (k) oVar;
                kVar.f3261l = z3;
                kVar.q();
                if (!z3) {
                    kVar.t(false);
                    kVar.f3262m = false;
                }
                break;
        }
    }
}
