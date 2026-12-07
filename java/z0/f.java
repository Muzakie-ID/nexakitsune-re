package z0;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class f extends f.d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y f5110e;

    public final y h(Context context) {
        if (this.f5109d) {
            return this.f5110e;
        }
        d1 d1Var = (d1) this.f1377a;
        y yVarL = e2.a.L(context, d1Var.f5092c, d1Var.f5090a == 2, this.f5108c);
        this.f5110e = yVarL;
        this.f5109d = true;
        return yVarL;
    }
}
