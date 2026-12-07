package k;

import android.content.Context;
import android.view.View;
import top.niunaijun.blackbox.R;

/* JADX INFO: loaded from: classes.dex */
public final class h extends j.a0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2746m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f2747n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Context context, j.o oVar, l lVar) {
        super(R.attr.actionOverflowMenuStyle, 0, context, lVar, oVar, true);
        this.f2747n = mVar;
        this.f2345g = 8388613;
        f.r0 r0Var = mVar.f2806w;
        this.f2347i = r0Var;
        j.x xVar = this.f2348j;
        if (xVar != null) {
            xVar.j(r0Var);
        }
    }

    @Override // j.a0
    public final void c() {
        int i4 = this.f2746m;
        m mVar = this.f2747n;
        switch (i4) {
            case 0:
                mVar.f2803t = null;
                super.c();
                break;
            default:
                j.o oVar = mVar.f2786c;
                if (oVar != null) {
                    oVar.c(true);
                }
                mVar.f2802s = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Context context, j.i0 i0Var, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, i0Var, false);
        this.f2747n = mVar;
        if (!i0Var.A.f()) {
            View view2 = mVar.f2792i;
            this.f2344f = view2 == null ? (View) mVar.f2791h : view2;
        }
        f.r0 r0Var = mVar.f2806w;
        this.f2347i = r0Var;
        j.x xVar = this.f2348j;
        if (xVar != null) {
            xVar.j(r0Var);
        }
    }
}
