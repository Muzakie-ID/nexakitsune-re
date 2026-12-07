package k;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class k extends d2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f2773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ View f2774l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(View view, View view2, Object obj, int i4) {
        super(view2);
        this.f2772j = i4;
        this.f2774l = view;
        this.f2773k = obj;
    }

    @Override // k.d2
    public final j.g0 b() {
        switch (this.f2772j) {
            case 0:
                h hVar = ((l) this.f2774l).f2780d.f2802s;
                if (hVar == null) {
                    return null;
                }
                return hVar.a();
            default:
                return (t0) this.f2773k;
        }
    }

    @Override // k.d2
    public final boolean c() {
        int i4 = this.f2772j;
        View view = this.f2774l;
        switch (i4) {
            case 0:
                ((l) view).f2780d.l();
                break;
            default:
                w0 w0Var = (w0) view;
                if (!w0Var.getInternalPopup().b()) {
                    w0Var.f2964f.m(o0.b(w0Var), o0.a(w0Var));
                }
                break;
        }
        return true;
    }

    @Override // k.d2
    public final boolean d() {
        switch (this.f2772j) {
            case 0:
                m mVar = ((l) this.f2774l).f2780d;
                if (mVar.f2804u != null) {
                    return false;
                }
                mVar.c();
                return true;
            default:
                super.d();
                return true;
        }
    }
}
